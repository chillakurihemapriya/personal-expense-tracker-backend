package org.example.service;

import org.example.dto.AppUserDTO;
import org.example.dto.AuthDTO;
import org.example.dto.AuthResponseDTO;
import org.example.model.AppUser;
import org.example.utils.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService{

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserService userService, PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponseDTO registerUser(AppUserDTO appUserDTO) {
        if(userService.findByUserName(appUserDTO.getUserName()) != null)
        {
            return new AuthResponseDTO(null,"error: Username is already taken");
        }

        AppUser appUser = new AppUser(); //entity can never be autowired, an object should be created for it. here AppUser is an entity
        appUser.setFullName(appUserDTO.getFullName());
        appUser.setUserName(appUserDTO.getUserName());
        appUser.setPassword(passwordEncoder.encode(appUserDTO.getPassword()));
        userService.saveUser(appUser);

        AuthDTO authDTO = new AuthDTO();
        authDTO.setUserName(appUserDTO.getUserName());
        authDTO.setPassword(appUserDTO.getPassword());

        return loginUser(authDTO);
    }

    @Override
    public AuthResponseDTO loginUser(AuthDTO authDTO) {

        try{
            Authentication authentication = authenticationManager.authenticate
                    (new UsernamePasswordAuthenticationToken(authDTO.getUserName(),authDTO.getPassword()));
            final String token = jwtUtil.generateToken(authDTO.getUserName());
            return new AuthResponseDTO(token, "success");
        }
        catch(BadCredentialsException e)
        {
            return new AuthResponseDTO(null,"error: invalid Username or password");
        }
            }
}
