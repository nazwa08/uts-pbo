// Custom Exception untuk menangani agen yang tewas
public class DeadAgentException extends Exception {
    public DeadAgentException(String pesan) {
        super(pesan);
    }
}