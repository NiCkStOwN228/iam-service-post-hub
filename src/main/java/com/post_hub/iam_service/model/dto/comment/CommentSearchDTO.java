package com.post_hub.iam_service.model.dto.comment;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.post_hub.iam_service.config.DateTimeConfig;
import com.post_hub.iam_service.model.dto.post.PostOwnerDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentSearchDTO implements Serializable {

    private Integer id;
    private String message;
    private PostOwnerDTO owner;
    private Integer postId;
    @JsonSerialize(using = DateTimeConfig.class)
    private LocalDateTime created;
    @JsonSerialize(using = DateTimeConfig.class)
    private LocalDateTime updated;
    private Boolean isDeleted;

}
