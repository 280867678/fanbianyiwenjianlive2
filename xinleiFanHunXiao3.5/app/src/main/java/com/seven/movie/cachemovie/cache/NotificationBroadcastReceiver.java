package com.seven.movie.cachemovie.cache;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferService;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.utils.ARouterUtils;

/* loaded from: classes9.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static final String TYPE = "hlw_receiver_acton";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        int intExtra = intent.getIntExtra(TYPE, -1);
        if (intExtra != -1) {
            ((NotificationManager) context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION)).cancel(intExtra);
        }
        if (StringUtils.emptyString(action).equals("notification_clicked") || StringUtils.emptyString(action).equals("notification_download_finish")) {
            boolean equals = action.equals("notification_download_finish");
            try {
                if (AppManager.getAppManager().activityClassIsLive(ARouterUtils.convertClazzForUri(RouterHub.APP_MAIN_ACTIVITY))) {
                    setTopApp(context, equals ? 1 : 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (StringUtils.emptyString(action).equals("notification_cancelled")) {
            Log.e("notification_cancelled", "notification_cancelled");
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void setTopApp(Context context, int i) {
        if (!isRunningForeground(context)) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(100)) {
                if (runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) {
                    activityManager.moveTaskToFront(runningTaskInfo.id, 0);
                    jumpToDownloadPage(context, i);
                    return;
                }
            }
            return;
        }
        jumpToDownloadPage(context, i);
    }

    public static boolean isRunningForeground(Context context) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(context.getApplicationInfo().processName)) {
                return true;
            }
        }
        return false;
    }

    public static void jumpToDownloadPage(Context context, int i) {
        try {
            Class<?> convertClazzForUri = ARouterUtils.convertClazzForUri(RouterHub.APP_MAIN_ACTIVITY);
            boolean z = false;
            if (!AppManager.getAppManager().getTopActivity().getClass().equals(convertClazzForUri)) {
                AppManager.getAppManager().killAll(convertClazzForUri);
            }
            Bundle bundle = new Bundle();
            if (i == 1) {
                z = true;
            }
            bundle.putBoolean("type", z);
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE, bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
