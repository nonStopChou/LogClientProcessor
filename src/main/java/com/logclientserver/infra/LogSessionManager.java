package com.logclientserver.infra;

import com.logclientserver.entity.SessionStatus;
import jakarta.websocket.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class LogSessionManager {
    
    private final ConcurrentHashMap<String, Set<Session>> logToSessionSetMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, SessionStatus> sessionStatusMap = new ConcurrentHashMap<>();
    
    public void subscribeLog(Session session, String fileName) {
        var id = session.getId();
        if(sessionStatusMap.containsKey(id)) {
            var sessionStatus = sessionStatusMap.get(id);
            var prevWatchFile = sessionStatus.fileName();
            logToSessionSetMap.get(prevWatchFile).remove(session);
        }
        var sessionStatus = new SessionStatus(session, fileName);
        
        var sessionSet = logToSessionSetMap.getOrDefault(fileName, new HashSet<>());
        sessionSet.add(session);
        logToSessionSetMap.put(fileName, sessionSet);
        sessionStatusMap.put(id, sessionStatus);
    }
    
    public List<Session> getFileWatcher(String fileName) {
        if (logToSessionSetMap.containsKey(fileName)) {
            return logToSessionSetMap.get(fileName).stream().toList();
        }
        return new ArrayList<>();
    }
    
    public void unsubscribeLog(Session session) {
        if(sessionStatusMap.containsKey(session.getId())) {
            var sessionStatsus = sessionStatusMap.get(session.getId());
            var prevFileName = sessionStatsus.fileName();
            logToSessionSetMap.get(prevFileName).remove(session);
            sessionStatusMap.remove(session.getId());
        }
    }
    
    
}
