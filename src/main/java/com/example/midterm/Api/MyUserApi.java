package com.example.midterm.Api;

import com.example.midterm.Model.User;
import com.example.midterm.Service.MyUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class MyUserApi {

    private final MyUserService myUserService;



    @PostMapping("/registr")
    public void registr(@RequestBody User model){
        myUserService.registr(model);
    }

    @GetMapping("/items")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok("You are authorized!");
    }
}
