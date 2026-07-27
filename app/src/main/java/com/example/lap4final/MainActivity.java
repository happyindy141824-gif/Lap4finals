package com.example.lap4final;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextNote note1 = new TextNote();
        note1.setTitle("ProJect4");
        note1.createdDate = "23/07/2026";
        note1.content = " ClassRoom ADVPRO ";
        note1.getSummary();
        chacklist list1 = new chacklist();
        list1.setTitle("ProJect4");
        list1.createdDate = "23/07/2026";
        list1.setItem("Program");
        list1.getSummary();
        Username user1 = new Username();
        user1.id = "6812247040";
        user1.name = "JIRIN";
        user1.password = "1A2B";
        user1.Address = "156 หมู่ที่ 5 ";
        user1.method();
    }
}