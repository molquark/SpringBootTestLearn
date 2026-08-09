package com.molquark.springboottestlearn.controller;

import com.molquark.springboottestlearn.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public Result<String> hello() {
        log.info("hello endpoint called");
        return Result.success("Hello, World!");
    }
}
