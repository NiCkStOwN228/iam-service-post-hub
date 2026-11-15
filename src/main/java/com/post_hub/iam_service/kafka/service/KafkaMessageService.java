package com.post_hub.iam_service.kafka.service;

import com.post_hub.iam_service.kafka.MessageProducer;
import com.post_hub.iam_service.kafka.model.utils.ActionType;
import com.post_hub.iam_service.kafka.model.utils.PriorityType;
import com.post_hub.iam_service.kafka.model.utils.UtilMessage;
import com.post_hub.iam_service.model.constants.ApiKafkaMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaMessageService {
    private final MessageProducer messageProducer;

    /* UserServiceImpl messages */
    public void sendUserCreatedMessage(Integer userId, String username) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.CREATE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.USER_CREATED.getMessage(username))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendUserUpdatedMessage(Integer userId, String username) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.UPDATE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.USER_UPDATED.getMessage(username))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendUserDeletedMessage(Integer userId, String username) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.DELETE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.USER_DELETED.getMessage(username))
                .build();
        messageProducer.sendLogs(message);
    }

    /* PostServiceImpl messages */
    public void sendPostCreatedMessage(Integer userId, String username, String postTitle) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.CREATE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.POST_CREATED.getMessage(username, postTitle))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendPostUpdatedMessage(Integer userId, String username, String postTitle) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.UPDATE)
                .priorityType(PriorityType.MEDIUM)
                .message(ApiKafkaMessage.POST_UPDATED.getMessage(username, postTitle))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendPostDeletedMessage(Integer userId, String username, String postTitle) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.DELETE)
                .priorityType(PriorityType.LOW)
                .message(ApiKafkaMessage.POST_DELETED.getMessage(username, postTitle))
                .build();
        messageProducer.sendLogs(message);
    }

    /* CommentServiceImpl messages */
    public void sendCommentCreatedMessage(Integer userId, String username, String commentMessage) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.CREATE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.COMMENT_CREATED.getMessage(username, commentMessage))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendCommentUpdatedMessage(Integer userId, String username, String commentMessage) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.UPDATE)
                .priorityType(PriorityType.MEDIUM)
                .message(ApiKafkaMessage.COMMENT_UPDATED.getMessage(username, commentMessage))
                .build();
        messageProducer.sendLogs(message);
    }

    public void sendCommentDeletedMessage(Integer userId, String username, String commentMessage) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.DELETE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.COMMENT_DELETED.getMessage(username, commentMessage))
                .build();
        messageProducer.sendLogs(message);
    }

    /* AuthServiceImpl messages */
    public void sendUserRegisteredMessage(Integer userId, String username) {
        UtilMessage message = UtilMessage.builder()
                .userId(userId)
                .actionType(ActionType.CREATE)
                .priorityType(PriorityType.HIGH)
                .message(ApiKafkaMessage.USER_REGISTERED.getMessage(username))
                .build();
        messageProducer.sendLogs(message);
    }
}
