
package com.pipelinepulse;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/jenkins")
public class JenkinsController {

    private final BuildRepository buildRepository;

    public JenkinsController(BuildRepository buildRepository) {
        this.buildRepository = buildRepository;
    }

    @PostMapping("/build")
    public Build receiveBuild(
            @RequestParam String pipelineName,
            @RequestParam Integer buildNumber,
            @RequestParam String status,
            @RequestParam Long duration) {

        Build build = new Build();

        build.setPipelineName(pipelineName);
        build.setBuildNumber(buildNumber);
        build.setStatus(status);
        build.setDuration(duration);
        build.setBuildTime(LocalDateTime.now());

        return buildRepository.save(build);
    }
}
