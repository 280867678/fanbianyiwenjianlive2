package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* renamed from: com.google.android.exoplayer2.util.p */
/* loaded from: classes4.dex */
public final class C6833p {

    /* renamed from: a */
    public static final int f22623a = -1000;

    /* renamed from: b */
    public static final int f22624b = 0;

    /* renamed from: c */
    public static final int f22625c = 1;

    /* renamed from: d */
    public static final int f22626d = 2;

    /* renamed from: e */
    public static final int f22627e = 3;

    /* renamed from: f */
    public static final int f22628f = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.util.p$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6834a {
    }

    /* renamed from: a */
    public static void m47630a(Context context, String str, @AbstractC0220ap int i, int i2) {
        if (C6812ad.f22479a >= 26) {
            ((NotificationManager) context.getSystemService(TransferService.f7606c)).createNotificationChannel(new NotificationChannel(str, context.getString(i), i2));
        }
    }

    /* renamed from: a */
    public static void m47631a(Context context, int i, @AbstractC0209ag Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(TransferService.f7606c);
        if (notification != null) {
            notificationManager.notify(i, notification);
        } else {
            notificationManager.cancel(i);
        }
    }

    private C6833p() {
    }
}
