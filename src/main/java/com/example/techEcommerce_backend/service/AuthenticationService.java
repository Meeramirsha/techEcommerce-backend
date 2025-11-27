package com.example.techEcommerce_backend.service;

import com.example.techEcommerce_backend.config.AuthenticationMessage;
import com.example.techEcommerce_backend.exceptions.AuthenticationFailException;
import com.example.techEcommerce_backend.repository.ITokenRepository;
import com.example.techEcommerce_backend.repository.entity.AuthenticationToken;
import com.example.techEcommerce_backend.repository.entity.User;
import com.example.techEcommerce_backend.utils.Helper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    @Autowired
    ITokenRepository tokenRepository;


    public void authenticate(String token) throws AuthenticationFailException {
        if (!Helper.notNull(token)) {
            throw new AuthenticationFailException(AuthenticationMessage.AUTH_TOEKN_NOT_PRESENT);
        }
        if (!Helper.notNull(getUser(token))) {
            throw new AuthenticationFailException(AuthenticationMessage.AUTH_TOEKN_NOT_VALID);
        }
    }

    public User getUser(String token) {
        AuthenticationToken authenticationToken = tokenRepository.findTokenByToken(token);
        if (Helper.notNull(authenticationToken)) {
            if (Helper.notNull(authenticationToken.getUser())) {
                return authenticationToken.getUser();
            }
        }
        return null;
    }

    public void saveConfirmationToken(AuthenticationToken authenticationToken) {
        tokenRepository.save(authenticationToken);
    }

    public AuthenticationToken getToken(User user) {
        return  tokenRepository.findTokenByUser(user);
    }

}
