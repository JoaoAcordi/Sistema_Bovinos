
package api.mcp;

import java.util.List;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import api.dto.BoiResponseDTO;
import api.model.StatusBoi;
import api.service.BoiService;

@Component
public class BoiMcpTools {

    private final BoiService boiService;

    public BoiMcpTools(BoiService boiService) {
        this.boiService = boiService;
    }

    @McpTool(
        name = "listar_bois_ativos",
        description = "Lista todos os bois ativos no sistema."
    )
    public List<BoiResponseDTO> listarBoisAtivos() {
        return boiService.listar(StatusBoi.ATIVO, null);
    }

    @McpTool(
        name = "buscar_boi_por_microchip",
        description = "Busca um boi pelo código do microchip."
    )
    public BoiResponseDTO buscarBoiPorMicrochip(
        @McpToolParam(
            description = "Código do microchip do boi",
            required = true
        ) String microchip
    ) {
        return boiService.buscarPorMicrochip(microchip);
    }
}
