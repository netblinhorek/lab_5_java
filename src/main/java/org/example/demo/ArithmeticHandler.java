package org.example.demo;

public class ArithmeticHandler implements Handler {
    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handle(Command command, ICpu cpu) {
        String operation = command.get_name().toLowerCase();
        String[] args = command.get_args();

        boolean handled = false;

        switch (operation) {
            case "add":
                if (args != null && args.length >= 2) {
                    // ADD R1 R2 - складываем значения регистров R1 и R2, результат в R1
                    String reg1 = normalizeRegister(args[0]);
                    String reg2 = normalizeRegister(args[1]);
                    int val1 = getRegisterValue(reg1, cpu);
                    int val2 = getRegisterValue(reg2, cpu);
                    cpu.set_register(reg1, val1 + val2);
                } else {
                    // ADD без аргументов - складываем a и b, результат в d
                    int valA = cpu.get_register_value("a");
                    int valB = cpu.get_register_value("b");
                    cpu.set_register("d", valA + valB);
                }
                handled = true;
                break;
            case "div":
                int valA_div = cpu.get_register_value("a");
                int valB_div = cpu.get_register_value("b");
                if (valB_div == 0) {
                    throw new IllegalArgumentException("Нельзя делить на ноль b = 0");
                }
                cpu.set_register("d", valA_div / valB_div);
                handled = true;
                break;
            case "sub":
                int valA_sub = cpu.get_register_value("a");
                int valB_sub = cpu.get_register_value("b");
                cpu.set_register("d", valA_sub - valB_sub);
                handled = true;
                break;
            case "mult":
                int valA_mult = cpu.get_register_value("a");
                int valB_mult = cpu.get_register_value("b");
                cpu.set_register("d", valA_mult * valB_mult);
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

        // if (handled) {
        //     System.out.println("Handling arithmetic command: " + operation);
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
        // reg уже нормализован (a, b, c, d) или это число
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
