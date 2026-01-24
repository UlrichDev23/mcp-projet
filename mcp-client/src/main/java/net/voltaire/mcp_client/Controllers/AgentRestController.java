package net.voltaire.mcp_client.Controllers;

import net.voltaire.mcp_client.agents.AIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgentRestController {
    private AIAgent aiAgent;

    public AgentRestController(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }
    @GetMapping("/chat")
    public String chat(String query){
        return aiAgent.askLLM(query);
    }
}
