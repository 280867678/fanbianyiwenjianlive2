package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class NotificationUtil {

    /* renamed from: a */
    public static final int f20343a = -1000;

    /* renamed from: b */
    public static final int f20344b = 0;

    /* renamed from: c */
    public static final int f20345c = 1;

    /* renamed from: d */
    public static final int f20346d = 2;

    /* renamed from: e */
    public static final int f20347e = 3;

    /* renamed from: f */
    public static final int f20348f = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Importance {
    }

    /* renamed from: a */
    public static void m23001a(Context context, String str, @StringRes int i, int i2) {
        if (C2855ab.f20360a >= 26) {
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel(str, context.getString(i), i2));
        }
    }

    /* renamed from: a */
    public static void m23002a(Context context, int i, @Nullable Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notification != null) {
            notificationManager.notify(i, notification);
        } else {
            notificationManager.cancel(i);
        }
    }

    private NotificationUtil() {
    }
}
