package com.example.todolist.moneymanager;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MoneyManager extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Money Manager");
        GridPane grid = new GridPane();



        Scene scene = new Scene(grid, 600, 900);
        primaryStage.setScene(scene);
        primaryStage.show();



    }

}
