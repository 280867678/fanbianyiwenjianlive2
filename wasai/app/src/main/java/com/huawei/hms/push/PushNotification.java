package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.p312b.HwBuildEx;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.Date;

/* renamed from: com.huawei.hms.push.r */
/* loaded from: classes.dex */
public class PushNotification {

    /* renamed from: a */
    private static int f16217a;

    /* renamed from: a */
    public static synchronized void m8103a(Context context, PushSelfShowMessage nVar) {
        int i;
        int i2;
        int i3;
        int i4;
        synchronized (PushNotification.class) {
            if (context != null && nVar != null) {
                HMSLog.m7979a("PushSelfShowLog", " showNotification , the msg id = " + nVar.m8151a());
                if (f16217a == 0) {
                    f16217a = (context.getPackageName() + new Date().toString()).hashCode();
                }
                if (TextUtils.isEmpty(nVar.m8141e())) {
                    String t = nVar.m8119t();
                    if (!TextUtils.isEmpty(t)) {
                        int hashCode = t.hashCode();
                        nVar.m8150a(hashCode);
                        HMSLog.m7979a("PushSelfShowLog", "notification msgTag = " + hashCode);
                    }
                    if (nVar.m8118u() != -1) {
                        i4 = nVar.m8118u();
                        i3 = f16217a + 1;
                        f16217a = i3;
                        i2 = f16217a + 1;
                        f16217a = i2;
                        i = f16217a + 1;
                        f16217a = i;
                    } else {
                        i4 = f16217a + 1;
                        f16217a = i4;
                        i3 = f16217a + 1;
                        f16217a = i3;
                        i2 = f16217a + 1;
                        f16217a = i2;
                        i = f16217a + 1;
                        f16217a = i;
                    }
                } else {
                    i4 = (nVar.m8133i() + nVar.m8141e()).hashCode();
                    i3 = f16217a + 1;
                    f16217a = i3;
                    i2 = f16217a + 1;
                    f16217a = i2;
                    i = f16217a + 1;
                    f16217a = i;
                }
                HMSLog.m7979a("PushSelfShowLog", "notifyId:" + i4 + ",openNotifyId:" + i3 + ",delNotifyId:" + i2 + ",alarmNotifyId:" + i);
                Notification notification = null;
                if (C3432t.m8087a()) {
                    notification = m8101a(context, nVar, i4, i3, i2);
                }
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (!(notificationManager == null || notification == null)) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        notificationManager.createNotificationChannel(new NotificationChannel("HwPushChannelID", context.getString(ResourceLoaderUtil.m8237c("hms_push_channel")), 3));
                    }
                    notificationManager.notify(i4, notification);
                    m8093c(context, nVar, i4, i);
                    PushAnalyticsUtils.m8167a(context, "100", String.valueOf(i4), nVar);
                }
            }
        }
    }

    /* renamed from: a */
    private static PendingIntent m8102a(Context context, PushSelfShowMessage nVar, int i, int i2) {
        return PendingIntent.getBroadcast(context, i2, m8100a(context, nVar, i, "1", 268435456), 134217728);
    }

    /* renamed from: b */
    private static PendingIntent m8096b(Context context, PushSelfShowMessage nVar, int i, int i2) {
        return PendingIntent.getBroadcast(context, i2, m8100a(context, nVar, i, "2", 268435456), 134217728);
    }

    /* renamed from: a */
    private static Intent m8100a(Context context, PushSelfShowMessage nVar, int i, String str, int i2) {
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        intent.putExtra("selfshow_info", nVar.m8145c()).putExtra("selfshow_token", nVar.m8143d()).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", i).setPackage(context.getPackageName()).setFlags(i2);
        return intent;
    }

    /* renamed from: a */
    private static Notification m8101a(Context context, PushSelfShowMessage nVar, int i, int i2, int i3) {
        Notification.Builder builder = new Notification.Builder(context);
        if (NotificationUtils.m8107a(nVar) == NotifyStyle.STYLE_BIGTEXT) {
            NotificationUtils.m8108a(builder, nVar.m8121r(), nVar);
        }
        NotificationIconUtil.m8111a(context, builder, nVar);
        m8098a(nVar, builder);
        m8099a(context, nVar, builder);
        m8095b(context, nVar, builder);
        m8106a(builder);
        m8094b(nVar, builder);
        m8092c(nVar, builder);
        builder.setContentIntent(m8102a(context, nVar, i, i2));
        builder.setDeleteIntent(m8096b(context, nVar, i, i3));
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("HwPushChannelID");
        }
        m8105a(context, builder, nVar);
        m8097b(context, builder, nVar);
        return builder.build();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static void m8105a(Context context, Notification.Builder builder, PushSelfShowMessage nVar) {
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle = new Bundle();
            String i = nVar.m8133i();
            if (!TextUtils.isEmpty(i)) {
                bundle.putString("hw_origin_sender_package_name", i);
                builder.setExtras(bundle);
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static void m8097b(Context context, Notification.Builder builder, PushSelfShowMessage nVar) {
        if (HwBuildEx.C3230a.f15394a >= 11 && C3432t.m8086a(context)) {
            Bundle bundle = new Bundle();
            String i = nVar.m8133i();
            HMSLog.m7977b("PushSelfShowLog", "the package name of notification is:" + i);
            if (!TextUtils.isEmpty(i)) {
                String a = C3432t.m8082a(context, i);
                HMSLog.m7977b("PushSelfShowLog", "the app name is:" + a);
                if (a != null) {
                    bundle.putCharSequence("android.extraAppName", a);
                }
            }
            builder.setExtras(bundle);
        }
    }

    /* renamed from: a */
    public static void m8104a(Context context, Intent intent, long j, int i) {
        try {
            HMSLog.m7979a("PushSelfShowLog", "enter setDelayAlarm(intent:" + intent.toURI() + " interval:" + j + "ms, context:" + context);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, i, intent, 134217728));
            }
        } catch (Exception e) {
            HMSLog.m7976c("PushSelfShowLog", "set DelayAlarm error" + e.toString());
        }
    }

    /* renamed from: c */
    private static void m8093c(Context context, PushSelfShowMessage nVar, int i, int i2) {
        HMSLog.m7977b("PushSelfShowLog", "setAutoClear time is: " + nVar.m8139f());
        if (nVar.m8139f() > 0) {
            m8104a(context, m8100a(context, nVar, i, "-1", 32), nVar.m8139f(), i2);
        }
    }

    /* renamed from: a */
    private static void m8098a(PushSelfShowMessage nVar, Notification.Builder builder) {
        String p = nVar.m8123p();
        if (!TextUtils.isEmpty(p)) {
            builder.setSubText(p);
        }
    }

    /* renamed from: a */
    private static void m8099a(Context context, PushSelfShowMessage nVar, Notification.Builder builder) {
        String str;
        if (TextUtils.isEmpty(nVar.m8127l())) {
            str = context.getResources().getString(context.getApplicationInfo().labelRes);
        } else {
            str = nVar.m8127l();
        }
        String k = nVar.m8129k();
        builder.setContentTitle(str);
        builder.setContentText(k);
    }

    /* renamed from: b */
    private static void m8095b(Context context, PushSelfShowMessage nVar, Notification.Builder builder) {
        Bitmap a = NotificationIconUtil.m8110a(context, nVar);
        if (a != null) {
            builder.setLargeIcon(a);
        }
    }

    /* renamed from: a */
    private static void m8106a(Notification.Builder builder) {
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
    }

    /* renamed from: b */
    private static void m8094b(PushSelfShowMessage nVar, Notification.Builder builder) {
        boolean z = true;
        if (nVar.m8120s() != 1) {
            z = false;
        }
        builder.setAutoCancel(z);
        builder.setOngoing(false);
    }

    /* renamed from: c */
    private static void m8092c(PushSelfShowMessage nVar, Notification.Builder builder) {
        builder.setTicker(nVar.m8117v());
    }
}
