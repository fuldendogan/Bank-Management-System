package bank;

public class ConsoleOperationLogger implements OperationLogger {
    @Override
    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}
