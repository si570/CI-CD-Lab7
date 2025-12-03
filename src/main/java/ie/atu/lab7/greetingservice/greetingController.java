package ie.atu.lab7.greetingservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class greetingController {

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @GetMapping("/api/greet/{name}")
    public String greet(@PathVariable String name){
        return "Hello, "+ name+"from Service AI";
    }
}
