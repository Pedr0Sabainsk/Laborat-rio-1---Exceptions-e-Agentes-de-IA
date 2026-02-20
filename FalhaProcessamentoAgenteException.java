// Matrícula e Nome: 10735777 - Pedro Henrique Lopes Sabainsk

public class FalhaProcessamentoAgenteException extends Exception {
    private String timestamp;

    public FalhaProcessamentoAgenteException(String mensagem) {
        super(mensagem);
        this.timestamp = java.time.LocalDateTime.now().toString();
    }

    public String getTimestamp() { 
        return timestamp; 
    }
}