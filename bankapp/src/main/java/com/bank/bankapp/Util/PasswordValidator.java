package com.bank.bankapp.Util;

import org.springframework.stereotype.Component;

@Component
public class PasswordValidator {
    public boolean isValid(String password) {
        return password.length() >= 4;
    }
}