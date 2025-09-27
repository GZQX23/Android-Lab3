package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 创建一个 TextView
        TextView textView = new TextView(this);
        textView.setText("Hello World!"); // 设置文本
        textView.setTextSize(24);         // 设置字体大小
        textView.setPadding(20, 20, 20, 20); // 设置内边距

        // 将 TextView 设置为 Activity 的布局
        setContentView(textView);
    }
}