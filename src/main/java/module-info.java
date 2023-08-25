module me.v.mathproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens me.v.mathproject to javafx.fxml;
    exports me.v.mathproject;
}