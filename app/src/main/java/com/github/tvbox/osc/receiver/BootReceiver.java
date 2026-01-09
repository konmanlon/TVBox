package com.github.tvbox.osc.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.github.tvbox.osc.ui.activity.HomeActivity; // 确保这里指向 TVBox 的启动页 Activity

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // 检查是否是开机广播
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            
            // 创建启动 Intent
            // 注意：TVBox 的入口通常是 HomeActivity
            Intent i = new Intent(context, HomeActivity.class);
            
            // 在广播中启动 Activity 必须添加 FLAG_ACTIVITY_NEW_TASK
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            
            // 启动应用
            context.startActivity(i);
        }
    }
}