package com.snail.antifake.jni;

import android.content.Context;
import p063c.p254o.p255a.p256b.C3201a;

/* loaded from: classes.dex */
public class EmulatorDetectUtil {
    static {
        System.loadLibrary("emulator_check");
    }

    /* renamed from: a */
    public static boolean m5008a(Context context) {
        return C3201a.m15890b(context) || detect();
    }

    public static native boolean detect();
}
