package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 移除标题栏
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        // 选择要运行的XML文件：
        //setContentView(R.layout.activity_main);        // 运行主布局
        //setContentView(R.layout.activity_helloworld); // 运行Hello World布局
        //setContentView(R.layout.activity_constraint); // 运行Constraint布局
        setContentView(R.layout.activity_constraint2); // 运行Constraint2布局
        //setContentView(R.layout.activity_linear);     // 运行Linear布局
        //setContentView(R.layout.activity_table);       // 运行Table布局
    }
}