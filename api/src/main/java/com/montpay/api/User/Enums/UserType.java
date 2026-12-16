package com.montpay.api.User.Enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Types of user")
public enum UserType {

    @Schema(description = "Normal user")
    USER,

    @Schema(description = "Admin user")
    ADMIN
}
