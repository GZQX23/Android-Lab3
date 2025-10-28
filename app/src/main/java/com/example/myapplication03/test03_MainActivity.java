package com.example.myapplication03;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class test03_MainActivity extends AppCompatActivity {

    private TextView tvTest;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test03_main);//将 XML 布局文件设置到 Activity 中显示

        tvTest = findViewById(R.id.test);//：在布局中找到 ID 为 test的视图控件,必须在 setContentView之后调用
    }

    //onCreateOptionsMenu(当需要创建选项菜单时由系统自动调用)和 onOptionsItemSelected(当用户点击菜单项时由系统自动调用)都是 Android 系统的标准方法

    /* 1. 把 XML 填充到菜单 系统会在用户第一次点“⋮”时自动回调此方法*/

    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.test03_menu_main,menu);
        return true;
    }

    /*2. 监听菜单项的点击事件 用户每次点任意菜单项都会回调此方法*/

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.s) {                 // 小（10 sp）
            tvTest.setTextSize(10);
            return true;
        }
        if (id == R.id.m) {                 // 中（16 sp）
            tvTest.setTextSize(16);
            return true;
        }
        if (id == R.id.l) {                 // 大（20 sp）
            tvTest.setTextSize(20);
            return true;
        }

        if (id == R.id.red) {               // 红色
            tvTest.setTextColor(0xFFFF0000);
            return true;
        }
        if (id == R.id.black) {             // 黑色
            tvTest.setTextColor(0xFF000000);
            return true;
        }

        if (id == R.id.menu) {
            Toast.makeText(this, "你点击了普通菜单项", Toast.LENGTH_SHORT).show();
            return super.onOptionsItemSelected(item);
        }
        return super.onOptionsItemSelected(item);
    }
}
