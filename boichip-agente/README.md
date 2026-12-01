# BoiChip - Agente de IA

Projeto separado que conecta o Ollama ao servidor MCP do BoiChip.

## Pré-requisitos

- Java 17
- Ollama instalado
- Modelo `llama3.2:3b` baixado
- Servidor BoiChip iniciado na porta 8080 e MCP disponível em `/mcp`

## Execução

1. Deixe o Ollama em execução e confirme o modelo:

   ```powershell
   ollama list
   ```

2. Inicie o servidor BoiChip na pasta original:

   ```powershell
   .\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
   ```

3. Abra outro terminal nesta pasta `boichip-agente` e compile:

   ```powershell
   ..\template-projeto-final\mvnw.cmd -f pom.xml -DskipTests compile
   ```

4. Inicie o agente:

   ```powershell
   ..\template-projeto-final\mvnw.cmd -f pom.xml spring-boot:run
   ```

5. Em outro terminal, faça uma pergunta:

   ```powershell
   Invoke-RestMethod -Method Post `
     -Uri http://localhost:8081/agente/perguntar `
     -ContentType "application/json" `
     -Body '{"mensagem":"Quais bois estão ativos no sistema?"}'
   ```

## Perguntas para demonstrar

- Quais bois estão ativos no sistema?
- Encontre o boi com microchip 982000123456789.
