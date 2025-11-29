package com.seven.movie.cachemovie.m3u8download;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager.RunningTaskInfo;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;

public class DownNotificationBroadcastReceiver extends BroadcastReceiver {
    public static final String TYPE = "receiver_acton";

    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        intent = intent.getIntExtra(TYPE, -1);
        if (intent != -1) {
            ((NotificationManager) context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION)).cancel(intent);
        }
        intent = "notification_download_finish";
        if (!(action.equals("notification_clicked") == null && action.equals(intent) == null)) {
            context = action.equals(intent);
        }
        context = "notification_cancelled";
        if (action.equals(context) != null) {
            Log.e(context, context);
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void setTopApp(Context context, int i) {
        if (isRunningForeground(context) == 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            for (RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(100)) {
                if (runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) {
                    activityManager.moveTaskToFront(runningTaskInfo.id, 0);
                    return;
                }
            }
        }
    }

    public static boolean isRunningForeground(Context context) {
        for (RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(context.getApplicationInfo().processName)) {
                return true;
            }
        }
        return null;
    }
}
