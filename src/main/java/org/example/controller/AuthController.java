package org.example.controller;

import org.example.dto.AppUserDTO;
import org.example.dto.AuthDTO;
import org.example.dto.AuthResponseDTO;
import org.example.model.AppUser;
import org.example.service.AuthService;
import org.example.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import static org.springframework.http.ResponseEntity.badRequest;
import static org.springframework.http.ResponseEntity.ok;

@CrossOrigin(origins = "*")
@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
        }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDTO> signup(@RequestBody AppUserDTO appUserDTO){ //RequestBody takes json data from HTTP
        // and covert it into a java object.
        AuthResponseDTO response = authService.registerUser(appUserDTO); //calls the user-registration logic,
        // saves the user, generates a response (usually JWT + message), and stores it in response

        if("success".equals(response.getMessage()))
        {
            return ResponseEntity.ok(response);
        }
        else{
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> signup(@RequestBody AuthDTO authDTO){ //RequestBody takes json data from HTTP
        // and covert it into a java object.
        AuthResponseDTO response = authService.loginUser(authDTO); //calls the user-registration logic,
        // saves the user, generates a response (usually JWT + message), and stores it in response

        if("success".equals(response.getMessage()))
        {
            return ResponseEntity.ok(response);
        }
        else{
            return ResponseEntity.badRequest().body(response);
        }
    }


}
