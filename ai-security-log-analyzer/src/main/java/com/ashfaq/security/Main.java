package com.ashfaq.security;

import java.net.http.HttpClient;
import java.util.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception{
        OllamaClient ollama = new OllamaClient(HttpClient.newHttpClient(),new ObjectMapper());

        Scanner sc = new Scanner(System.in);

        System.out.print("please enter your question:");
        String prompt = sc.nextLine();

        String answer = ollama.generateResponse(prompt);
        System.out.println("====Ai Answer====");
        System.out.println(answer);

    }
    
}
