
package api;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agente")
public class AgenteController {

    private final ChatClient chatClient;

    public AgenteController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/perguntar")
    public ResponseEntity<RespostaAgente> perguntar(
            @RequestBody PerguntaAgente pergunta) {

        if (pergunta == null || pergunta.mensagem() == null
                || pergunta.mensagem().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new RespostaAgente("Envie uma pergunta."));
        }

        String resposta = chatClient.prompt()
                .system("""
                    Você é o assistente do sistema BoiChip.

                    Responda sempre em português do Brasil.

                    Para consultar bois ativos, utilize obrigatoriamente
                    a ferramenta listar_bois_ativos.

                    Para procurar um boi pelo microchip, utilize
                    obrigatoriamente a ferramenta buscar_boi_por_microchip.

                    Nunca invente informações.
                    Apresente os resultados encontrados de forma clara.
                    """)
                .user(pergunta.mensagem())
                .call()
                .content();

        return ResponseEntity.ok(new RespostaAgente(resposta));
    }

    public record PerguntaAgente(String mensagem) {}

    public record RespostaAgente(String resposta) {}
}
