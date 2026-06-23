package com.example.loggingmiddlewarespringboot.Controller;

import com.example.loggingmiddlewarespringboot.DTO.LoginReq;
import com.example.loggingmiddlewarespringboot.DTO.LoginRes;
import com.example.loggingmiddlewarespringboot.LogHandling.AffordMedLogger;
import com.example.loggingmiddlewarespringboot.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private AffordMedLogger affordMedLogger;

    @PostMapping("/login")
    public ResponseEntity<LoginRes> loginNotification(@RequestBody LoginReq loginReq){
        affordMedLogger.log("Backend","debug","Controller","checking the user credentials");
        return notificationService.loginNotification(loginReq,true);
    }
}
