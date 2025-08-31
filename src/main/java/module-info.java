module videos.demo1{
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    opens videos.demo1 to javafx.fxml;
    exports videos.demo1;
}
