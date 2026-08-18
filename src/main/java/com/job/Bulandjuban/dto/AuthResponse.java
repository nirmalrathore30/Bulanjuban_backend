package com.job.Bulandjuban.dto;

import com.job.Bulandjuban.entity.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {

    private String token;
    private String email;
    private UserRole role;
}
