package org.example.demo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;

public class MainFrameController implements ICpuRegisterDisplay, CommandActionsCallback {

    private SimpleCpu cpu;
    private Model model;
    private int currentCommandIndex = 0;
    private List<ValueRegController> instructionControllers = new ArrayList<>();
    private int nextCommandId = 0;
    private InstructionDAO_Hibernate instructionDAO;

    @FXML
    Label La;
    @FXML
    Label Lb;
    @FXML
    Label Lc;
    @FXML
    Label Ld;

    @FXML
    GridPane AllInstruction;

    @FXML
    TextField InstructionNameField;
    @FXML
    TextField Arg1Field;
    @FXML
    TextField Arg2Field;
    @FXML
    Button AddInstructionButton;
    @FXML
    Button ResetButton;
    @FXML
    Button ExecuteNextButton;

    @FXML
    private FrequencyOfInstructionsController frequencyOfInstructionsController;

    @FXML
    private MemoryStatusController memoryStatusController;

    @FXML
    void AddInstruction(){
        String instructionName = InstructionNameField.getText();
        String arg1 = Arg1Field.getText();
        String arg2 = Arg2Field.getText();

        String[] args;
        if (!arg1.isEmpty() && !arg2.isEmpty()) {
            args = new String[]{arg1, arg2};
        } else if (!arg1.isEmpty()) {
            args = new String[]{arg1};
        } else {
            args = new String[]{};
        }

        Command newCommand = new Command(instructionName, args);
        model.addInstruction(newCommand);
        instructionDAO.insertCommand(newCommand);

        if (newCommand.getId() != null && newCommand.getId() >= nextCommandId) {
            nextCommandId = newCommand.getId() + 1;
        }
        updateInstructionList();
        updateFrequencyDisplay();


        InstructionNameField.clear();
        Arg1Field.clear();
        Arg2Field.clear();
    }

    private void updateInstructionList() {
        AllInstruction.getChildren().clear();
        instructionControllers.clear();

        for (int i = 0; i < model.getProgram().size(); i++) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ValueReg.fxml"));
                Node instructionNode = fxmlLoader.load();
                ValueRegController valueRegController = fxmlLoader.getController();

                Command cmd = model.getProgram().get(i);

                instructionControllers.add(valueRegController);

                valueRegController.setCommandActionsCallback(this, i);
                valueRegController.setCommand(cmd);

                AllInstruction.addRow(i, instructionNode);


                if (i == currentCommandIndex) {
                    valueRegController.setHighlight(true);
                } else {
                    valueRegController.setHighlight(false);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    void ResetProgram() {
        model.getProgram().clear();
        instructionDAO.clearAllCommands();
        currentCommandIndex = 0;
        cpu.reset();
        updateInstructionList();
        updateFrequencyDisplay();
        updateRegistersDisplay(0, 0, 0, 0);
        memoryStatusController.updateMemoryDisplay();
    }

    @FXML
    void ExecuteNextInstruction() {
        if (currentCommandIndex < model.getProgram().size()) {
            try {
                Command commandToExecute = model.getProgram().get(currentCommandIndex);
                cpu.exec(commandToExecute);
                currentCommandIndex++;
                updateInstructionList();
                updateFrequencyDisplay();
                memoryStatusController.updateMemoryDisplay();
            } catch (Exception e) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Ошибка выполнения инструкции");
                alert.setHeaderText("Произошла ошибка при выполнении команды: " + model.getProgram().get(currentCommandIndex).get_name());
                alert.setContentText(e.getMessage());
                alert.showAndWait();
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Выполнение программы");
            alert.setHeaderText(null);
            alert.setContentText("Все команды выполнены!");
            alert.showAndWait();
        }
    }

    @FXML
    private void initialize() {
        instructionDAO = new InstructionDAO_Hibernate();
        model = new Model();

        List<Command> savedCommands = instructionDAO.getAllCommands();
        for (Command cmd : savedCommands) {
            model.getProgram().add(cmd);
            if (cmd.getId() >= nextCommandId) {
                nextCommandId = cmd.getId() + 1;
            }
        }

        cpu = new SimpleCpu(this);
        updateRegistersDisplay(0, 0, 0, 0);
        frequencyOfInstructionsController.setProgram(model.getProgram());
        frequencyOfInstructionsController.displayInstructionFrequencies(model.getProgram());
        memoryStatusController.setCpu(cpu);
        memoryStatusController.updateMemoryDisplay();
        updateInstructionList(); // Initial display of loaded commands
    }


    public void updateRegistersDisplay(int a, int b, int c, int d) {
        La.setText(String.valueOf(a));
        Lb.setText(String.valueOf(b));
        Lc.setText(String.valueOf(c));
        Ld.setText(String.valueOf(d));
    }

    @Override
    public void updateRegisters(int a, int b, int c, int d) {
        updateRegistersDisplay(a, b, c, d);
    }

    @Override
    public void onDeleteCommand(Command commandToDelete) {


        int indexToDelete = -1;
        for (int i = 0; i < model.getProgram().size(); i++) {
            if (model.getProgram().get(i).getId() == commandToDelete.getId()) {
                indexToDelete = i;
                break;
            }
        }

        if (indexToDelete != -1) {
            instructionDAO.deleteCommand(commandToDelete.getId());
            model.getProgram().remove(indexToDelete);

            if (currentCommandIndex > indexToDelete) {
                currentCommandIndex--;
            } else if (currentCommandIndex == indexToDelete && currentCommandIndex == model.getProgram().size()) {
                currentCommandIndex = Math.max(0, model.getProgram().size() - 1);
            }
            updateInstructionList();
            updateFrequencyDisplay();
        } else {
        }
    }

    private int findCommandIndexById(int commandId) {
        for (int i = 0; i < model.getProgram().size(); i++) {
            if (model.getProgram().get(i).getId() == commandId) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void onMoveUpCommand(Command commandToMove) {
        int index = findCommandIndexById(commandToMove.getId());

        if (index > 0 && index < model.getProgram().size()) {
            Collections.swap(model.getProgram().getCommands(), index, index - 1);
            Command cmd1 = model.getProgram().get(index);
            Command cmd2 = model.getProgram().get(index - 1);
            instructionDAO.updateCommand(cmd1);
            instructionDAO.updateCommand(cmd2);
            if (currentCommandIndex == index) {
                currentCommandIndex--;
            } else if (currentCommandIndex == index - 1) {
                currentCommandIndex++;
            }
            updateInstructionList();
            updateFrequencyDisplay();
        } else {
        }
    }

    @Override
    public void onMoveDownCommand(Command commandToMove) {
        int index = findCommandIndexById(commandToMove.getId());

        if (index < model.getProgram().size() - 1 && index >= 0) {
            Collections.swap(model.getProgram().getCommands(), index, index + 1);
            Command cmd1 = model.getProgram().get(index);
            Command cmd2 = model.getProgram().get(index + 1);
            instructionDAO.updateCommand(cmd1);
            instructionDAO.updateCommand(cmd2);
            if (currentCommandIndex == index) {
                currentCommandIndex++;
            } else if (currentCommandIndex == index + 1) {
                currentCommandIndex--;
            }
            updateInstructionList();
            updateFrequencyDisplay();
        } else {
        }
    }

    private void updateFrequencyDisplay() {
        if (frequencyOfInstructionsController != null) {
            frequencyOfInstructionsController.displayInstructionFrequencies(model.getProgram());
        }
    }
}
