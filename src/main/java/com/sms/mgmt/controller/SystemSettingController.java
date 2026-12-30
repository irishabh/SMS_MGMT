package com.sms.mgmt.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class SystemSettingController {

        @PostMapping("/test")
public String test() {
    return "System Settings API is working";
}
}
