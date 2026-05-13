// Custom Exception untuk agen yang mati
public class DeadAgentException extends Exception {
    public DeadAgentException(String message) {
        super(message);
    }
}