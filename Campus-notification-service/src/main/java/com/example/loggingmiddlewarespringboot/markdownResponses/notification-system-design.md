i implemented the login notification feature but in this backend application we are not using any databse to validate the user so i replaced this validation with boolean variable.
And then if it is valid the login is successful otherwise not.


![img.png](img.png)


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

package com.example.loggingmiddlewarespringboot.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginReq {
private String username;
private String password;
}

package com.example.loggingmiddlewarespringboot.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class LoginRes {
private String message;
}
