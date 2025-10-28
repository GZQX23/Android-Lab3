package com.example.myapplication03;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 实验一
        Button btnExp1 = findViewById(R.id.btn_exp1);
        btnExp1.setOnClickListener(v ->
                startActivity(new Intent(this, test01_MainActivity.class)));

        // 实验二
        Button btnExp2 = findViewById(R.id.btn_exp2);
        btnExp2.setOnClickListener(v ->
                startActivity(new Intent(this, test02_MainActivity.class)));

        // 实验三：设置界面
        Button btnExp3 = findViewById(R.id.btn_exp3);
        btnExp3.setOnClickListener(v ->
                startActivity(new Intent(this, test03_MainActivity.class)));

        // 实验四：设置界面
        Button btnExp4 = findViewById(R.id.btn_exp4);
        btnExp4.setOnClickListener(v ->
                startActivity(new Intent(this, test04_MainActivity.class)));
    }
}