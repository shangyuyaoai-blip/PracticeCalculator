package com.example.practicecalculator;

import android.os.Bundle;
import android.widget.TextView;     //记得引入大标题
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView reportResult = findViewById(R.id.reportResult);
        double sum = getIntent().getDoubleExtra("sum", 0.0);    //从打开报告页时收到的 Intent 里，取出名叫 "sum" 的 double。`0.0` 是没收到这个值时的默认值。
        reportResult.setText("Result: " + sum);   //把计算结果写到报告页上
    }
}