package com.example.DairyManagement;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderExample {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "yagna23";
        String encryptedPassword = encoder.encode(rawPassword);
        System.out.println("Encrypted Password: " + encryptedPassword);
    }
}

