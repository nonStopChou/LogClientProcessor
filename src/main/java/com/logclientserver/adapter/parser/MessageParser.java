package com.logclientserver.adapter.parser;


import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class MessageParser {
    
    public static String parseAction(String message) {
        return StringUtils.substringBetween(message, "[ACTION]");
    }
    
    public static List<String> parseArgs(String message) {
        var argsStr = StringUtils.substringBetween(message, "[ARGS]");
        return List.of(StringUtils.split(argsStr, ";"));
    }
    
}
