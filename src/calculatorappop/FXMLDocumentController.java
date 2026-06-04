/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package calculatorappop;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
public class FXMLDocumentController implements Initializable {

    @FXML
    private TextField tfDisplay;

    private double num1, num2, result;
    private String operator;
    private boolean isOperatorClicked = false;

    @FXML
    private void handleNumber(ActionEvent event) {
        String value = ((Button) event.getSource()).getText();

        if (isOperatorClicked) {
            tfDisplay.setText(value);
            isOperatorClicked = false;
        } else {
            if (tfDisplay.getText().equals("0")) {
                tfDisplay.setText(value);
            } else {
                tfDisplay.setText(tfDisplay.getText() + value);
            }
        }
    }

    @FXML
    private void handleDecimal(ActionEvent event) {
        if (isOperatorClicked) {
            tfDisplay.setText("0.");
            isOperatorClicked = false;
        } else {
            if (!tfDisplay.getText().contains(".")) {
                tfDisplay.setText(tfDisplay.getText() + ".");
            }
        }
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        operator = ((Button) event.getSource()).getText();
        num1 = Double.parseDouble(tfDisplay.getText());
        isOperatorClicked = true;
    }

    @FXML
    private void handleEquals(ActionEvent event) {
        num2 = Double.parseDouble(tfDisplay.getText());

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    tfDisplay.setText("Error");
                    return;
                }
                break;
        }

        // Display without decimal if result is a whole number
        if (result == (long) result) {
            tfDisplay.setText(String.valueOf((long) result));
        } else {
            tfDisplay.setText(String.valueOf(result));
        }

        isOperatorClicked = true;
    }

    @FXML
    private void handleClear(ActionEvent event) {
        tfDisplay.setText("0");
        num1 = 0;
        num2 = 0;
        result = 0;
        operator = "";
        isOperatorClicked = false;
    }

    @FXML
    private void handleNegate(ActionEvent event) {
        double val = Double.parseDouble(tfDisplay.getText());
        val = val * -1;
        if (val == (long) val) {
            tfDisplay.setText(String.valueOf((long) val));
        } else {
            tfDisplay.setText(String.valueOf(val));
        }
    }

    @FXML
    private void handlePercent(ActionEvent event) {
        double val = Double.parseDouble(tfDisplay.getText());
        val = val / 100;
        tfDisplay.setText(String.valueOf(val));
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tfDisplay.setText("0");
    }
}