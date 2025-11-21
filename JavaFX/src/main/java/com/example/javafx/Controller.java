package com.example.javafx;

import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.RadioButton;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable{

    @FXML // Drink Options list
    private ChoiceBox <String> SoftDrink;
    private String[] Drink = {"None", "Coca-Cola", "Pepsi", "Dr. Pepper", "Sprite", "Sweet Tea", "Unsweetened Tea"};

    @FXML
    private ChoiceBox<String> MilkShakeChoice;
    private final String [] Milkshakes = {"None", "Vanilla", "Chocolate", "Strawberry", "Oreo"};

    @FXML
    private RadioButton RegSizeMlkShake, LrgSizeMlkShake;

    private static final double MILKSHAKE_SMALL = 4.00;
    private static final double MILKSHAKE_LARGE = 6.00;


    @FXML // Attributes for sizes
    private RadioButton RegularSizeButton, LiterSizeButton;

    @FXML //Total Price
    private Label TotalLabel;

    // Prices for both size drinks
    private static final double REG_PRICE = 2.00;
    private static final double LIT_PRICE = 5.00;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        SoftDrink.getItems().addAll(Drink);
        SoftDrink.setValue("None");       // sets it to the default drink "None"

        ToggleGroup sizeGroup = new ToggleGroup();
        RegularSizeButton.setToggleGroup(sizeGroup);
        LiterSizeButton.setToggleGroup(sizeGroup);

        //Milkshakes
        MilkShakeChoice.getItems().addAll(Milkshakes);
        MilkShakeChoice.setValue("None");

        ToggleGroup MilkshakeGroup = new ToggleGroup();
        RegSizeMlkShake.setToggleGroup(MilkshakeGroup);
        LrgSizeMlkShake.setToggleGroup(MilkshakeGroup);

        TotalLabel.setText("Total: $0.00"); // Usual / regular total is 0.00

    }

    @FXML
    public void updateTotal(ActionEvent event) {
        double total = 0.0;
        String drink = SoftDrink.getValue();
        if (drink != null && !drink.equals("None")) {// checks for the drink and it also verifies its value

            double drinkPrice = 0.0;
            String drinkKey = null;

            if (RegularSizeButton.isSelected()){
                drinkPrice = REG_PRICE;
                drinkKey = "Regular " + drink;
            } else if (LiterSizeButton.isSelected()) {
                drinkPrice += LIT_PRICE;
                drinkKey = "Liter " + drink;
            }
            if (drinkKey != null) {
                total += drinkPrice;
                BeverageMenu.Order.put(drinkKey, drinkPrice);
            }

        }
        String shake = MilkShakeChoice.getValue();
        if (shake != null && !shake.equals("None")){

            double shakePriceValue = 0;
            String shakePriceKey = null;

            if (RegSizeMlkShake.isSelected()) {
                shakePriceValue = MILKSHAKE_SMALL;
                shakePriceKey = "Small " + shake + " Milkshake";
                total += MILKSHAKE_SMALL;

            } else if (LrgSizeMlkShake.isSelected()) {
                shakePriceValue = MILKSHAKE_LARGE;
                shakePriceKey = "Large " + shake + " Milkshake";
                total += MILKSHAKE_LARGE;
            }

            if (shakePriceKey != null) {
                BeverageMenu.Order.put(shakePriceKey, shakePriceValue);
            }
        }

        TotalLabel.setText(String.format("Total: $ %.2f", total));
    }
}

