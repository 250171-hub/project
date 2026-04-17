module org.example.lab12week_ {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.lab12week_ to javafx.fxml;
    exports org.example.lab12week_;
}