module org.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;
    requires org.hibernate.orm.core;
    requires java.naming;
    opens org.example.demo to javafx.fxml, org.hibernate.orm.core;
    exports org.example.demo;

    requires org.slf4j;
    requires jakarta.persistence;


    opens org.example.test_db to org.hibernate.orm.core;

    exports org.example.test_db;
}