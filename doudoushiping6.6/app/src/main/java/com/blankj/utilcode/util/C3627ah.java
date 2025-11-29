package com.blankj.utilcode.util;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.app.NotificationManagerCompat;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;

/* renamed from: com.blankj.utilcode.util.ah */
/* loaded from: classes2.dex */
public class C3627ah {
    private C3627ah() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m59335a(Context context, int i, Intent intent, int i2, String str, String str2) {
        ((NotificationManager) context.getSystemService(TransferService.f7606c)).notify(i, new NotificationCompat.Builder(context).setContentIntent(PendingIntent.getActivity(Utils.m59791a(), 0, intent, 134217728)).setContentTitle(str).setContentText(str2).setSmallIcon(i2).setAutoCancel(true).build());
    }

    /* renamed from: a */
    public static void m59334a(Context context, int i, String str, Intent intent, int i2, String str2, String str3) {
        ((NotificationManager) context.getSystemService(TransferService.f7606c)).notify(i, new NotificationCompat.Builder(context).setContentIntent(intent != null ? PendingIntent.getActivity(Utils.m59791a(), 0, intent, 134217728) : null).setContentTitle(str2).setContentText(str3).setSmallIcon(i2).setGroup(str).setAutoCancel(true).build());
    }

    /* renamed from: a */
    public static void m59336a(int i, String str, String str2) {
        ((NotificationManager) Utils.m59791a().getSystemService(TransferService.f7606c)).notify(0, new NotificationCompat.Builder(Utils.m59791a()).setContentTitle(str).setContentText(str2).setSmallIcon(i).setAutoCancel(true).build());
    }

    /* renamed from: a */
    public static void m59333a(@AbstractC0209ag String str, int i) {
        NotificationManagerCompat.from(Utils.m59791a()).cancel(str, i);
    }

    /* renamed from: a */
    public static void m59337a(int i) {
        NotificationManagerCompat.from(Utils.m59791a()).cancel(i);
    }

    /* renamed from: a */
    public static void m59338a() {
        NotificationManagerCompat.from(Utils.m59791a()).cancelAll();
    }
}
