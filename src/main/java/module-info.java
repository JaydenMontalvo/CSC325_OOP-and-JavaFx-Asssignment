module com.farmingdale.csc325_javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.farmingdale.csc325_javafx to javafx.fxml;
    exports com.farmingdale.csc325_javafx;
}