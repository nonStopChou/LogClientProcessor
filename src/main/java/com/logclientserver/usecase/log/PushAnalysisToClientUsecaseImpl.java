package com.logclientserver.usecase.log;

import com.logclientserver.infra.LogSessionManager;
import com.logclientserver.usecase.log.dto.PushAnalysisToClientUsecaseInput;
import com.logclientserver.usecase.log.dto.PushAnalysisToClientUsecaseOutput;
import com.logclientserver.usecase.log.port.in.PushAnalysisToClientCommand;
import jakarta.websocket.Session;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class PushAnalysisToClientUsecaseImpl implements PushAnalysisToClientCommand {
    
    private final LogSessionManager logSessionManager;
    
    @Override
    public PushAnalysisToClientUsecaseOutput execute(PushAnalysisToClientUsecaseInput input) {
        List<Session> sessionList = logSessionManager.getFileWatcher(input.fileName());
        sessionList.stream().filter(Session::isOpen)
                .forEach(session -> {
                    try {
                        session.getBasicRemote().sendText(input.message());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
        return new PushAnalysisToClientUsecaseOutput("Normal End.");
    }
    
}
