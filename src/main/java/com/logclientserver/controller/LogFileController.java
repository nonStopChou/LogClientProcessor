package com.logclientserver.controller;


import com.logclientserver.controller.dto.GetFileListDto;
import com.logclientserver.infra.FileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController("/v1")
@RequiredArgsConstructor
public class LogFileController {
    
    private final FileRepository fileRepository;
    
    @GetMapping
    public GetFileListDto getFileList() {
        return new GetFileListDto(fileRepository.getFileList());
    }
    
}
