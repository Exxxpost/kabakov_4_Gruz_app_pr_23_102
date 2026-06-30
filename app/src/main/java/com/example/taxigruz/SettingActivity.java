package com.example.taxigruz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_view), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), bars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        findViewById(R.id.ibBack).setOnClickListener(v -> finish());

        findViewById(R.id.ibLogout).setOnClickListener(v -> {
            Intent intent = new Intent(this, SessionManagerActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        SwitchCompat swLocation = findViewById(R.id.swLocation);
        SwitchCompat swNotify = findViewById(R.id.swNotify);
        SwitchCompat swStats = findViewById(R.id.swStats);

        findViewById(R.id.btnResetSettings).setOnClickListener(v -> {
            swLocation.setChecked(false);
            swNotify.setChecked(true);
            swStats.setChecked(true);
            Toast.makeText(this, "Настройки сброшены", Toast.LENGTH_SHORT).show();
        });
    }
}
