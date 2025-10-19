package com.example.assingment1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button bt0, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9;
    Button btadd, btminus, btmul, btdiv, btequal, btclear;
    Button btsin, btcos, bttan, btlog, btln, btsqrt, btpow, btfact;

    float num1 = 0, num2 = 0;
    boolean add = false, sub = false, mul = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components with correct IDs
        editText = findViewById(R.id.editText);
        bt0 = findViewById(R.id.bt0);
        bt1 = findViewById(R.id.bt1);
        bt2 = findViewById(R.id.bt2);
        bt3 = findViewById(R.id.bt3);
        bt4 = findViewById(R.id.bt4);
        bt5 = findViewById(R.id.bt5);
        bt6 = findViewById(R.id.bt6);
        bt7 = findViewById(R.id.bt7);
        bt8 = findViewById(R.id.bt8);
        bt9 = findViewById(R.id.bt9);
        btadd = findViewById(R.id.btadd);
        btminus = findViewById(R.id.btminus);
        btmul = findViewById(R.id.btmul);
        btdiv = findViewById(R.id.btdiv);
        btequal = findViewById(R.id.btequal);
        btclear = findViewById(R.id.btclear);
        btsin = findViewById(R.id.btsin);
        btcos = findViewById(R.id.btcos);
        bttan = findViewById(R.id.bttan);
        btlog = findViewById(R.id.btlog);
        btln = findViewById(R.id.btln);
        btsqrt = findViewById(R.id.btsqrt);
        btpow = findViewById(R.id.btpow);
        btfact = findViewById(R.id.btfact);

        // Number buttons listener
        View.OnClickListener numberClick = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                editText.append(b.getText());
            }
        };

        // Attach number buttons to listener
        bt0.setOnClickListener(numberClick);
        bt1.setOnClickListener(numberClick);
        bt2.setOnClickListener(numberClick);
        bt3.setOnClickListener(numberClick);
        bt4.setOnClickListener(numberClick);
        bt5.setOnClickListener(numberClick);
        bt6.setOnClickListener(numberClick);
        bt7.setOnClickListener(numberClick);
        bt8.setOnClickListener(numberClick);
        bt9.setOnClickListener(numberClick);

        // Operations listeners
        btadd.setOnClickListener(v -> {
            num1 = getValue();
            add = true;
            clearFlagsExcept("add");
            editText.setText("");
        });

        btminus.setOnClickListener(v -> {
            num1 = getValue();
            sub = true;
            clearFlagsExcept("sub");
            editText.setText("");
        });

        btmul.setOnClickListener(v -> {
            num1 = getValue();
            mul = true;
            clearFlagsExcept("mul");
            editText.setText("");
        });

        btdiv.setOnClickListener(v -> {
            num1 = getValue();
            div = true;
            clearFlagsExcept("div");
            editText.setText("");
        });

        btequal.setOnClickListener(v -> {
            num2 = getValue();
            float result = 0;

            if (add) result = num1 + num2;
            else if (sub) result = num1 - num2;
            else if (mul) result = num1 * num2;
            else if (div) {
                if (num2 == 0) {
                    Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    editText.setText("");
                    return;
                } else result = num1 / num2;
            } else {
                Toast.makeText(MainActivity.this, "Select operation first", Toast.LENGTH_SHORT).show();
                return;
            }

            editText.setText(String.valueOf(result));
            clearAllFlags();
        });

        btclear.setOnClickListener(v -> editText.setText(""));

        // Scientific buttons
        btsin.setOnClickListener(v -> calculateScientific("sin"));
        btcos.setOnClickListener(v -> calculateScientific("cos"));
        bttan.setOnClickListener(v -> calculateScientific("tan"));
        btlog.setOnClickListener(v -> calculateScientific("log"));
        btln.setOnClickListener(v -> calculateScientific("ln"));
        btsqrt.setOnClickListener(v -> calculateScientific("sqrt"));
        btpow.setOnClickListener(v -> calculateScientific("pow"));
        btfact.setOnClickListener(v -> calculateScientific("fact"));
    }

    private void clearFlagsExcept(String operation) {
        add = sub = mul = div = false;
        switch (operation) {
            case "add": add = true; break;
            case "sub": sub = true; break;
            case "mul": mul = true; break;
            case "div": div = true; break;
        }
    }

    private void clearAllFlags() {
        add = sub = mul = div = false;
    }

    private float getValue() {
        String text = editText.getText().toString();
        if (text.isEmpty()) return 0;
        try {
            return Float.parseFloat(text);
        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "Invalid input", Toast.LENGTH_SHORT).show();
            return 0;
        }
    }

    private void calculateScientific(String type) {
        String inputText = editText.getText().toString().trim();

        if (inputText.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double val = Double.parseDouble(inputText);
            double result = 0;

            switch (type) {
                case "sin":
                    result = Math.sin(Math.toRadians(val));
                    break;

                case "cos":
                    result = Math.cos(Math.toRadians(val));
                    break;

                case "tan":
                    double radians = Math.toRadians(val);
                    if (Math.abs(Math.cos(radians)) < 1e-10) {
                        Toast.makeText(MainActivity.this, "tan(" + val + ") is undefined", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = Math.tan(radians);
                    break;

                case "log":
                    if (val <= 0) {
                        Toast.makeText(MainActivity.this, "Log undefined for zero or negative", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = Math.log10(val);
                    break;

                case "ln":
                    if (val <= 0) {
                        Toast.makeText(MainActivity.this, "Ln undefined for zero or negative", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = Math.log(val);
                    break;

                case "sqrt":
                    if (val < 0) {
                        Toast.makeText(MainActivity.this, "Cannot sqrt negative", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = Math.sqrt(val);
                    break;

                case "pow":
                    result = Math.pow(val, 2);
                    break;

                case "fact":
                    if (val < 0 || val != (int) val) {
                        Toast.makeText(MainActivity.this, "Factorial for non-negative integers only", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = 1;
                    for (int i = 1; i <= (int) val; i++) {
                        result *= i;
                    }
                    break;
            }

            editText.setText(String.format("%.5f", result));

        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "Invalid number", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
