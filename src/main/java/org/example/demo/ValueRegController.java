package org.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ValueRegController {

    private CommandActionsCallback commandActionsCallback;
    private Command command; // Теперь хранит весь объект Command

    @FXML
    void LDelete(){
        if (commandActionsCallback != null && command != null) {
            commandActionsCallback.onDeleteCommand(command);
        }
        Lname.setText("");
        Larg1.setText("");
        Larg2.setText("");
    }

    @FXML
    void MoveUp(){
        if (commandActionsCallback != null && command != null) {
            commandActionsCallback.onMoveUpCommand(command);
        }
    }
    @FXML
    void MoveDown(){
        if (commandActionsCallback != null && command != null) {
            commandActionsCallback.onMoveDownCommand(command);
        }
    }
    @FXML
    public Label Lname;

    @FXML
    public Label Larg1;

    @FXML
    public Label Larg2;


    public void setCommand(Command command) {
        this.command = command;
        setValueReg(command.get_name(),
                command.get_args().length > 0 ? command.get_args()[0] : "",
                command.get_args().length > 1 ? command.get_args()[1] : "");
    }

    // Этот метод теперь вызывается из setCommand
    private void setValueReg(String name, String arg1, String arg2){
        Lname.setText(name);
        Larg1.setText(arg1);
        Larg2.setText(arg2);
    }

    public void setCommandActionsCallback(CommandActionsCallback commandActionsCallback, int index) {
        this.commandActionsCallback = commandActionsCallback;
        // index больше не хранится, так как действия используют Command ID
    }

    public void setHighlight(boolean highlight) {

        String style = highlight ? "-fx-text-fill: red;" : "-fx-text-fill: black;";
        Lname.setStyle(style);
        Larg1.setStyle(style);
        Larg2.setStyle(style);
    }
}

