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
public final class C2948ad {

    /* renamed from: b */
    private static long f19763b;

    /* renamed from: a */
    private static final IntentFilter f19762a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    /* renamed from: c */
    private static float f19764c = Float.NaN;

    @TargetApi(20)
    /* renamed from: a */
    public static int m18496a(Context context) {
        boolean z;
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f19762a);
        int i = 0;
        int i2 = ((registerReceiver == null ? 0 : registerReceiver.getIntExtra("plugged", 0)) & 7) != 0 ? 1 : 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        if (C2972v.m18401i()) {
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
    public static synchronized float m18495b(Context context) {
        synchronized (C2948ad.class) {
            if (SystemClock.elapsedRealtime() - f19763b >= 60000 || Float.isNaN(f19764c)) {
                Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f19762a);
                if (registerReceiver != null) {
                    f19764c = registerReceiver.getIntExtra(FirebaseAnalytics.C4012b.f22928q, -1) / registerReceiver.getIntExtra("scale", -1);
                }
                f19763b = SystemClock.elapsedRealtime();
                return f19764c;
            }
            return f19764c;
        }
    }
}
