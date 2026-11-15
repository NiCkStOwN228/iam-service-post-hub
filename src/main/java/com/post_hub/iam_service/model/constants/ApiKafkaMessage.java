package com.post_hub.iam_service.model.constants;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ApiKafkaMessage {

    USER_CREATED("User '%s' was successfully created"),
    USER_UPDATED("User '%s' was successfully updated"),
    USER_DELETED("User '%s' was successfully deleted"),

    POST_CREATED("User '%s' created post titled: '%s'"),
    POST_UPDATED("User '%s' updated post titled: '%s'"),
    POST_DELETED("User '%s' deleted post titled: '%s'"),

    COMMENT_CREATED("User '%s' created comment: '%s'"),
    COMMENT_UPDATED("User '%s' updated comment: '%s'"),
    COMMENT_DELETED("User '%s' deleted comment: '%s'"),

    USER_REGISTERED("User '%s' was successfully registered"),
    ;

    private final String value;

    public String getMessage(Object... args) {
        return String.format(value, args);
    }
}
