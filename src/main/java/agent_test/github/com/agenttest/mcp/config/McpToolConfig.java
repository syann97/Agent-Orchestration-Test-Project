package agent_test.github.com.agenttest.mcp.config;

import agent_test.github.com.agenttest.mcp.tools.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class McpToolConfig {
    private final ProjectService projectService;

    @Bean
    public ToolCallbackProvider mcpTools() {
        return MethodToolCallbackProvider.builder()
                .toolObjects(projectService)
                .build();
    }
}