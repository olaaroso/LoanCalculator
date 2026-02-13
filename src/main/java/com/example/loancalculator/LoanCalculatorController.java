package com.example.loancalculator;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LoanCalculatorController {

    @FXML
    private TextField tfAnnualInterestRate;
    @FXML
    private TextField tfNumberOfYears;
    @FXML
    private TextField tfLoanAmount;
    @FXML
    private TextField tfMonthlyPayment;
    @FXML
    private TextField tfTotalPayment;

    @FXML
    protected void computePayment() {
        try {
            // 1. Collects values from input fields
            double annualRate = Double.parseDouble(tfAnnualInterestRate.getText());
            int years = Integer.parseInt(tfNumberOfYears.getText());
            double loanAmount = Double.parseDouble(tfLoanAmount.getText());

            // 2. Calculates monthly interest rate
            double monthlyInterestRate = annualRate / 1200;

            // 3. Calculates monthly payment
            double monthlyPayment = loanAmount * monthlyInterestRate / (1 -
                    (1 / Math.pow(1 + monthlyInterestRate, years * 12)));

            // 4. Calculates total payment
            double totalPayment = monthlyPayment * years * 12;

            // 5. Displays results
            tfMonthlyPayment.setText(String.format("$%.2f", monthlyPayment));
            tfTotalPayment.setText(String.format("$%.2f", totalPayment));

        } catch (NumberFormatException e) {
            // Error handling
            tfMonthlyPayment.setText("Error");
            tfTotalPayment.setText("Error");
        }
    }
}