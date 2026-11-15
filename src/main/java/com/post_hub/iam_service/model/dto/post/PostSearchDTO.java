package com.post_hub.iam_service.model.dto.post;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.post_hub.iam_service.config.DateTimeConfig;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostSearchDTO implements Serializable {

    private Integer id;
    private String title;
    private String content;
    private Integer likes;
    private String image;
    @JsonSerialize(using = DateTimeConfig.class)
    private LocalDateTime created;
    private Boolean isDeleted;
    private String createdBy;
    private Integer commentsCount;

}
