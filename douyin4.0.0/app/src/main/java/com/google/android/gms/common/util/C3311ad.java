package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: com.google.android.gms.common.util.ad */
/* loaded from: classes.dex */
public final class C3311ad {

    /* renamed from: b */
    private static long f21789b;

    /* renamed from: a */
    private static final IntentFilter f21788a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    /* renamed from: c */
    private static float f21790c = Float.NaN;

    @TargetApi(20)
    /* renamed from: a */
    public static int m21081a(Context context) {
        boolean z;
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f21788a);
        int i = 0;
        int i2 = ((registerReceiver == null ? 0 : registerReceiver.getIntExtra("plugged", 0)) & 7) != 0 ? 1 : 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        if (C3335v.m20986i()) {
            z = powerManager.isInteractive();
        } else {
            z = powerManager.isScreenOn();
        }
        if (z) {
            i = 2;
        }
        return i | i2;
    }

    /* renamed from: b */
    public static synchronized float m21080b(Context context) {
        synchronized (C3311ad.class) {
            if (SystemClock.elapsedRealtime() - f21789b >= 60000 || Float.isNaN(f21790c)) {
                Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f21788a);
                if (registerReceiver != null) {
                    f21790c = registerReceiver.getIntExtra(FirebaseAnalytics.C4375b.f24954q, -1) / registerReceiver.getIntExtra("scale", -1);
                }
                f21789b = SystemClock.elapsedRealtime();
                return f21790c;
            }
            return f21790c;
        }
    }
}
