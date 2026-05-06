package com.example.spring_ai_function.Controller;

import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FunctionController {

    ChatModel chatModel;

    public String prompts(@RequestParam(value = "message",defaultValue = "what is the weather in bengaluru") String message){

        UserMessage userMessage = new UserMessage(message);
        ChatResponse response = chatModel.call(new Prompt(List.of(userMessage), OpenAiChatOptions.builder().toolChoice("getWeather")
                .build()
        ));

        return response.getResult().getOutput().getText();

    }
}
