package com.ashfaq.security;

import java.io.IOException;
import java.net.http.HttpClient;
import java.util.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception{
        OllamaClient ollama = new OllamaClient(HttpClient.newHttpClient(),new ObjectMapper());

        SecurityLogReader reader = new SecurityLogReader();

        SecurityAnalyzer securityAnalyzer = new SecurityAnalyzer();

     



        Scanner sc = new Scanner(System.in);

        // System.out.print("please enter your question:");
        // String prompt = sc.nextLine();

        // String answer = ollama.generateResponse(prompt);
        // System.out.println("====Ai Answer====");
        // System.out.println(answer);


        try {
            List<String> logs = reader.readLogs("logs/sample_auth.log");

            System.out.println("Security Log Entries");
            System.out.println("-----------------------");

            for (String log : logs){
                System.out.println(log);
            }

                 System.out.println("\nTotal log entries: "+logs.size());

            Map<String, Integer> results = securityAnalyzer.countFailedAttempts(logs);

        System.out.println("\n======Security Analysis======");

        for (Map.Entry<String, Integer> entry : results.entrySet()){
            System.out.println("IP : "+entry.getKey() + " | Failed attempts: "+entry.getValue());
        }

        StringBuilder prompt  = new StringBuilder();

        prompt.append("Your are a cybersecurity analyst\n");
        prompt.append("analyze the following linux logs result \n");
        prompt.append("Identify possible security threats and provide recommendations\n\n");
        prompt.append("Failed login attempts:\n");

        for (Map.Entry<String, Integer> entry : results.entrySet()){
            prompt.append("IP Address: ").append(entry.getKey()).append(" | Failed Attempts: ")
            .append(entry.getValue()).append("\n");
        }

        String answer = ollama.generateResponse(prompt.toString());

        System.out.println("===AI Analysis=====");
        System.out.println(answer);

       
        }catch(IOException e){
            System.out.println("Error reading logs: "+e.getMessage());
        }

           

    }

    
    
}
