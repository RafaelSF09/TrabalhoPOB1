module com.example.trabalhopo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.trabalhopo to javafx.fxml;
    exports com.example.trabalhopo;
}