package com.logclientserver.usecase.log.dto;

public record PushAnalysisToClientUsecaseInput(
        String fileName,
        String message
) {
}
