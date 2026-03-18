package com.example.todolist.piechrtpractise;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static javafx.scene.control.ButtonType.CANCEL;
import static javafx.scene.control.ButtonType.OK;

public class MoneyManager extends Application {

    File transactionInfo = new File("transactionInfo");

    ObservableList<transaction> items = FXCollections.observableArrayList();

    HashMap<String, Float> tempHash = new HashMap<>();
    ObservableList<PieChart.Data> pieChartIncome = FXCollections.observableArrayList();
    ObservableList<PieChart.Data> pieChartExpanse = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) throws IOException {
        loadInfoFromFIleAboutTrans();
        GridPane grid = new GridPane();

        ListView<transaction> moneyListView = new ListView<>();
        moneyListView.setItems(items);

        Text text = new Text("Welcome in Money Manager!");
        Button btnAddIncome = new Button("Add income");
        btnAddIncome.setOnAction(e -> {
            Dialog<transaction> addIncome = new Dialog<>();
            VBox addIncomeNumber = new VBox(10);
            TextField userEnteringNumber = new TextField();
            userEnteringNumber.setPromptText("Your income");
            ChoiceBox<String> userCategoryChoice = new ChoiceBox<>();
            userCategoryChoice.setItems(FXCollections.observableArrayList(
                    "Work",
                    "Donate`s",
                    "social payment`s",
                    "Other`s"
            ));
            addIncomeNumber.getChildren().addAll(userEnteringNumber, userCategoryChoice);

            addIncome.getDialogPane().setContent(addIncomeNumber);
            addIncome.getDialogPane().getButtonTypes().addAll(ButtonType.OK, CANCEL);
            addIncome.setResultConverter(button -> {
                        if (button == OK) {
                            float AmountNum = Float.parseFloat(userEnteringNumber.getText());
                            transaction TransResult = new transaction();
                            TransResult.setAmount(AmountNum);
                            TransResult.setCategory(userCategoryChoice.getValue());
                            TransResult.setTYPE("INCOME");
                            items.add(TransResult);
                            saveTransactionInfoIntoFile();
                            updatePieCharts();
                            return TransResult;
                        };
                        return null;
                    }
            );
            addIncome.showAndWait();
        });

        Button btnAddExpanse = new Button("Add expanse");
        btnAddExpanse.setOnAction(e -> {
            Dialog<transaction> addExpanse = new Dialog<>();
            VBox addExpanseNumber = new VBox(10);
            TextField userEnteringNumber = new TextField();
            userEnteringNumber.setPromptText("Your Expanse amount");
            ChoiceBox<String> userCategoryChoice = new ChoiceBox<>();
            userCategoryChoice.setItems(FXCollections.observableArrayList(
                    "entertainment",
                    "Transport",
                    "Eat",
                    "Other"
            ));
            addExpanseNumber.getChildren().addAll(userEnteringNumber, userCategoryChoice);
            addExpanse.getDialogPane().setContent(addExpanseNumber);
            addExpanse.getDialogPane().getButtonTypes().addAll(ButtonType.OK, CANCEL);
            addExpanse.setResultConverter(button -> {
                        if (button == OK) {
                            float AmountNum = Float.parseFloat(userEnteringNumber.getText());
                            transaction TransResult = new transaction();
                            TransResult.setAmount(AmountNum);
                            TransResult.setCategory(userCategoryChoice.getValue());
                            TransResult.setTYPE("EXPANSE");
                            items.add(TransResult);
                            saveTransactionInfoIntoFile();
                            updatePieCharts();
                            return TransResult;
                        };
                        return null;
                    }
            );
            addExpanse.showAndWait();
        });


        //Expanse branch

        for (transaction t : items) {
            if (t.getTYPE().equals("EXPANSE")) {
                tempHash.merge(t.getCategory(), t.getAmount(), Float::sum);
            }
        }
        for (Map.Entry<String, Float> entry : tempHash.entrySet()){
            PieChart.Data tempData = new PieChart.Data(entry.getKey(), entry.getValue());
            pieChartExpanse.add(tempData);
        }

        //Income branch

        tempHash.clear();

        for (transaction t : items) {
            if (t.getTYPE().equals("INCOME")) {
                tempHash.merge(t.getCategory(), t.getAmount(), Float::sum);
            }
        }
        for (Map.Entry<String, Float> entry : tempHash.entrySet()){
            PieChart.Data tempData = new PieChart.Data(entry.getKey(), entry.getValue());
            pieChartIncome.add(tempData);
        }


        final PieChart IncomeChart = new PieChart(pieChartIncome);
        IncomeChart.setTitle("Income");
        final PieChart ExpanseChart = new PieChart(pieChartExpanse);
        ExpanseChart.setTitle("Expanse");

        grid.add(text,0, 0);
        grid.add(btnAddExpanse, 0,1);
        grid.add(btnAddIncome, 0, 2);
        grid.add(moneyListView, 1, 0);
        grid.add(IncomeChart, 2, 0);
        grid.add(ExpanseChart, 2, 1);

        Scene scene = new Scene(grid, 600, 600);
        stage.setTitle("MoneyManager");
        stage.setScene(scene);
        stage.show();
    }
    private void saveTransactionInfoIntoFile() {
        try {
            PrintWriter pw = new PrintWriter("transactionInfo");
            for (transaction t : items) {
                pw.println(t.getTYPE() + "|" + t.getAmount() + "|" + t.getCategory());
            }
            pw.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    private void loadInfoFromFIleAboutTrans() {
        if (!transactionInfo.exists()) return;

        try (Scanner scan = new Scanner(transactionInfo)) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length >= 3) {
                    transaction loadedTransaction = new transaction();
                    loadedTransaction.setTYPE(parts[0].trim());
                    float tempNum = Float.parseFloat(parts[1]);
                    loadedTransaction.setAmount(tempNum);
                    loadedTransaction.setCategory(parts[2].trim());
                    items.add(loadedTransaction);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File isn`t created now");
        }
    }
    public void updatePieCharts(){
        pieChartIncome.clear();
        pieChartExpanse.clear();
        //expanse
        tempHash.clear();
        for (transaction t : items) {
            if (t.getTYPE().equals("EXPANSE")) {
                tempHash.merge(t.getCategory(), t.getAmount(), Float::sum);
            }
        }
        for (Map.Entry<String, Float> entry : tempHash.entrySet()){
            PieChart.Data tempData = new PieChart.Data(entry.getKey(), entry.getValue());
            pieChartExpanse.add(tempData);
        }
        tempHash.clear();
        //income(
        for (transaction t : items) {
            if (t.getTYPE().equals("INCOME")) {
                tempHash.merge(t.getCategory(), t.getAmount(), Float::sum);
            }
        }
        for (Map.Entry<String, Float> entry : tempHash.entrySet()){
            PieChart.Data tempData = new PieChart.Data(entry.getKey(), entry.getValue());
            pieChartIncome.add(tempData);
        }
    }
}
