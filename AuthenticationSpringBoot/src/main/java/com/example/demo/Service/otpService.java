package com.example.demo.Service;


import java.util.Random;
import org.springframework.stereotype.Service;

@Service
public class otpService {

    public String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }
}
