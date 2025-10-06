package com.paintingscollectors.user.service;

import com.paintingscollectors.painting.model.FavoritePainting;
import com.paintingscollectors.painting.model.Painting;
import com.paintingscollectors.user.model.User;
import com.paintingscollectors.user.repository.UserRepository;
import com.paintingscollectors.web.dto.RegisterRequest;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void userRegister(RegisterRequest registerRequest) {

        Optional<User> optionalUser = userRepository.findByUsernameOrEmail(registerRequest.getUsername(), registerRequest.getEmail());
        if (optionalUser.isPresent()) {
            throw new RuntimeException("User with [%s] username already exists".formatted(registerRequest.getUsername()));
        }

        if (!registerRequest.getPassword1().equals(registerRequest.getPassword2())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword1()))
                .email(registerRequest.getEmail())
                .paintings(new ArrayList<Painting>())
                .favoritePaintings(new ArrayList<FavoritePainting>())
                .build();

        userRepository.save(user);
        log.info("New user profile was registered in the system for user [{}].", registerRequest.getUsername());

    }

}
