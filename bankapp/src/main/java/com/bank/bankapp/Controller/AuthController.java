package com.bank.bankapp.Controller;
import DTO.LoginRequestDTO;
import com.bank.bankapp.Service.AuthService;
import com.bank.bankapp.Service.LoginService;
import com.bank.bankapp.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    @Qualifier("authService")
    private LoginService loginService;

    @PostMapping("/signin")
    public ResponseEntity <String> singIn(@RequestBody LoginRequestDTO dto) {
        String result = loginService.login(dto);
        if (result.equals("Login Successful")) {
            return ResponseEntity.ok(result);
        }
    }

    @GetMapping("/users/{id}")
    public Users findById(@PathVariable long id){
        return authService.getUserById(id);
    }
    @GetMapping("/users")
    public List<Users> getAllUsers(){
        return authService.getAllUsers();
    }

    @PutMapping("/users/{id}")
       public String updateUser(
        @PathVariable Long id,
        @RequestBody Users user){
       return authService.updateUser(id,user);
   }

       @DeleteMapping("/users/{id}")
       public String deleteUser(@PathVariable Long id){
         return authService.deleteUser(id);

    }


        @GetMapping ("/")
        public String home(){
        return "Home";
        }

        @PostMapping("/Login")
        public String signIn(@RequestParam String username,
                             @RequestParam String password){
        return loginService.login(username,password);
        }


        @PostMapping("/register")
                public ResponseEntity<String> register(@RequestBody Users user){
        String result =authService.register(user);
        if (result.equals("USER REGISTERED SUCCESSFULLY")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        }
            return ResponseEntity.badRequest().body(result);
        }
    }


