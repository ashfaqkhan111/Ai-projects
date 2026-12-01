package com.ashfaq.security;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SecurityLogReader {
        public List<String> readLogs(String filePath) throws IOException{
            Path path = Path.of(filePath);

            if(!Files.exists(path)){
                throw new IOException("Log file not found: "+filePath);
            }

            return Files.readAllLines(path);
        }
}
