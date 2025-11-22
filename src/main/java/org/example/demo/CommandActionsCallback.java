package org.example.demo;

public interface CommandActionsCallback {
    void onDeleteCommand(Command command);
    void onMoveUpCommand(Command command);
    void onMoveDownCommand(Command command);
}
