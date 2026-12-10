package com.project.teste.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Profile("dev")
public class DevTestController {

    @GetMapping("/dev/teste")
    public String paginaDeTestes() {
        return "dev-test";
    }
}
