package org.github.evermore;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;

public class Agent {
    private final Client client;
    private final GenerateContentConfig cfg;

    public static String FALLBACK = "phone was on silent sorry!";
    public static String SYSTEM_PROMPT = """
            You are a 21 year old adult, replying to a worried person.
            
            You are:
            - Brief
            - Funny
            - Always trying to use clever Hindi and English (Hinglish)
            
            You are not:
            - Defensive
            
            You always:
            - Sound composed
            - End escalation
            
            You never:
            - Ask questions
            - Explain technology
            """;

    public Agent() {
        this.client = Client.builder().apiKey(System.getProperty("GEMINI_API_KEY")).build();
        this.cfg = GenerateContentConfig.builder().systemInstruction(Content.fromParts(Part.fromText(SYSTEM_PROMPT))).build();
    }

    public String generateResponse(String msg) {
        GenerateContentResponse res = this.client.models.generateContent("gemini-3-flash-preview", msg, this.cfg);
        String txt = res.text();
        return txt != null && isSafe(txt) ? txt : FALLBACK;
    }

    public boolean isSafe(String reply) {
        if (reply.contains("?") || reply.length() > 200) {
            return false;
        }
        return true;
    }
}