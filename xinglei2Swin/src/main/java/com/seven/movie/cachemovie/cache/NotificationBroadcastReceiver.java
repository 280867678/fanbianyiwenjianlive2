package com.seven.movie.cachemovie.cache;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager.RunningTaskInfo;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.utils.ARouterUtils;

public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static final String TYPE = "hlw_receiver_acton";

    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        intent = intent.getIntExtra(TYPE, -1);
        if (intent != -1) {
            ((NotificationManager) context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION)).cancel(intent);
        }
        String str = "notification_download_finish";
        if (!(StringUtils.emptyString(action).equals("notification_clicked") == null && StringUtils.emptyString(action).equals(str) == null)) {
            intent = action.equals(str);
            try {
                if (AppManager.getAppManager().activityClassIsLive(ARouterUtils.convertClazzForUri(RouterHub.APP_MAIN_ACTIVITY))) {
                    setTopApp(context, intent);
                }
            } catch (Context context2) {
                context2.printStackTrace();
            }
        }
        intent = "notification_cancelled";
        if (StringUtils.emptyString(action).equals(intent) != null) {
            Log.e(intent, intent);
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void setTopApp(Context context, int i) {
        if (isRunningForeground(context)) {
            jumpToDownloadPage(context, i);
            return;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        for (RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(100)) {
            if (runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) {
                activityManager.moveTaskToFront(runningTaskInfo.id, 0);
                jumpToDownloadPage(context, i);
                return;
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

    public static void jumpToDownloadPage(Context context, int i) {
        try {
            boolean z = false;
            if (!AppManager.getAppManager().getTopActivity().getClass().equals(ARouterUtils.convertClazzForUri(RouterHub.APP_MAIN_ACTIVITY))) {
                AppManager.getAppManager().killAll(new Class[]{context});
            }
            context = new Bundle();
            String str = "type";
            if (i == 1) {
                z = true;
            }
            context.putBoolean(str, z);
            Utils.navigation(AppManager.getAppManager().getTopActivity(), CacheComponent.CACHE_MY_CACHE, context);
        } catch (Context context2) {
            context2.printStackTrace();
        }
    }
}
