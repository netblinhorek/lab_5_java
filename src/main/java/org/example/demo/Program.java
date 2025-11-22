package org.example.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Map;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.Arrays;

public class Program implements Iterable<Command> {
    private List<Command> commands;

    public Program() {
        this.commands = new ArrayList<>();
    }

    public void add(Command command) {
        if (this.commands == null) {
            throw new IllegalStateException("Commands list is null in Program.add().");
        }
        this.commands.add(command);
    }

    public int size() {
        return commands.size();
    }

    public Command get(int index) {
        Command cmd = commands.get(index);
        return cmd;
    }

    public void clear() {
        this.commands.clear();
    }

    public void remove(int index) {
        this.commands.remove(index);
    }

    public List<Command> getCommands() {
        return this.commands;
    }

    @Override
    public Iterator<Command> iterator() {
        return this.commands.iterator();
    }

    public String mostPopularInstruction() {
        return this.commands.stream()
                .collect(Collectors.groupingBy(Command::get_name, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public String getMemoryAddressRange() {
        List<Integer> addresses = this.commands.stream()
                .filter(command -> command.get_name().equals("init") || command.get_name().equals("ld"))
                .flatMap(command -> Arrays.stream(command.get_args()))
                .map(arg -> {
                    try {
                        return Integer.parseInt(arg);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(java.util.Objects::nonNull)
                .collect(Collectors.toList());

        if (addresses.isEmpty()) {
            return "No memory addresses found.";
        }

        int minAddress = Collections.min(addresses);
        int maxAddress = Collections.max(addresses);

        return minAddress + "-" + maxAddress;
    }

    public List<String> getInstructionsByFrequency() {
        return this.commands.stream()
                .collect(Collectors.groupingBy(Command::get_name, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public Map<String, Long> getInstructionFrequencies() {
        return this.commands.stream()
                .collect(Collectors.groupingBy(Command::get_name, Collectors.counting()));
    }
}
