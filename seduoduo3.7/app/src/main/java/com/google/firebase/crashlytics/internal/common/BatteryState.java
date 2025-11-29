package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes2.dex */
public class BatteryState {

    /* renamed from: a */
    public final Float f26865a;

    /* renamed from: b */
    public final boolean f26866b;

    public BatteryState(Float f, boolean z) {
        this.f26866b = z;
        this.f26865a = f;
    }

    /* renamed from: a */
    public Float m16501a() {
        return this.f26865a;
    }

    /* renamed from: b */
    public int m16498b() {
        Float f;
        if (!this.f26866b || (f = this.f26865a) == null) {
            return 1;
        }
        return ((double) f.floatValue()) < 0.99d ? 2 : 3;
    }

    /* renamed from: a */
    public static BatteryState m16500a(Context context) {
        boolean z;
        Float f = null;
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            z = m16497b(registerReceiver);
            f = m16499a(registerReceiver);
        } else {
            z = false;
        }
        return new BatteryState(f, z);
    }

    /* renamed from: b */
    public static boolean m16497b(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: a */
    public static Float m16499a(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }
}
