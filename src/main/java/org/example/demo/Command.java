package org.example.demo;

import jakarta.persistence.*;
import java.util.Arrays;

@Entity
@Table(name = "commands")
public class Command {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "args", length = 1000)
    private String argsString;
    
    @Transient
    private String[] args;

    // Конструктор без параметров (требуется для Hibernate)
    public Command() {
    }

    // Конструктор для создания новых объектов (ID будет сгенерирован автоматически)
    public Command(String name, String... args) {
        this.name = name;
        this.args = args != null ? Arrays.copyOf(args, args.length) : new String[]{};
        this.argsString = args != null && args.length > 0 ? String.join(",", args) : "";
    }

    // Конструктор с ID (для случаев, когда нужно указать ID вручную)
    public Command(Integer id, String name, String... args) {
        this.id = id;
        this.name = name;
        this.args = args != null ? Arrays.copyOf(args, args.length) : new String[]{};
        this.argsString = args != null && args.length > 0 ? String.join(",", args) : "";
    }

    @PostLoad
    private void loadArgs() {
        if (argsString != null && !argsString.isEmpty()) {
            this.args = argsString.split(",");
        } else {
            this.args = new String[]{};
        }
    }

    @PrePersist
    @PreUpdate
    private void saveArgs() {
        if (args != null && args.length > 0) {
            this.argsString = String.join(",", args);
        } else {
            this.argsString = "";
        }
    }

    public String get_name() {
        return name;
    }

    public void set_name(String name) {
        this.name = name;
    }

    public String[] get_args() {
        if (args == null && argsString != null) {
            loadArgs();
        }
        return args != null ? Arrays.copyOf(args, args.length) : new String[]{};
    }

    public void set_args(String[] args) {
        this.args = args != null ? Arrays.copyOf(args, args.length) : new String[]{};
        saveArgs();
    }

    public String getJoinedArgs() {
        if (args != null && args.length > 0) {
            return String.join(",", args);
        }
        return argsString != null ? argsString : "";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getArgsString() {
        return argsString;
    }

    public void setArgsString(String argsString) {
        this.argsString = argsString;
        loadArgs();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        String[] currentArgs = get_args();
        for (String arg : currentArgs) {
            sb.append(" ").append(arg);
        }
        return sb.toString();
    }
}