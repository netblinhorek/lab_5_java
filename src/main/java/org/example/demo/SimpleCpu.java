package org.example.demo;

public class SimpleCpu implements ICpu{
    private int a,b,c,d;
    private int [] memory = new int [1024];
    private MyHandler myHandler;
    private ICpuRegisterDisplay cpuRegisterDisplay;

    public SimpleCpu(ICpuRegisterDisplay cpuRegisterDisplay) {
        this.myHandler = new MyHandler();
        this.cpuRegisterDisplay = cpuRegisterDisplay;
        reset();
    }

    @Override
    public void exec(Command c) {
        myHandler.processCommand(c, this);
    }


    @Override
    public void print_registers() {
    }

    @Override
    public int get_register_value(String register) {
        switch (register) {
            case "a": return a;
            case "b": return b;
            case "c": return c;
            case "d": return d;
            default: throw new IllegalArgumentException("Unknown register: " + register);
        }
    }

    @Override
    public void set_register(String register, int value) {
        switch (register) {
            case "a":
                a = value;
                break;
            case "b":
                b = value;
                break;
            case "c":
                c = value;
                break;
            case "d":
                d = value;
                break;
            default:
                throw new IllegalArgumentException("Unknown register: " + register);
        }
        if (cpuRegisterDisplay != null) {
            cpuRegisterDisplay.updateRegisters(a, b, c, d);
        }
    }

    @Override
    public int get_memory_value(int address) {
        if (address < 0 || address >= memory.length) {
            throw new IllegalArgumentException("Invalid memory address: " + address);
        }
        return memory[address];
    }

    @Override
    public void set_memory(int address, int value) {
        if (address < 0 || address >= memory.length) {
            throw new IllegalArgumentException("Invalid memory address: " + address);
        }
        memory[address] = value;
        if (cpuRegisterDisplay != null) {
            cpuRegisterDisplay.updateRegisters(a, b, c, d);
        }
    }

    @Override
    public void reset() {
        a = 0;
        b = 0;
        c = 0;
        d = 0;
        for (int i = 0; i < memory.length; i++) {
            memory[i] = 0;
        }
        if (cpuRegisterDisplay != null) {
            cpuRegisterDisplay.updateRegisters(a, b, c, d);
        }
    }
}
