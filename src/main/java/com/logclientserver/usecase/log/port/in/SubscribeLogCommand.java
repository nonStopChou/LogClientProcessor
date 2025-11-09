package com.logclientserver.usecase.log.port.in;

import com.logclientserver.usecase.log.dto.SubscribeLogUsecaseInput;
import com.logclientserver.usecase.log.dto.SubscribeLogUsecaseOutput;

public interface SubscribeLogCommand {

    SubscribeLogUsecaseOutput execute(SubscribeLogUsecaseInput input);
    
}
