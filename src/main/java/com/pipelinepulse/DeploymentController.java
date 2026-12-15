
package com.pipelinepulse;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/deployments")
@CrossOrigin(origins = "http://localhost:5173")
public class DeploymentController {

    private final DeploymentRepository deploymentRepository;

    public DeploymentController(DeploymentRepository deploymentRepository) {
        this.deploymentRepository = deploymentRepository;
    }

    @GetMapping
    public List<Deployment> getAllDeployments() {
        return deploymentRepository.findAll();
    }

    @PostMapping
    public Deployment addDeployment(@RequestParam String pipelineName,
                                    @RequestParam Integer buildNumber,
                                    @RequestParam String environment,
                                    @RequestParam String status) {

        Deployment deployment = new Deployment();

        deployment.setPipelineName(pipelineName);
        deployment.setBuildNumber(buildNumber);
        deployment.setEnvironment(environment);
        deployment.setStatus(status);
        deployment.setDeploymentTime(LocalDateTime.now());

        return deploymentRepository.save(deployment);
    }
}
