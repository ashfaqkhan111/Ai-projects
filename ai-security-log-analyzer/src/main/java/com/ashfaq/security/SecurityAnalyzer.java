package com.ashfaq.security;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SecurityAnalyzer {

    public Map<String, Integer> countFailedAttempts(List<String> logs){
        Map<String, Integer> failedAttempts = new HashMap<>();

        for (String log : logs){
            if (log.contains("Failed password")){
                String [] parts = log.split(" ");

                for (int i=0; i < parts.length; i++){
                    if (parts[i].equals("from") && i+1 < parts.length){
                        String ipAddress = parts[i+1];

                        failedAttempts.put(ipAddress, failedAttempts.getOrDefault(ipAddress, 0)+1);
                        break;
                    }
                }
            }
        }
        return failedAttempts;
    }
    
}
