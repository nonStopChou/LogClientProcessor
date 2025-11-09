package com.logclientserver.channel;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.logclientserver.channel.dto.AnalysisResult;
import com.logclientserver.config.WebSocketConfiguration;
import com.logclientserver.usecase.log.dto.PushAnalysisToClientUsecaseInput;
import com.logclientserver.usecase.log.port.in.PushAnalysisToClientCommand;
import jakarta.websocket.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.util.concurrent.TimeUnit;

@Slf4j
@ClientEndpoint
@Component
public class LogServerEndpoint {

    private Session session;
    private final WebSocketContainer webSocketContainer = ContainerProvider.getWebSocketContainer();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    @Autowired
    private WebSocketConfiguration webSocketConfig;
    
    @Autowired
    private PushAnalysisToClientCommand pushAnalysisToClientCommand;
    
    public void connect() throws DeploymentException, IOException {
        log.info("Attempting to connect to Server A at: {}", webSocketConfig.getSocketServerURL());
        webSocketContainer.connectToServer(this, URI.create(webSocketConfig.getSocketServerURL()));
    }
    
    @OnOpen
    public void onOpen(Session session) {
        this.session = session;
        log.info("New Connection from : {}", session.getId());
    }
    
    @OnMessage
    public void onMessage(String message) throws IOException {
        log.info("Receive message from server : {}", message);
        var analysisResult = objectMapper.readValue(message, AnalysisResult.class);
        try {
            var fileName = analysisResult.logFileName();
            var output = pushAnalysisToClientCommand.execute(new PushAnalysisToClientUsecaseInput(fileName, message));
            log.info("FileName : {}, Result : {}", fileName, output.result());
        } catch (RuntimeException e) {
            log.error("BYPASS");
        }

    }


    @OnClose
    public void onClose(CloseReason closeReason) {
        this.session = null;
        log.info("Connection close due to {}", closeReason.getReasonPhrase());
        reconnect();
    }

    @OnError
    public void onError(Throwable throwable) throws IOException {
        log.info("Connection Error Session ID : {} with {}", this.session.getId(), throwable.getMessage());
        this.session.close(new CloseReason(CloseReason.CloseCodes.UNEXPECTED_CONDITION, throwable.getMessage()));
        this.session = null;
        reconnect();
    }

    private void reconnect() {
        try {
            // 等待一小段時間後重連
            TimeUnit.SECONDS.sleep(5);
            connect();
        } catch (InterruptedException | DeploymentException | IOException e) {
            log.error("Reconnection attempt failed: {}", e.getMessage());
        }
    }
    
}
