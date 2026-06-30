package com.bank.bankapp.Service;

import com.bank.bankapp.Util.PasswordValidator;
import com.bank.bankapp.entity.Users;
import com.bank.bankapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service


public class AuthService implements LoginService {


    private final UserRepository userRepository;
    private final PasswordValidator validator;

    public AuthService(PasswordValidator validator, UserRepository userRepository) {
        this.validator = validator;
        this.userRepository = userRepository;
    }

    @Override
    public String login(String username, String password) {
        if (!validator.isValid(password)) {
            return "INVALID PASSWORD";
        }

        Users user = userRepository.findByUsername(username);
        if (user == null) {
            return "USER NOT FOUND";
        }
        if (user.getPassword().equals(password)) {
            return "Login Successful";
        }
        return "Wrong Password";
    }

    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }

    public Users getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }

    public String register(Users user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return "USERNAME ALREADY EXISTS";
        }

        userRepository.save(user);
        return "USER REGISTERED SUCCESSFULLY";
    }

        public String updateUser(Long id, Users newUserData) {
            Users existingUser = userRepository.findById(id).orElse(null);
        if(existingUser == null){
            return "USER NOT FOUND";
       }

       existingUser.setUsername(newUserData.getUsername());
       existingUser.setPassword(newUserData.getPassword());
       existingUser.setEmail(newUserData.getEmail());
       existingUser.setRole(newUserData.getRole());
       existingUser.setStatus(newUserData.getStatus());
        userRepository.save(existingUser);
        return "USER UPDATED SUCCESSFULLY";
    }

    public String deleteUser(Long id) {

        Users existingUser = userRepository.findById(id).orElse(null);
        if (existingUser == null) {
            return "USER NOT FOUND";
        }

        userRepository.deleteById(id);
        return "USER DELETED SUCCESSFULLY";
    }
}


