/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package todolist;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;

/**
 *
 * @author ISHFAA TAJ
 */
public class FXMLDocumentController implements Initializable {
    
    private Label label;
    @FXML
    private ListView<String> viewList;
    @FXML
    private TextField text;
    
    private ObservableList<String> value;
    
    private void handleButtonAction(ActionEvent event) {
        System.out.println("You clicked me!");
        label.setText("Hello World!");
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {
        value = FXCollections.observableArrayList();
        viewList.setItems(value);
        viewList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        viewList.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue)->{
            
            if(newValue != null)
            {
                text.setText(newValue);
            }
        }
        );
    }    

    @FXML
    private void addButton(ActionEvent event) 
    {
        String str = text.getText().trim();
        if(!str.isEmpty())
        {
            value.add(str);
            text.clear();
        } 
    }

    @FXML
    private void delButton(ActionEvent event) 
    {
        String selectedItem = viewList.getSelectionModel().getSelectedItem();
        if(selectedItem != null)
        {
            value.remove(selectedItem);
        }
    }

    @FXML
    private void editButton(ActionEvent event) 
    {
        int index = viewList.getSelectionModel().getSelectedIndex();
        String updatedValue = text.getText().trim();
        
        if(index>=0 && !updatedValue.isEmpty())
        {
            value.set(index, updatedValue);
            text.clear();
            viewList.getSelectionModel().clearSelection();
        }
    }
    
}
