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
        String operation = command.get_name().toLowerCase();

        boolean handled = false;

        switch (operation) {
            case "init":
                // System.out.println("MemoryHandler: init command received.");
                // System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    // System.out.println("Operand 0: " + operands[0]);
                    // System.out.println("Operand 1: " + operands[1]);
                    cpu.set_memory(Integer.parseInt(operands[0]), Integer.parseInt(operands[1]));
                } else {
                    throw new IllegalArgumentException("Init command requires two operands.");
                }
                handled = true;
                break;
            case "ld":
                // System.out.println("MemoryHandler: ld command received.");
                // System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    // System.out.println("Operand 0: " + operands[0]);
                    // System.out.println("Operand 1: " + operands[1]);
                    cpu.set_register(operands[0], cpu.get_memory_value(Integer.parseInt(operands[1])));
                } else {
                    throw new IllegalArgumentException("ld command requires two operands.");
                }
                handled = true;
                break;
            case "st":
                // System.out.println("MemoryHandler: st command received.");
                // System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    // System.out.println("Operand 0: " + operands[0]);
                    // System.out.println("Operand 1: " + operands[1]);
                    cpu.set_memory(Integer.parseInt(operands[1]), cpu.get_register_value(operands[0]));
                } else {
                    throw new IllegalArgumentException("st command requires two operands.");
                }
                handled = true;
                break;
            case "mv":
            case "mov":
                // System.out.println("MemoryHandler: " + operation + " command received.");
                // System.out.println("Operands length: " + operands.length);
                if (operands.length >= 2) {
                    // System.out.println("Operand 0: " + operands[0]);
                    // System.out.println("Operand 1: " + operands[1]);
                    String destReg = normalizeRegister(operands[0]);
                    String srcValue = operands[1];
                    
                    // Если второй аргумент - регистр (R1, R2, etc), получаем его значение
                    int value;
                    if (srcValue.toLowerCase().startsWith("r")) {
                        String reg = srcValue.toLowerCase().replace("r", "");
                        value = getRegisterValue(reg, cpu);
                    } else {
                        // Иначе пытаемся распарсить как число
                        try {
                            value = Integer.parseInt(srcValue);
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Invalid operand: " + srcValue);
                        }
                    }
                    
                    cpu.set_register(destReg, value);
                } else {
                    throw new IllegalArgumentException(operation + " command requires two operands.");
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

        // if (handled) {
        //     System.out.println("Handling memory command: " + operation);
        // }
    }

    private String normalizeRegister(String reg) {
        // Преобразуем R1, R2, R3, R4 в a, b, c, d
        String regLower = reg.toLowerCase();
        if (regLower.startsWith("r")) {
            String num = regLower.substring(1);
            switch (num) {
                case "1": return "a";
                case "2": return "b";
                case "3": return "c";
                case "4": return "d";
                default: return regLower;
            }
        }
        return regLower;
    }

    private int getRegisterValue(String reg, ICpu cpu) {
        // Преобразуем R1, R2, R3, R4 в a, b, c, d
        switch (reg) {
            case "1": return cpu.get_register_value("a");
            case "2": return cpu.get_register_value("b");
            case "3": return cpu.get_register_value("c");
            case "4": return cpu.get_register_value("d");
            default:
                // Если это уже a, b, c, d
                if (reg.equals("a") || reg.equals("b") || reg.equals("c") || reg.equals("d")) {
                    return cpu.get_register_value(reg);
                }
                // Пытаемся распарсить как число
                try {
                    return Integer.parseInt(reg);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Unknown register: " + reg);
                }
        }
    }
}
