package com.molquark.springboottestlearn.controller;

import com.molquark.springboottestlearn.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test/exception")
public class ExceptionProbeController {

    @GetMapping
    public Result<String> boom() {
        throw new IllegalStateException("boom from probe controller");
    }
}
