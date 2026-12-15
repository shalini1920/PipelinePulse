
package com.pipelinepulse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to PipelinePulse! CI/CD Monitoring System is Running.";
    }
}
