
package com.pipelinepulse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/docker")
@CrossOrigin(origins = "http://localhost:5173")
public class DockerController {

    @Value("${app.docker.enabled:true}")
    private boolean dockerEnabled;

    @GetMapping("/containers")
    public List<String> getContainers() {

        if (!dockerEnabled) {
            throw new org.springframework.web.server.ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Docker monitoring is disabled in this environment."
            );
        }

        List<String> containers = new ArrayList<>();

        try {
            ProcessBuilder builder = new ProcessBuilder(
                "docker",
                "ps",
                "-a",
                "--format",
                "{{.Names}}|{{.Image}}|{{.Status}}|{{.Ports}}"
            );

            builder.redirectErrorStream(true);

            Process process = builder.start();

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );

            String line;

            while ((line = reader.readLine()) != null) {
                containers.add(line);
            }

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException("Docker command failed");
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Unable to retrieve Docker containers: " + e.getMessage()
            );
        }

        return containers;
    }
}
