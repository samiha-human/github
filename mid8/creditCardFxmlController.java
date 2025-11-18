package com.example.mid8;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class creditCardFxmlController
{
    @javafx.fxml.FXML
    private TextField cardNoTextField;
    @javafx.fxml.FXML
    private Label filtergatewayNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> cardTypeCB;
    @javafx.fxml.FXML
    private ComboBox<String> gatewayNameCB;
    @javafx.fxml.FXML
    private TextField HolderNameTextField;
    @javafx.fxml.FXML
    private TextField creditLimitTextField;
    @javafx.fxml.FXML
    private Label FilterCardNoTextField;
    @javafx.fxml.FXML
    private TableColumn<CreditCard,String >   gatewayNameTC;
    @javafx.fxml.FXML
    private TableView<CreditCard> tableView;
    @javafx.fxml.FXML
    private TableColumn<CreditCard, Integer > creditLimitTC;
    @javafx.fxml.FXML
    private TextField filterCardNoTextField;
    @javafx.fxml.FXML
    private TableColumn<CreditCard,String > HolderNameTC;
    @javafx.fxml.FXML
    private TableColumn<CreditCard, String > cardNoTC;
    @javafx.fxml.FXML
    private ComboBox<String> filtergatewayNameCB;
    @javafx.fxml.FXML
    private DatePicker dateofexpiryDatepicker;

    @javafx.fxml.FXML
    public void initialize() {
        gatewayNameCB.getItems().addAll("Visa", "MasterCard");
        cardTypeCB.getItems().addAll("silver", "gold", "platinum", "titanium");
        filtergatewayNameCB.getItems().addAll("Visa","MasterCard") ;

        cardNoTC.setCellValueFactory(new PropertyValueFactory<>("cardNo"));
        HolderNameTC.setCellValueFactory(new PropertyValueFactory<>("holderName") ) ;
        gatewayNameTC .setCellValueFactory(new PropertyValueFactory<>("gatewayName") );
        creditLimitTC .setCellValueFactory(new PropertyValueFactory<>("creditLimit") );

    }
    ArrayList<CreditCard> cardList = new ArrayList<>();

    @javafx.fxml.FXML
    public void searchLoadTableOnAction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void ValidateAddNewCardToArrayListOnAction(ActionEvent actionEvent) {
        CreditCard card = new CreditCard(
                cardNoTextField.getText(),
                HolderNameTextField.getText(),
                dateofexpiryDatepicker.getValue() ,
                gatewayNameCB.getValue() ,
                Integer.parseInt(creditLimitTextField.getText()) ,
                cardTypeCB.getValue()

        );
        int size = cardNoTextField.getText().length();
        if (size == 16){
            if ((gatewayNameCB.equals("Visa") && cardNoTextField.getText().charAt(0) == '4') ||
            (gatewayNameCB.equals("MasterCard") && cardNoTextField. getText(). charAt(0) == '5')){
                cardList.add(card);
            }
        }
    }
}