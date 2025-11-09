package com.logclientserver.commandline;

import com.logclientserver.channel.LogServerEndpoint;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class LogClientRunner implements CommandLineRunner {
    
    private final LogServerEndpoint logServerEndpoint;
    
    @Override
    public void run(String... args) throws Exception {
        log.info("Starting WebSocket connection for LogServer...");
        try {
            logServerEndpoint.connect();
        } catch (Exception e) {
            log.error("Connection to LogServer Fail.", e);
        }
    }
}
