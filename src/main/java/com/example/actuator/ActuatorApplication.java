package com.example.actuator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@SpringBootApplication
public class ActuatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(ActuatorApplication.class, args);
    }


    @Controller
    public class DashboardController {

        private final RestTemplate restTemplate = new RestTemplate();

        @GetMapping("/dashboard")
        public String dashboard(Model model) {
            // Fetch health
            Map health = restTemplate.getForObject("http://localhost:8080/actuator/health", Map.class);
            // Fetch memory metrics
            Map memory = restTemplate.getForObject("http://localhost:8080/actuator/metrics/jvm.memory.used", Map.class);

            model.addAttribute("health", health);
            model.addAttribute("memory", memory);

            return "dashboard"; // maps to dashboard.html
        }
    }
}
