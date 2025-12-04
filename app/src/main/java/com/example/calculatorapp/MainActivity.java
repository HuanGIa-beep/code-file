package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText edtDisplay;
    String currentInput = "";
    double firstNumber = 0;
    String operator = "";
    boolean isOperatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtDisplay = findViewById(R.id.edtDisplay);

        // Gán sự kiện cho tất cả các nút số
        int[] numberIDs = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9};

        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                currentInput += b.getText().toString();
                edtDisplay.setText(currentInput);
            }
        };

        for (int id : numberIDs) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // Gán sự kiện cho các phép toán
        findViewById(R.id.btnPlus).setOnClickListener(operatorListener);
        findViewById(R.id.btnMinus).setOnClickListener(operatorListener);
        findViewById(R.id.btnMul).setOnClickListener(operatorListener);
        findViewById(R.id.btnDiv).setOnClickListener(operatorListener);

        // Nút "="
        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            if (!currentInput.isEmpty() && !operator.isEmpty()) {
                double secondNumber = Double.parseDouble(currentInput);
                double result = 0;

                switch (operator) {
                    case "+": result = firstNumber + secondNumber; break;
                    case "-": result = firstNumber - secondNumber; break;
                    case "*": result = firstNumber * secondNumber; break;
                    case "/":
                        if (secondNumber == 0) {
                            edtDisplay.setText("Error");
                            return;
                        }
                        result = firstNumber / secondNumber;
                        break;
                }

                edtDisplay.setText(String.valueOf(result));
                currentInput = "";
                operator = "";
            }
        });

        // Nút C
        findViewById(R.id.btnC).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            edtDisplay.setText("");
        });
    }

    // Lắng nghe phép toán
    View.OnClickListener operatorListener = v -> {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            Button b = (Button) v;
            operator = b.getText().toString();
            currentInput = "";
            edtDisplay.setText(firstNumber + " " + operator);
        }
    };
}
