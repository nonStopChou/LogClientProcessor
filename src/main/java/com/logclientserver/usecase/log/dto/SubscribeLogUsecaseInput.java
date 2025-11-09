package com.logclientserver.usecase.log.dto;

import jakarta.websocket.Session;

public record SubscribeLogUsecaseInput(
        String fileName,
        Session session
) {
}
