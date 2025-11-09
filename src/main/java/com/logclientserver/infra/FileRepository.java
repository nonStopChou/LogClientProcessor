package com.logclientserver.infra;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class FileRepository {
    
    private final Set<String> fileListSet = Collections.newSetFromMap(new ConcurrentHashMap<>());
    
    public void addFile(String name) {
        fileListSet.add(name);
    }
    
    public void removeFile(String name) {
        fileListSet.remove(name);
    }
    
    public List<String> getFileList() {
        return fileListSet.stream().toList();
    }
    
}
