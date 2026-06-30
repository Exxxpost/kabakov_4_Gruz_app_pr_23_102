package com.example.taxigruz;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PersonalDataActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_data);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), bars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        DatabaseHelper db = new DatabaseHelper(this);
        String username = db.getLogin();

        TextView tvUsername = findViewById(R.id.tvUsername);
        String greeting = "Привет, " + username + "!";
        SpannableString spannable = new SpannableString(greeting);
        int start = "Привет, ".length();
        int end = start + username.length();
        spannable.setSpan(
                new ForegroundColorSpan(getResources().getColor(R.color.yellow_primary, null)),
                start, end, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvUsername.setText(spannable);

        ImageButton ibSettings = findViewById(R.id.ibSettings);
        ibSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingActivity.class)));

        findViewById(R.id.btnExit).setOnClickListener(v -> {
            Intent intent = new Intent(this, SessionManagerActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        findViewById(R.id.btnOnline).setOnClickListener(v ->
                Toast.makeText(this, "Онлайн", Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnLocation).setOnClickListener(v ->
                Toast.makeText(this, "Место", Toast.LENGTH_SHORT).show());
    }
}
