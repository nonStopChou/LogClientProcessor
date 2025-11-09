package com.logclientserver.channel.dto;

public record AnalysisResult(
        String logFileName,
        long totalLines,
        long totalErrors,
        long totalWarns,
        long totalInfos,
        long totalUUIDs,
        long totalDuration
) {

}