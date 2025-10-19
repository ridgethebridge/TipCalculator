module org.example.tip {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.tip to javafx.fxml;
    exports org.example.tip;
}