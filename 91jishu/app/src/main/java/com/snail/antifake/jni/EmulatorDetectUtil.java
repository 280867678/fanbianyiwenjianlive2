package com.snail.antifake.jni;

import android.content.Context;
import p063c.p250n.p251a.p252b.C3172a;

/* loaded from: classes.dex */
public class EmulatorDetectUtil {
    static {
        System.loadLibrary("emulator_check");
    }

    /* renamed from: a */
    public static boolean m4881a(Context context) {
        return C3172a.m14903b(context) || detect();
    }

    public static native boolean detect();
}
