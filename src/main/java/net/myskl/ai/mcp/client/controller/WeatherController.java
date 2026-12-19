package net.myskl.ai.mcp.client.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WeatherController {

    private final ChatClient weatherChatClient;

    public WeatherController(ChatClient weatherChatClient) {
        this.weatherChatClient = weatherChatClient;
    }

    @GetMapping("/weather/ask")
    public String getWeather(@RequestParam(name = "question") String question) {

        return weatherChatClient.prompt()
                .advisors(SimpleLoggerAdvisor.builder().build())
                .user(question)
                .call().content();
    }
}
