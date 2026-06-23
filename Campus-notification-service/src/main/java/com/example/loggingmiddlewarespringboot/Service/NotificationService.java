package com.example.loggingmiddlewarespringboot.Service;

import com.example.loggingmiddlewarespringboot.DTO.LoginReq;
import com.example.loggingmiddlewarespringboot.DTO.LoginRes;
import com.example.loggingmiddlewarespringboot.LogHandling.AffordMedLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Autowired
    private LoginRes loginRes;

    @Autowired
    private AffordMedLogger affordMedLogger;

    public ResponseEntity<LoginRes> loginNotification(LoginReq loginReq,boolean isValidCred) {
        affordMedLogger.log("Backend","debug","Service","response is send to user based the valid credentials");

        if(!isValidCred){
            throw new RuntimeException("invalid credentials");
        }
        loginRes.setMessage("login successfully");
        return new ResponseEntity<>(loginRes, HttpStatus.OK);
    }
}
