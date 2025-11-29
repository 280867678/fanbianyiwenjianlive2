package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: b  reason: collision with root package name */
    private static long f6094b;

    /* renamed from: a  reason: collision with root package name */
    private static final IntentFilter f6093a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    /* renamed from: c  reason: collision with root package name */
    private static float f6095c = Float.NaN;

    @TargetApi(20)
    public static int a(Context context) {
        boolean z;
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f6093a);
        int i = 0;
        int i2 = ((registerReceiver == null ? 0 : registerReceiver.getIntExtra("plugged", 0)) & 7) != 0 ? 1 : 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        if (v.i()) {
            z = powerManager.isInteractive();
        } else {
            z = powerManager.isScreenOn();
        }
        if (z) {
            i = 2;
        }
        return i | i2;
    }

    public static synchronized float b(Context context) {
        synchronized (e0.class) {
            if (SystemClock.elapsedRealtime() - f6094b >= 60000 || Float.isNaN(f6095c)) {
                Intent registerReceiver = context.getApplicationContext().registerReceiver(null, f6093a);
                if (registerReceiver != null) {
                    f6095c = registerReceiver.getIntExtra(FirebaseAnalytics.b.q, -1) / registerReceiver.getIntExtra("scale", -1);
                }
                f6094b = SystemClock.elapsedRealtime();
                return f6095c;
            }
            return f6095c;
        }
    }
}
