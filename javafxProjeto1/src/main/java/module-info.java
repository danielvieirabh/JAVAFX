module com.danzin.novo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.danzin.novo to javafx.fxml;
    exports com.danzin.novo;
    exports com.danzin.novo.util;
    opens com.danzin.novo.util to javafx.fxml;
}