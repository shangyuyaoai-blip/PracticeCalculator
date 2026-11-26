package com.example.practicecalculator;

import android.os.Bundle;
import android.widget.Button;     //引入大标题
import android.widget.EditText;   //引入大标题
import android.widget.TextView;   //引入大标题
import android.content.Intent;    //把结果发给报告页用的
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
        });         //在这个后面加要写的东西

        EditText firstInput = findViewById(R.id.firstNumber);
        EditText secondInput = findViewById(R.id.editSecondNumber);
        Button calculateButton = findViewById(R.id.btnCalculate);
        TextView resultText = findViewById(R.id.textResult);

        calculateButton.setOnClickListener(v -> {
           String firstText = firstInput.getText().toString();
           String secondText = secondInput.getText().toString();

           try{
               double first = Double.parseDouble(firstText);
               double second = Double.parseDouble(secondText);
               double sum = first + second;

               Intent intent = new Intent(MainActivity.this, ReportActivity.class);  //从 MainActivity 去 ReportActivity
               intent.putExtra("sum", sum);  //putExtra("sum", sum) 把计算结果装进去。`"sum"是数据的名字，要和报告页getDoubleExtra("sum", 0.0)` 里的名字一致。
               startActivity(intent);  //打开报告页
           }catch (NumberFormatException e){                         //输入无效时，提示
               resultText.setText("Please enter two valid numbers");
           }
        });
    }
}