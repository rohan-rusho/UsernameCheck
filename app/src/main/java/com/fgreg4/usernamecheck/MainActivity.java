package com.fgreg4.usernamecheck;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextMinChars;
    private AppCompatButton btnCheck, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textUsernameCheckResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextMinChars = findViewById(R.id.editTextMinChars);
        btnCheck = findViewById(R.id.btnCheckUsername);
        btnCopy = findViewById(R.id.btnCopyUsernameCheck);
        btnShare = findViewById(R.id.btnShareUsernameCheck);
        btnReset = findViewById(R.id.btnResetUsernameCheck);
        resultCard = findViewById(R.id.resultCardUsernameCheck);
        textUsernameCheckResult = findViewById(R.id.textUsernameCheckResult);

        resultCard.setVisibility(View.VISIBLE);
        textUsernameCheckResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkUsername();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void checkUsername() {
        String username = editTextUsername.getText().toString();
        String minStr = editTextMinChars.getText().toString().trim();

        if (username.isEmpty() || minStr.isEmpty()) {
            Toast.makeText(this, "Enter both username and min chars.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int minChars = Integer.parseInt(minStr);

            if (minChars <= 0) {
                resultText = "Min chars must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                if (username.length() >= minChars) {
                    resultText = "Valid";
                } else {
                    resultText = "Short";
                }
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }
            textUsernameCheckResult.setText(resultText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid min chars! Use numbers only.", Toast.LENGTH_SHORT).show();
            textUsernameCheckResult.setText("Result will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("UsernameCheck Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextUsername.setText("");
        editTextMinChars.setText("");
        resultText = "";
        textUsernameCheckResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}