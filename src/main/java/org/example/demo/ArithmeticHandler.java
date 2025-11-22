package org.example.demo;

public class ArithmeticHandler implements Handler {
    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handle(Command command, ICpu cpu) {
        String operation = command.get_name();

        boolean handled = false;

        int valA = cpu.get_register_value("a");
        int valB = cpu.get_register_value("b");

        switch (operation) {
            case "add":
                cpu.set_register("d", valA + valB);
                handled = true;
                break;
            case "div":
                if (valB == 0) {
                    throw new IllegalArgumentException("Нклья делить на ноль b = 0");
                }
                cpu.set_register("d", valA / valB);
                handled = true;
                break;
            case "sub":
                cpu.set_register("d", valA - valB);
                handled = true;
                break;
            case "mult":
                cpu.set_register("d", valA * valB);
                handled = true;
                break;
            default:
                if (nextHandler != null) {
                    nextHandler.handle(command, cpu);
                } else {
                    System.out.println("Unknown command handled by ArithmeticHandler: " + operation);
                    throw new IllegalArgumentException("Unknown command: " + operation);
                }
        }

        if (handled) {
            System.out.println("Handling arithmetic command: " + operation);
        }
    }
}
