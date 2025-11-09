package com.logclientserver.usecase.log;

import com.logclientserver.infra.LogSessionManager;
import com.logclientserver.usecase.log.dto.SubscribeLogUsecaseInput;
import com.logclientserver.usecase.log.dto.SubscribeLogUsecaseOutput;
import com.logclientserver.usecase.log.port.in.SubscribeLogCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SubscribeLogUsecaseImpl implements SubscribeLogCommand {
    
    private final LogSessionManager logSessionManager;
    
    @Override
    public SubscribeLogUsecaseOutput execute(SubscribeLogUsecaseInput input) {
        logSessionManager.subscribeLog(input.session(), input.fileName());
        var message = String.format("Session : %s subscrube fileName : %s success.", input.session().getId(), input.fileName());
        return new SubscribeLogUsecaseOutput(message);
    }
    
}
