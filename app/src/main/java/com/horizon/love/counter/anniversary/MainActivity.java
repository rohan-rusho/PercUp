package com.horizon.love.counter.anniversary;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputOldValue, inputNewValue;
    private AppCompatButton btnCalculatePercUp, btnCopyPercUp, btnSharePercUp, btnResetPercUp;
    private CardView resultCardPercUp;
    private TextView textPercUpResult;
    private String percUpResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputOldValue = findViewById(R.id.inputOldValue);
        inputNewValue = findViewById(R.id.inputNewValue);
        btnCalculatePercUp = findViewById(R.id.btnCalculatePercUp);
        btnCopyPercUp = findViewById(R.id.btnCopyPercUp);
        btnSharePercUp = findViewById(R.id.btnSharePercUp);
        btnResetPercUp = findViewById(R.id.btnResetPercUp);
        resultCardPercUp = findViewById(R.id.resultCardPercUp);
        textPercUpResult = findViewById(R.id.textPercUpResult);

        btnCalculatePercUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePercUp();
            }
        });

        btnCopyPercUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyPercUpResult();
            }
        });

        btnSharePercUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sharePercUpResult();
            }
        });

        btnResetPercUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyPercUp.setVisibility(View.GONE);
        btnSharePercUp.setVisibility(View.GONE);
        resultCardPercUp.setVisibility(View.GONE);
    }

    private void calculatePercUp() {
        String oldStr = inputOldValue.getText().toString().trim();
        String newStr = inputNewValue.getText().toString().trim();

        if (TextUtils.isEmpty(oldStr) || TextUtils.isEmpty(newStr)) {
            percUpResultText = "Please enter both old and new values.";
            textPercUpResult.setText(percUpResultText);
            resultCardPercUp.setVisibility(View.VISIBLE);
            btnCopyPercUp.setVisibility(View.GONE);
            btnSharePercUp.setVisibility(View.GONE);
            return;
        }

        double oldValue = Double.parseDouble(oldStr);
        double newValue = Double.parseDouble(newStr);

        if (oldValue == 0) {
            percUpResultText = "Old value cannot be zero.";
            textPercUpResult.setText(percUpResultText);
            resultCardPercUp.setVisibility(View.VISIBLE);
            btnCopyPercUp.setVisibility(View.GONE);
            btnSharePercUp.setVisibility(View.GONE);
            return;
        }

        double change = newValue - oldValue;
        double percentChange = (change / oldValue) * 100.0;

        String direction = percentChange >= 0 ? "Increase" : "Decrease";
        percUpResultText = String.format("%s: %.2f%%\nOld Value: %.2f\nNew Value: %.2f",
                direction, Math.abs(percentChange), oldValue, newValue);

        textPercUpResult.setText(percUpResultText);
        resultCardPercUp.setVisibility(View.VISIBLE);
        btnCopyPercUp.setVisibility(View.VISIBLE);
        btnSharePercUp.setVisibility(View.VISIBLE);
    }

    private void copyPercUpResult() {
        if (!TextUtils.isEmpty(percUpResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("PercUp Result", percUpResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Result copied to clipboard");
        }
    }

    private void sharePercUpResult() {
        if (!TextUtils.isEmpty(percUpResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, percUpResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Percentage Change"));
        }
    }

    private void resetAll() {
        inputOldValue.setText("");
        inputNewValue.setText("");
        resultCardPercUp.setVisibility(View.GONE);
        btnCopyPercUp.setVisibility(View.GONE);
        btnSharePercUp.setVisibility(View.GONE);
        percUpResultText = "";
    }

    private void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}