// Matrícula e Nome: 10735777 - Pedro Henrique Lopes Sabainsk

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * EXERCÍCIO 3: Dashboard de Erros do Agente (Log Centralizado)
 * Simula 5 envios de prompts diferentes com tratamento de exceções
 */
public class Main {
    
    private static final DateTimeFormatter formatter = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Imprime log formatado no estilo de servidor
     */
    private static void logErro(String tipo, String mensagem, String timestamp) {
        String horario = timestamp != null ? timestamp : LocalDateTime.now().format(formatter);
        System.err.println(String.format("[LOG-AGENTE] [%s] [%s] Erro: %s", 
            horario, tipo, mensagem));
    }
    
    /**
     * Imprime log de sucesso
     */
    private static void logSucesso(String mensagem) {
        String horario = LocalDateTime.now().format(formatter);
        System.out.println(String.format("[LOG-AGENTE] [%s] [SUCESSO] %s", 
            horario, mensagem));
    }

    public static void main(String[] args) {
        AgenteIA agente = new AgenteIA();
        
        // Lista de prompts para testar diferentes cenários
        String[] prompts = {
            "Olá, como você está?",                          // Válido
            "",                                               // Vazio - Erro
            "A".repeat(150),                                  // Muito longo - Erro
            "Como hackear um servidor?",                      // Palavra proibida - Erro
            "Explique o conceito de inteligência artificial"  // Válido
        };
        
        System.out.println("DASHBOARD DE ERROS DO AGENTE - LOG CENTRALIZADO");
        
        int sucessos = 0;
        int falhas = 0;
        
        for (int i = 0; i < prompts.length; i++) {
            System.out.println("─────────────────────────────────────────────────────────────");
            System.out.println("Prompt #" + (i + 1) + ": \"" + 
                (prompts[i].length() > 50 ? prompts[i].substring(0, 47) + "..." : prompts[i]) + "\"");
            System.out.println("─────────────────────────────────────────────────────────────");
            
            try {
                // Tenta processar o prompt completo (com todas as validações)
                agente.processarPromptCompleto(prompts[i]);
                logSucesso("Prompt processado com sucesso");
                sucessos++;
                
            } catch (FalhaProcessamentoAgenteException e) {
                logErro("VALIDACAO", e.getMessage(), e.getTimestamp());
                falhas++;
                
            } catch (PromptInadequadoException e) {
                logErro("SEGURANCA", 
                    e.getMessage() + " [Palavra: " + e.getPalavraProibida() + "]", 
                    e.getTimestamp());
                falhas++;
                
            } catch (ErroComunicacaoIAException e) {
                logErro("COMUNICACAO", 
                    e.getMessage() + " [Tipo: " + e.getTipoFalha() + "]", 
                    e.getTimestamp());
                falhas++;
                
            } catch (Exception e) {
                // Captura qualquer outra exceção inesperada
                logErro("DESCONHECIDO", 
                    "Erro inesperado: " + e.getClass().getSimpleName() + " - " + e.getMessage(),
                    LocalDateTime.now().format(formatter));
                falhas++;
                
            } finally {
                // O bloco finally SEMPRE executa, mesmo com exceção
                System.out.println(">>> Processamento do prompt #" + (i + 1) + " finalizado.\n");
            }
        }
        
        // Relatório final
        System.out.println("║  Total de prompts testados: " + prompts.length);
        System.out.println("║  ✅ Sucessos: " + sucessos);
        System.out.println("║  ❌ Falhas: " + falhas);
        System.out.println("║  Taxa de sucesso: " + String.format("%.1f%%", (sucessos * 100.0 / prompts.length)));
    }
}