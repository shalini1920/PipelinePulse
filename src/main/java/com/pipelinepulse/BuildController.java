
package com.pipelinepulse;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/builds")
public class BuildController {

    private final BuildRepository buildRepository;

    public BuildController(BuildRepository buildRepository) {
        this.buildRepository = buildRepository;
    }

    @GetMapping
    public List<Build> getAllBuilds() {
        return buildRepository.findAll();
    }

    @PostMapping
    public Build addBuild(@RequestBody Build build) {
        return buildRepository.save(build);
    }
}
