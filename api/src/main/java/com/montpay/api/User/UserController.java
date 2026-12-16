package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
@Tag(name = "Users", description = "User management routes")
public class UserController {

    private UserService userService;

    @PostMapping
    @Operation(
            summary = "Create a user",
            description = "Route that create a user"
    )
    @ApiResponses( value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserResponseDTO.class)
                    )
            )
    })
    public ResponseEntity create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Required body to create a user",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CreateUserDTO.class)
                    )
            )
            @Valid @RequestBody CreateUserDTO createUserDTO
    ) {
        var userResponseDTO = userService.insert(createUserDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(userResponseDTO);
    }

    public UserController(UserService userService) {
        this.userService = userService;
    }
}
