package com.logclientserver.config;

import com.logclientserver.channel.ClientWebEndpoint;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.server.standard.ServerEndpointExporter;

@Getter
@Configuration
public class WebSocketConfiguration {

    @Value(value = "${socket.server.url}")
    String socketServerURL;
    
    @Bean
    public ServerEndpointExporter serverEndpointExporter (){

        ServerEndpointExporter exporter = new ServerEndpointExporter();

        // 手动注册 WebSocket 端点
        exporter.setAnnotatedEndpointClasses(ClientWebEndpoint.class);

        return exporter;
    }
}