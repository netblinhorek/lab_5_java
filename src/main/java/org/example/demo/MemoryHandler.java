package org.example.demo;

public class MemoryHandler implements Handler {
    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handle(Command command, ICpu cpu) {
        String[] operands = command.get_args();
        String operation = command.get_name();

        boolean handled = false;

        switch (operation) {
            case "init":
                System.out.println("MemoryHandler: init command received.");
                System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    System.out.println("Operand 0: " + operands[0]);
                    System.out.println("Operand 1: " + operands[1]);
                    cpu.set_memory(Integer.parseInt(operands[0]), Integer.parseInt(operands[1]));
                } else {
                    throw new IllegalArgumentException("Init command requires two operands.");
                }
                handled = true;
                break;
            case "ld":
                System.out.println("MemoryHandler: ld command received.");
                System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    System.out.println("Operand 0: " + operands[0]);
                    System.out.println("Operand 1: " + operands[1]);
                    cpu.set_register(operands[0], cpu.get_memory_value(Integer.parseInt(operands[1])));
                } else {
                    throw new IllegalArgumentException("ld command requires two operands.");
                }
                handled = true;
                break;
            case "st":
                System.out.println("MemoryHandler: st command received.");
                System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    System.out.println("Operand 0: " + operands[0]);
                    System.out.println("Operand 1: " + operands[1]);
                    cpu.set_memory(Integer.parseInt(operands[1]), cpu.get_register_value(operands[0]));
                } else {
                    throw new IllegalArgumentException("st command requires two operands.");
                }
                handled = true;
                break;
            case "mv":
                System.out.println("MemoryHandler: mv command received.");
                System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    System.out.println("Operand 0: " + operands[0]);
                    System.out.println("Operand 1: " + operands[1]);
                    cpu.set_register(operands[0], cpu.get_register_value(operands[1]));
                } else {
                    throw new IllegalArgumentException("mv command requires two operands.");
                }
                handled = true;
                break;
            default:
                if (nextHandler != null) {
                    nextHandler.handle(command, cpu);
                } else {
                    throw new IllegalArgumentException("Unknown command: " + operation);
                }
        }

        if (handled) {
            System.out.println("Handling memory command: " + operation);
        }
    }
}
