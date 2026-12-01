package api;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgenteConfig {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder,
            SyncMcpToolCallbackProvider ferramentasMcp) {

        return builder
                .defaultToolCallbacks(ferramentasMcp)
                .build();
    }
}
