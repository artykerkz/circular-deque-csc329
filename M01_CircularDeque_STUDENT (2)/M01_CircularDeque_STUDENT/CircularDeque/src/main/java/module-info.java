module edu.farmingdale.gerstl.circulardeque {
    requires javafx.controls;
    requires javafx.fxml;
    requires io.github.classgraph;


    opens edu.farmingdale.gerstl.circulardeque to javafx.fxml;
    exports edu.farmingdale.gerstl.circulardeque;
}