package com.montpay.api.User;

import com.montpay.api.Exception.DTO.ErrorResponseDTO;
import com.montpay.api.Exception.DTO.ValidationErrorDTO;
import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserFilterDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
@Tag(name = "Users", description = "User management routes")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(
            summary = "Create a user",
            description = "Route that create a user"
    )
    @ApiResponses( value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User created successfully.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserResponseDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Unique key violated.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ValidationErrorDTO.class)
                    )
            ),

    })
    public ResponseEntity<UserResponseDTO> insert(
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

    @GetMapping
    @Operation(
            summary = "List all users",
            description = "Route that show all users (support filters and pagination)"
    )
    public ResponseEntity<Page<UserResponseDTO>> findAll(
            @ParameterObject
            @ModelAttribute
            UserFilterDTO userFilterDTO,

            @ParameterObject
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(userService.findAll(userFilterDTO, pageable));
    }
}
