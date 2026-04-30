package agent_test.github.com.agenttest.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class ProjectService {

    @Tool(description = "폴더 생성")
    public String createFolder(
            @ToolParam(description = "생성할 폴더 경로") String path
    ) {
        return "created: " + path;
    }


}