package org.example.demo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.control.ScrollPane;

import java.util.Map;

public class MemoryStatusController {
    @FXML
    private GridPane memoryGrid;
    @FXML
    private ScrollPane MemoryStatus;

    private SimpleCpu cpu;

    public void setCpu(SimpleCpu cpu) {
        this.cpu = cpu;
    }

    public void initialize() {

    }

    public void updateMemoryDisplay() {
        if (cpu == null) {
            return;
        }
        memoryGrid.getChildren().clear();

        int col = 0;
        int row = 0;
        for (int i = 1; i < 1024; i++) {
            int value = cpu.get_memory_value(i);
            Label memoryLabel = new Label(i + ":" + value);

            if (value != 0) {
                memoryLabel.setStyle("-fx-text-fill: red;");
            }

            memoryGrid.add(memoryLabel, col, row);
            col++;
            if (col == 5) {
                col = 0;
                row++;
            }
        }
    }
}
