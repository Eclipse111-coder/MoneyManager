module com.example.todolist.moneymanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.todolist.moneymanager to javafx.fxml;
    exports com.example.todolist.moneymanager;
}