package com.example.myapplication03;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class test02_MainActivity extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 移除标题栏
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        showLoginDialog();
    }

    private void showLoginDialog() {
        // 1. 用布局加载器把自定义布局 inflate 成 View
        LayoutInflater inflater = LayoutInflater.from(this);
        View loginView = inflater.inflate(R.layout.test02_login, null);

        // 2. 找到对话框里的控件
        EditText etUser = loginView.findViewById(R.id.Username);      // 稍后给 EditText 加 id
        EditText etPwd  = loginView.findViewById(R.id.Password);
        Button btnCancel = loginView.findViewById(R.id.Cancel);
        Button btnSign   = loginView.findViewById(R.id.Sign);

        // 3. 创建 AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("RNOROIO RPP");
        builder.setView(loginView);// 把自定义布局塞进去
        builder.setCancelable(true);        // 不允许返回键取消

        AlertDialog dialog = builder.create();
        dialog.show();

        // 4. 给两个按钮挂事件


    }

}
