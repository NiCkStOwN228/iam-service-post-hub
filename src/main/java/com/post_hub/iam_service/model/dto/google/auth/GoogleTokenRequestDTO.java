package com.post_hub.iam_service.model.dto.google.auth;

import lombok.*;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class GoogleTokenRequestDTO {
    private String credential;
}
