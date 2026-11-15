package com.post_hub.iam_service.model.dto.user;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.post_hub.iam_service.config.DateTimeConfig;
import com.post_hub.iam_service.model.dto.role.RoleDTO;
import com.post_hub.iam_service.model.enums.RegistrationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO implements Serializable {

    private Integer id;
    private String username;
    private String email;
    @JsonSerialize(using = DateTimeConfig.class)
    private LocalDateTime created;
    @JsonSerialize(using = DateTimeConfig.class)
    private LocalDateTime lastLogin;

    private RegistrationStatus registrationStatus;
    private List<RoleDTO> roles;

}
