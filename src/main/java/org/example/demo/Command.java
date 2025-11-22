package org.example.demo;

import java.util.Arrays;
public class Command {
    private final String name;
    private final String[] args;
    private final int id;

    public Command(int id, String name, String... args) {
        this.id = id;
        this.name = name;
        this.args = args != null ? Arrays.copyOf(args, args.length) : new String[]{};
    }

    public String get_name() {
        return name;
    }

    public String[] get_args() {
        return Arrays.copyOf(args, args.length);
    }

    public String getJoinedArgs() {
        return String.join(",", args);
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        for (String arg : args) {
            sb.append(" ").append(arg);
        }
        return sb.toString();
    }
}