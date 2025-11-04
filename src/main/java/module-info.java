module org.example.groupchat {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.groupchat.controller to javafx.fxml;
    exports org.example.groupchat;
}