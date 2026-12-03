package com.wedneyalmeida.springboot.controllers.docs;

import com.wedneyalmeida.springboot.data.dto.security.AccountCredentialsDTO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public interface AuthControllerDocs {
    @Operation(summary = "Authenticates an user and returns a token")
    ResponseEntity<?> singIn(@RequestBody AccountCredentialsDTO credentials);

    @PostMapping(value = "/createUser",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    AccountCredentialsDTO create(@RequestBody AccountCredentialsDTO credentials);

    @Operation(summary = "Refresh token for authenticated user and returns a token")
    ResponseEntity<?> refreshToken(String username, String refreshToken);
}
