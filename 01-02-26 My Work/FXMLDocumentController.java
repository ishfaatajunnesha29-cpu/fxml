/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mycalculator;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 *
 * @author ISHFAA TAJ
 */
public class FXMLDocumentController implements Initializable {
    
    private Label label;
    @FXML
    private TextField field;
    @FXML
    private Button ze;
    @FXML
    private Button three;
    @FXML
    private Button six;
    @FXML
    private Button nine;
    @FXML
    private Button add;
    @FXML
    private Button divide;
    @FXML
    private Button one;
    @FXML
    private Button four;
    @FXML
    private Button seven;
    @FXML
    private Button sub;
    @FXML
    private Button multiply;
    @FXML
    private Button two;
    @FXML
    private Button five;
    @FXML
    private Button eight;
    @FXML
    private Button equal;
    
    private double firstNum;
    private String operator;
    private boolean start;
    @FXML
    private Button pnt;
    @FXML
    private Button ac;
    
    private void handleButtonAction(ActionEvent event) {
        System.out.println("You clicked me!");
        label.setText("Hello World!");
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {
        firstNum = 0;
        operator= "";
        start = true;   
    }    

    @FXML
    private void screen(ActionEvent event)
    {
        firstNum = 0;
        operator= "";
        start = true;
        field.setText("");
    }

    @FXML
    private void zero(ActionEvent event) 
    {
        addNum(0);
    }

    @FXML
    private void third(ActionEvent event) 
    {
        addNum(3);
    }

    @FXML
    private void sixth(ActionEvent event) 
    {
        addNum(6);
    }

    @FXML
    private void nineth(ActionEvent event)
    {
        addNum(9);
    }

    @FXML
    private void addition(ActionEvent event) 
    {
        add("+");
    }

    @FXML
    private void division(ActionEvent event) 
    {
        add("/");
    }

    @FXML
    private void first(ActionEvent event) 
    {
        addNum(1);
    }

    @FXML
    private void fourth(ActionEvent event)
    {
        addNum(4);
    }

    @FXML
    private void seventh(ActionEvent event) 
    {
        addNum(7);
    }


    @FXML
    private void subtraction(ActionEvent event) 
    {
        add("-");
    }

    @FXML
    private void multiplication(ActionEvent event)
    {
        add("*");
    }

    @FXML
    private void second(ActionEvent event) 
    {
        addNum(2);
    }

    @FXML
    private void fifth(ActionEvent event) 
    {
        addNum(5);
    }

    @FXML
    private void eighth(ActionEvent event) 
    {
        addNum(8);
    }

    @FXML
    private void equalto(ActionEvent event) 
    {
         
        if(!field.getText().isEmpty())
        {
            if(!operator.isEmpty())
            { 
                calculate();
            }
        }

        operator ="";
        start = true;
    }

    private void addNum(int i) 
    {
        if(start)
        {
            if(operator.isEmpty())
            {
                field.setText("");
            }
            start = false;
        }
        field.appendText(String.valueOf(i));
    }

    private void add(String op) 
    {         
        if(!field.getText().isEmpty())
        {
            if(!operator.isEmpty())
            { 
                calculate();
                field.appendText(" "+op+" ");
            }
            else
            {
                firstNum = Double.parseDouble(field.getText());
                field.appendText(" "+op+" ");
            }
        }
        
        this.operator = op;
        start = true;
    }
    private void calculate()
    {
        String text = field.getText().trim();
        String find[] = text.split(" ");
        
        if(find.length==3)
        {
            double secondNum = Double.parseDouble(find[2]);
        
            if(operator.equals("+"))
            {
                firstNum = firstNum + secondNum;
            }
            else if (operator.equals("-"))
            {
                firstNum = firstNum - secondNum;
            }
            else if (operator.equals("*"))
            {
                firstNum = firstNum * secondNum;
            }
            else if(operator.equals("/"))
            {
                if(secondNum != 0)
                {
                    firstNum = firstNum / secondNum;
                }
                else
                {
                    field.setText("Cannot divide by zero...");
                    operator = "";
                    start = true;
                    return;
                }
            }

                if(firstNum == (long)firstNum)
                {
                    field.setText(String.format("%d", (long)firstNum));
                }
                else
                {
                    field.setText(String.valueOf(firstNum));
                }
        }
    }

    @FXML
    private void point(ActionEvent event) 
    {
        if(!field.getText().contains("."))
        {
            field.appendText(".");
        }
    }

    @FXML
    private void clear(ActionEvent event) 
    {
        firstNum = 0;
        operator = "";
        start = true;
        field.setText("");
    }
    
}
