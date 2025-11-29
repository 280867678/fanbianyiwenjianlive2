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
    public static final int f18317a = -1000;

    /* renamed from: b */
    public static final int f18318b = 0;

    /* renamed from: c */
    public static final int f18319c = 1;

    /* renamed from: d */
    public static final int f18320d = 2;

    /* renamed from: e */
    public static final int f18321e = 3;

    /* renamed from: f */
    public static final int f18322f = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Importance {
    }

    /* renamed from: a */
    public static void m20416a(Context context, String str, @StringRes int i, int i2) {
        if (C2493ab.f18334a >= 26) {
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel(str, context.getString(i), i2));
        }
    }

    /* renamed from: a */
    public static void m20417a(Context context, int i, @Nullable Notification notification) {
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
