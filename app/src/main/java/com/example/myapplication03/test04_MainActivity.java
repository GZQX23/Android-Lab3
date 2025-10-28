package com.example.myapplication03;

import android.graphics.Color;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test04_MainActivity extends AppCompatActivity {

    // 定义了选中项的背景色、文字色，以及默认文字色。
    private static final int SELECTED_BG_COLOR = 0xFF2196F3; // 选中项背景色（蓝色）
    private static final int SELECTED_TEXT_COLOR = Color.WHITE; // 选中项文字色（白色）
    private static final int NORMAL_TEXT_COLOR = Color.BLACK;   //

    // 声明控件变量
    private ListView listView;              // 要展示的列表。
    private ArrayAdapter<String> adapter;   // 列表适配器，用于控制每个 item 的显示。
    private List<String> dataList;          // 数据源
    private ActionMode actionMode;          // 多选模式下出现的顶部操作栏对象。// 多选模式对象
    private SparseBooleanArray selectedItems; // 存储选中状态（位置->是否选中）

    private String[] nums = new String[]{"One", "Two", "Three", "Four", "Five"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.test04_main);

        initializeData();     // 初始化数据
        setupListView();      // 设置列表视图
    }

    /**
     * 初始化数据列表
     * 将数组数据转换为ArrayList，便于动态操作
     */

    private void initializeData() {
        dataList = new ArrayList<>(Arrays.asList(nums)); // 创建数据列表
        selectedItems = new SparseBooleanArray(); // 初始化选中状态存储，用于记录每个 item 是否被选中。
    }

    /**
     * 设置ListView和相关监听器
     * 包括：适配器、多选模式、点击事件
     */
    private void setupListView() {
        // 1. 查找ListView控件
        listView = findViewById(R.id.listView);

        // 2. 创建并设置自定义适配器
        adapter = new CustomAdapter();
        listView.setAdapter(adapter);

        // 3. 设置多选模式和ActionMode监听器
        setupMultiChoiceMode();

        // 4. 设置列表项点击事件
        setupItemClickListener();
    }

    /**
     * 自定义适配器类 - 控制列表项的显示和选中状态
     */
    private class CustomAdapter extends ArrayAdapter<String> {//是 Android 提供的一个通用适配器，用于将一组数据（比如 String 列表）绑定到列表控件（比如 ListView）上。

        public CustomAdapter() {
            super(test04_MainActivity.this, R.layout.test04_list_item, dataList);
        }

        /**
         *  为 ListView中的每一个 item（项）创建并返回一个 View（视图）
         *  传入当前要显示的 item 的位置（position）、可能被复用的旧视图（convertView）、以及父容器（parent）
         */
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // 用于为 ListView 中的 每一个 item（项）创建并返回一个 View（视图）
            if (convertView == null) {//当前没有可复用的视图，手动加载（inflate）一个新的布局。
                convertView = getLayoutInflater().inflate(R.layout.test04_list_item, parent, false);
            }

            // 查找文本视图
            TextView textView = convertView.findViewById(R.id.num);

            // 设置文本内容num,(返回数据列表中索引为 position 的那个数据项)
            textView.setText(getItem(position));

            // 根据选中状态设置样式
            if (selectedItems.get(position)) {
                // 选中状态：蓝色背景 + 白色文字
                convertView.setBackgroundColor(SELECTED_BG_COLOR);
                textView.setTextColor(SELECTED_TEXT_COLOR);
            } else {
                // 正常状态：透明背景 + 黑色文字
                convertView.setBackgroundColor(Color.TRANSPARENT);
                textView.setTextColor(NORMAL_TEXT_COLOR);
            }

            return convertView;
        }
    }

    /**
     * 设置多选模式和ActionMode监听器
     * 实现长按进入多选模式的功能
     */
    private void setupMultiChoiceMode() {
        // 启用多选模式
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE_MODAL);

        // 设置多选监听器
        listView.setMultiChoiceModeListener(new AbsListView.MultiChoiceModeListener() {

            /**
             * 创建ActionMode时的回调 - 初始化菜单
             */
            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                // 加载菜单布局
                MenuInflater inflater = mode.getMenuInflater();
                inflater.inflate(R.menu.test04_menu, menu);
                actionMode = mode; // 保存ActionMode引用 mode参数，它代表刚刚创建的 ActionMode 对象。但是他是局部变量，只在当前方法内有效。如果希望在 其他地方（比如删除按钮点击后、或者取消选择后）能够关闭这个 ActionMode​​，你就必须​​持有它的引用​​，也就是把它赋值给一个成员变量
                updateActionModeTitle(); // 更新标题
                return true; // 返回true表示成功创建
            }

            /**
             * 准备ActionMode时的回调
             */
            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false; // 返回false表示不重新创建菜单
            }

            /**
             * 点击ActionMode菜单项时的回调 - 处理删除操作
             */
            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                if (item.getItemId() == R.id.action_delete) {
                    deleteSelectedItems(); // 执行删除
                    mode.finish(); // 结束ActionMode
                    return true;   // 返回true表示已处理
                }
                return false; // 返回false让系统处理
            }

            /**
             * 销毁ActionMode时的回调 - 清理资源
             */
            @Override
            public void onDestroyActionMode(ActionMode mode) {
                clearSelection();     // 清空选中状态
                adapter.notifyDataSetChanged(); // 刷新列表
                actionMode = null;    // 释放引用
            }

            /**
             * 列表项选中状态改变时的回调 - 更新UI
             */
            @Override
            public void onItemCheckedStateChanged(ActionMode mode, int position, long id, boolean checked) {
                selectedItems.put(position, checked); // 更新选中状态
                adapter.notifyDataSetChanged();       // 刷新列表显示
                updateActionModeTitle();              // 更新标题数量
            }
        });
    }

    /**
     * 设置列表项点击事件 - 普通点击响应
     */
    private void setupItemClickListener() {
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // 显示点击的项目内容
                String message = "点击了: " + dataList.get(position);
                Toast.makeText(test04_MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * 更新ActionMode标题 - 显示选中数量
     */
    private void updateActionModeTitle() {
        if (actionMode != null) {
            int count = getSelectedCount();
            actionMode.setTitle(count + " selected");
        }
    }

    /**
     * 获取当前选中的项目数量
     * @return 选中数量
     */
    private int getSelectedCount() {
        int count = 0;
        for (int i = 0; i < selectedItems.size(); i++) {
            if (selectedItems.valueAt(i)) {
                count++;
            }
        }
        return count;
    }

    /**
     * 删除选中的项目
     * 从后往前删除避免索引问题
     */
    private void deleteSelectedItems() {
        int deleteCount = getSelectedCount();

        // 从后往前遍历删除（避免索引错乱）
        for (int i = dataList.size() - 1; i >= 0; i--) {
            if (selectedItems.get(i)) {
                dataList.remove(i); // 从数据源删除
            }
        }

        clearSelection(); // 清空选中状态
        adapter.notifyDataSetChanged(); // 刷新列表

        // 显示删除结果提示
        Toast.makeText(this, "删除了 " + deleteCount + " 个项目", Toast.LENGTH_SHORT).show();
    }

    /**
     * 清空所有选中状态
     */
    private void clearSelection() {
        selectedItems.clear();
    }
}
