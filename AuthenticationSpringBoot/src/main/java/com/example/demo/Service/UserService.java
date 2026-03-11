package com.example.demo.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= REGISTER USER =================
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setOtpVerified(false);
        user.setOtp(null);
        return userRepository.save(user);
    }

    // ================= GENERATE & SEND OTP =================
    public void sendOtp(User user) {

        String otp = generateOtp();

        user.setOtp(otp);
        user.setOtpVerified(false);
        userRepository.save(user);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Your OTP for Login");
        message.setText("Hello " + user.getUsername()
                + ",\n\nYour OTP is: " + otp
                + "\n\nThis OTP is valid for a short time.");

        mailSender.send(message);
    }

    // ================= VERIFY OTP =================
    public boolean verifyOtp(String username, String otp) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            if (otp.equals(user.getOtp())) {
                user.setOtpVerified(true);
                user.setOtp(null); // clear OTP after verification
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }

    // ================= OTP GENERATOR =================
    private String generateOtp() {
        return String.valueOf((int) (Math.random() * 900000) + 100000);
    }
}
