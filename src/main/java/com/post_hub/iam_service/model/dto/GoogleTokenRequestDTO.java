package com.post_hub.iam_service.model.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class GoogleTokenRequestDTO {
    private String credential;
}
