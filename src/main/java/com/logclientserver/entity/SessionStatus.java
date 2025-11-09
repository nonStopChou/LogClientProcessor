package com.logclientserver.entity;


import jakarta.websocket.Session;

public record SessionStatus(
        Session session,
        String fileName
) {
    
}
