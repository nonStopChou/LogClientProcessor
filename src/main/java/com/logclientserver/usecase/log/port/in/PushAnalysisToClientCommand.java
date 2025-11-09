package com.logclientserver.usecase.log.port.in;

import com.logclientserver.usecase.log.dto.PushAnalysisToClientUsecaseInput;
import com.logclientserver.usecase.log.dto.PushAnalysisToClientUsecaseOutput;

public interface PushAnalysisToClientCommand {

    PushAnalysisToClientUsecaseOutput execute(PushAnalysisToClientUsecaseInput input);
    
}
