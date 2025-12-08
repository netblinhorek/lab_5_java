package org.example.demo;

public class OtherHandler implements Handler {
    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handle(Command command, ICpu cpu) {
        String operation = command.get_name();

        boolean handled = false;

        switch (operation) {
            case "print":
                cpu.print_registers();
                handled = true;
                break;
            default:
                if (nextHandler != null) {
                    nextHandler.handle(command, cpu);
                } else {
                    System.out.println("Unknown command handled by OtherHandler: " + operation);
                    throw new IllegalArgumentException("Unknown command: " + operation);
                }
        }

        // if (handled) {
        //     System.out.println("Handling other command: " + operation);
        // }
    }
}
