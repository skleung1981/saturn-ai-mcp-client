package net.myskl.ai.mcp.client.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WeatherConfig {

    private final ToolCallbackProvider weatherToolCallBackProvider;

    public WeatherConfig(ToolCallbackProvider weatherToolCallBackProvider) {
        this.weatherToolCallBackProvider = weatherToolCallBackProvider;
    }

    @Bean
    ChatClient weatherChatClient(ChatClient.Builder builder) {
        return builder.defaultSystem("""
                        You are weather assistant, report weather information.
                        Answer concisely. If you don't know something, say so instead of guessing.
                        """)
                .defaultTools(weatherToolCallBackProvider)
                .build();
    }

}
