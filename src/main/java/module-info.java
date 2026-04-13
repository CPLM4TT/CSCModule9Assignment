module org.example.module_9_assignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.module_9_assignment to javafx.fxml;
    exports org.example.module_9_assignment;
}