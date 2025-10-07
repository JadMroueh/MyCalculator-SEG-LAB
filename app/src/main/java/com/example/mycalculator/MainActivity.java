package com.example.mycalculator;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView text_display;

    // Array of all button IDs (so we don’t have to assign each manually)
    private final int[] buttonIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.button5, R.id.button6, R.id.button7,
            R.id.button8, R.id.button9, R.id.button10,
            R.id.button11, R.id.button12, R.id.btn_dot,
            R.id.btn_plus, R.id.button8, R.id.button12,
            R.id.button16, R.id.btn_clear, R.id.btn_equal
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        text_display = findViewById(R.id.textview_input_display);

        // Attach listener to every button dynamically
        for (int id : buttonIds) {
            Button btn = findViewById(id);
            if (btn != null) btn.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        Button b = (Button) v;
        String value = b.getTag() != null ? b.getTag().toString() : b.getText().toString();

        switch (v.getId()) {
            case R.id.btn_clear:
                clearDisplay();
                break;

            case R.id.btn_equal:
                evaluateAndShow();
                break;

            default:
                addInput(value);
                break;
        }
    }

    private void addInput(String input) {
        String current = text_display.getText().toString();
        text_display.setText(current + input);
    }

    private void clearDisplay() {
        text_display.setText("");
    }

    private void evaluateAndShow() {
        String expression = text_display.getText().toString();
        if (expression.isEmpty()) return;

        try {
            String result = MathEval.eval(expression);
            BigDecimal decimal = new BigDecimal(result);
            // Round safely to 2 decimals if needed
            String formatted = decimal.stripTrailingZeros().toPlainString();
            text_display.setText(formatted);
        } catch (Exception e) {
            text_display.setText("Error");
        }
    }
}
