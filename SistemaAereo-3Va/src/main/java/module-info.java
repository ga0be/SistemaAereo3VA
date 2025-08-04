module com.example.sistemaaereo3va {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires com.almasb.fxgl.all;

    opens com.example.sistemaaereo3va to javafx.fxml;
    exports com.example.sistemaaereo3va;
    exports com.example.sistemaaereo3va.Exceptions;
    opens com.example.sistemaaereo3va.Exceptions to javafx.fxml;
    exports com.example.sistemaaereo3va.Interface;
    opens com.example.sistemaaereo3va.Interface to javafx.fxml;
    exports com.example.sistemaaereo3va.Dados;
    opens com.example.sistemaaereo3va.Dados to javafx.fxml;
    exports com.example.sistemaaereo3va.Negocio;
    opens com.example.sistemaaereo3va.Negocio to javafx.fxml;
    exports com.example.sistemaaereo3va.Negocio.ClassesBasicas;
    opens com.example.sistemaaereo3va.Negocio.ClassesBasicas to javafx.fxml;
    exports com.example.sistemaaereo3va.Controllers;
    opens com.example.sistemaaereo3va.Controllers to javafx.fxml;
}