package com.grievance.portal.service;

import com.grievance.portal.entity.User;
import com.grievance.portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. Logic to Generate and Save OTP
    public String generateForgotPasswordOtp(String emailId) {
        Optional<User> userOptional = userRepository.findByEmailId(emailId);
        
        if (userOptional.isEmpty()) {
            return "User not found";
        }

        User user = userOptional.get();

        // Generate a random 6-digit OTP string
        String otp = String.format("%06d", new Random().nextInt(999999));
        
        // Set OTP expiry time to 5 minutes from now
        user.setOtp(otp);
        user.setOtpExpiryTime(LocalDateTime.now().plusMinutes(5));
        
        // Save the updated user object back into the database
        userRepository.save(user);

        // Print out to the server console for local testing purposes
        System.out.println(">>> [OTP SEND SIMULATION] OTP for " + emailId + " is: " + otp);

        return "OTP sent successfully";
    }

    // 2. Logic to Verify OTP
    public String verifyForgotPasswordOtp(String emailId, String userOtp) {
        Optional<User> userOptional = userRepository.findByEmailId(emailId);

        if (userOptional.isEmpty()) {
            return "User not found";
        }

        User user = userOptional.get();

        // Check if OTP was ever requested or generated
        if (user.getOtp() == null || user.getOtpExpiryTime() == null) {
            return "No OTP requested for this user";
        }

        // Check if the OTP has expired
        if (user.getOtpExpiryTime().isBefore(LocalDateTime.now())) {
            return "OTP has expired";
        }

        // Validate the entered OTP against the saved one
        if (user.getOtp().equals(userOtp)) {
            // Optional: Mark user as verified or ready for reset
            user.setOtpVerified(true);
            
            // Clear the OTP fields so it cannot be used a second time
            user.setOtp(null);
            user.setOtpExpiryTime(null);
            
            userRepository.save(user);
            return "OTP verified successfully";
        } else {
            return "Invalid OTP";
        }
    }
}