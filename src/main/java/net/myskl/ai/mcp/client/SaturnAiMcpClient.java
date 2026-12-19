package net.myskl.ai.mcp.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "net.myskl.ai.mcp.client")
@ConfigurationPropertiesScan
@SpringBootApplication
public class SaturnAiMcpClient {

    static void main(String[] args) {
        SpringApplication.run(SaturnAiMcpClient.class, args);
    }
}
