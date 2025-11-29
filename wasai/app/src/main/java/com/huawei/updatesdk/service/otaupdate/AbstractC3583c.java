package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;

/* renamed from: com.huawei.updatesdk.service.otaupdate.c */
/* loaded from: classes.dex */
public abstract class AbstractC3583c {
    /* renamed from: a */
    public static void m7377a(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null && context != null) {
            try {
                context.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                C3484a.m7777d("ActivityUtil", "unregisterReceiver error:" + e.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m7376a(Context context, IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        if (intentFilter != null && broadcastReceiver != null && !m7378a(context)) {
            try {
                context.registerReceiver(broadcastReceiver, intentFilter);
            } catch (IllegalArgumentException e) {
                C3484a.m7777d("ActivityUtil", "registerReceiver error:" + e.toString());
            }
        }
    }

    /* renamed from: a */
    public static boolean m7378a(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        if (!activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed())) {
            return false;
        }
        C3484a.m7777d("ActivityUtil", "activity has bean finished, cannot instance:" + activity);
        return true;
    }
}
