package com.example.myapplication03;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
public class test01_MainActivity extends AppCompatActivity {

    private String[] names = new String[]{"Lion", "Tiger", "Monkey", "Dog", "Cat", "Elephant"};
    private int[] imageIds = new int[]{R.drawable.lion, R.drawable.tiger, R.drawable.monkey, R.drawable.dog, R.drawable.cat, R.drawable.elephant};
    private int selectedPosition = -1; // 在Activity中实现ListView的点击事件,记录当前选中的位置
    private NotificationManager notificationManager; // 将notificationManager声明为成员变量

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.test01_main);

        // 初始化NotificationManager
        notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
// 1. 通知渠道创建方（只需一次，在onCreate中创建）
        createNotificationChannel();

// 1. 权限请求方法

        //通知权限动态请求
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {// 1. 检查是否是 Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {// 2. 检查是否已有通知权限
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1001);// 3. 弹出权限请求对话框
            }
        }

        List<Map<String, Object>> listItems = new ArrayList<>();
        for (int i = 0; i < names.length; i++) {
            Map<String, Object> listItem = new HashMap<>();//创建空的HashMap
            listItem.put("animalName", names[i]);
            listItem.put("image", imageIds[i]);
            listItems.add(listItem);
        }
        SimpleAdapter simpleAdapter = new SimpleAdapter(this, listItems, R.layout.test01_simple_item,
                new String[]{"animalName", "image"}, new int[]{R.id.name, R.id.image});
//public SimpleAdapter(Context context,List<? extends Map<String, ?>> data,int resource,String[] from,int[] to)
// 应用程序上下文，包含Map的List集合（数据源），列表项布局文件的资源ID，指定数据源Map中的key名称（决定取哪些数据），资源ID数组（指定布局文件中View的ID，决定数据绑定到哪个控件）

        ListView list = findViewById(R.id.mylist);//从布局文件中获取ListView控件的实例，将找到的视图转换为ListView类型并赋值给变量list
        list.setAdapter(simpleAdapter);//将Adapter与ListView进行绑定

//1.点击事件处理方法        // 设置列表项点击监听器
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {

                //触发点击事件的AdapterView本身（即ListView），Adapter的 getView()方法返回的视图（被点击的具体列表项视图），被点击项在Adapter中的位置， 被点击项的行ID
                // 重置之前选中项的背景
                if (selectedPosition != -1) {//-1表示无选中项，selectedPosition != -1代表有选中项
                    //获取之前选中项对应的视图,getChildAt()需要相对索引.(整个数据列表中的绝对位置- 第一个可见项在数据列表中的绝对位置)
                    View previousView = adapterView.getChildAt(selectedPosition - list.getFirstVisiblePosition());
                    if (previousView != null) {
                        previousView.setSelected(false);//取消该视图的选中状态
                    }
                }

                // 设置当前项为选中状态（触发红色背景）
                view.setSelected(true);//设置视图的选中状态
                selectedPosition = position;//跟踪和记忆用户的选择状态

                // 获取点击项的数据
                String animalName = names[position];//获取点击项对应的动物名称

// 1.Toast显示方法                // (3) 使用Toast显示选中的列表项信息
                showToast(animalName);

//1. 通知发送方法                // (4) 发送通知
                sendNotification(animalName);
            }
        });
    }

    private void showToast(String animalName) {
        Toast.makeText(this, animalName, Toast.LENGTH_SHORT).show();
        //makeText( Context对象，要显示的文本内容，显示时长常量），show()实际显示Toast消息
    }

    private void createNotificationChannel() {// 创建通知渠道（Android 8.0+需要）

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "动物通知";//系统设置 > 通知 > 应用通知设置 里看到的渠道名称
            String description = "显示动物选择信息的通知渠道";//渠道描述
            int importance = NotificationManager.IMPORTANCE_HIGH;//设置重要性等级,有声音，有弹窗，状态栏显示图标

            //创建了一个"通知渠道",渠道ID（唯一标识符，自己定义），渠道名称，用户可在系统设置里看到（比如"消息通知"），重要性等级，决定通知是否响铃、弹窗等
            NotificationChannel channel = new NotificationChannel("ANIMAL_CHANNEL", name, importance);
            channel.setDescription(description);//设置渠道描述
            //注册渠道,一旦注册，用户就能在设置里看到这个渠道
            notificationManager.createNotificationChannel(channel);
        }
    }


    private void sendNotification(String animalName) {//在已创建好的“渠道”上，发通知

        // 检查notificationManager是否已初始化
        if (notificationManager == null) {
            notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        }
        // 创建通知
        // 使用列表项内容作为通知标题，自定义通知内容(创建一个通知构建器对象，为后续设置通知的各项属性和最终构建通知实例做准备。)(当前Activity的上下文,通知渠道ID)
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "ANIMAL_CHANNEL")
                .setSmallIcon(android.R.drawable.ic_dialog_info)// 使用应用程序图标
                .setContentTitle("通知") // 显示的Title为列表项内容
                .setContentText("您刚刚选择了" + animalName) // 通知内容自拟
                .setPriority(NotificationCompat.PRIORITY_HIGH) // 高优先级通知
                .setAutoCancel(true); // 点击后自动取消通知
//NotificationCompat.Builder构造函数(提供应用上下文环境,
        //设置通知的小图标.设置通知的主标题,通知的正文内容,设置通知的优先级,设置用户点击通知后是否自动消失)

        // 发送通知，使用时间戳作为通知ID确保每次通知都是唯一的
        int notificationId = (int) System.currentTimeMillis();

        notificationManager.notify(notificationId, builder.build());
        //将通知发送到系统通知栏（通知的唯一标识符，用于管理不同的通知；把之前设置的所有属性打包成一个完整的通知对象）
    }
}