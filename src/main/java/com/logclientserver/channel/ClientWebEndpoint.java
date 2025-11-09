package com.logclientserver.channel;

import com.logclientserver.adapter.parser.MessageParser;
import com.logclientserver.infra.LogSessionManager;
import com.logclientserver.usecase.log.dto.SubscribeLogUsecaseInput;
import com.logclientserver.usecase.log.port.in.SubscribeLogCommand;
import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@ServerEndpoint(value = "/client/log")
@Component
public class ClientWebEndpoint {
    
    private Session session;
    
    private static LogSessionManager logSessionManager;
    
    private static SubscribeLogCommand subscribeLogCommand;
    
    @Autowired
    public void init(LogSessionManager logSessionManager, SubscribeLogCommand subscribeLogCommand) {
        ClientWebEndpoint.logSessionManager = logSessionManager;
        ClientWebEndpoint.subscribeLogCommand = subscribeLogCommand;
    }

    @OnMessage
    public void onMessage(String message) throws IOException {
        var action = MessageParser.parseAction(message);
        var args = MessageParser.parseArgs(message);
        log.info("Action : {} with Args : {}", action, args);
        if(Strings.CI.equals(action, "Subscribe")) {
            var result = subscribeLogCommand.execute(new SubscribeLogUsecaseInput(args.get(0), this.session));
            log.info("Result : {}", result);
        }
    }

    @OnOpen
    public void onOpen(Session session, EndpointConfig endpointConfig) {
        this.session = session;
        log.info("New Connection from : {}", session.getId());
    }

    @OnClose
    public void onClose(CloseReason closeReason) {
        logSessionManager.unsubscribeLog(session);
        log.info("Session Close for : {} with reason : {}", session.getId(), closeReason);
    }

    @OnError
    public void onError(Throwable throwable) throws IOException {
        log.info("Connection Error Session ID : {} with {}", this.session.getId(), throwable.getMessage());
        this.session.close(new CloseReason(CloseReason.CloseCodes.UNEXPECTED_CONDITION, throwable.getMessage()));
    }

    
}
