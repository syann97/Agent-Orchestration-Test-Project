package agent_test.github.com.agenttest.controller;

import agent_test.github.com.agenttest.mcp.tools.ProjectService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class DebugController {

    private final ApplicationContext context;

    public DebugController(ApplicationContext context) {
        this.context = context;
    }

    // 1번 테스트: 빈이 진짜 동작하는지 확인 (이게 성공하면 빈 생성 완벽한 거임)
    @GetMapping("/debug/test-bean")
    public String testBean() {
        ProjectService service = context.getBean(ProjectService.class);
        return "빈 직접 실행 결과: " + service.createFolder("/test/my-folder");
        // 출력 기대값: "빈 직접 실행 결과: created: /test/my-folder"
    }

    // 2번 테스트: MCP 서버에 Tool로 진짜 등록되었는지 확인
    @GetMapping("/debug/tools")
    public List<String> registeredTools() {
        // 내가 방금 추가하라고 했던 McpToolConfig(ToolCallbackProvider)가 잘 작동하는지 확인
        return context.getBeansOfType(ToolCallbackProvider.class).values().stream()
                .flatMap(provider -> java.util.Arrays.stream(provider.getToolCallbacks()))
                .map(callback -> "등록된 툴 이름: " + callback.getToolDefinition().name() +
                        " / 설명: " + callback.getToolDefinition().description())
                .collect(Collectors.toList());
        // 출력 기대값: ["등록된 툴 이름: createFolder / 설명: 폴더 생성"]
    }
}