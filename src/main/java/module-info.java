module org.vosk.subsync {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires vosk;
    requires com.google.gson;
    requires java.net.http;

    opens org.fanbo.subsync to javafx.fxml;
    exports org.fanbo.subsync;
}