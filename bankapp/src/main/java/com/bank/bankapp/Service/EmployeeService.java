package com.bank.bankapp.Service;

import org.springframework.stereotype.Service;
@Service
public class EmployeeService implements LoginService{

    @Override
    public String login(String username, String password){
        if(username.equals("employee")
        && password.equals("1234")){

            return "EMPLOYEE";
        }

        return "INVALID";
    }

}
