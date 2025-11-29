package com.swift.sandhook.xposedcompat.utils;

import android.util.Log;
import com.swift.sandhook.HookLog;
import java.lang.reflect.Member;

/* loaded from: classes2.dex */
public class DexLog {
    public static boolean DEBUG = HookLog.DEBUG;
    public static final String TAG = "SandXposed";

    /* renamed from: d */
    public static int m8329d(String str) {
        return Log.d(TAG, str);
    }

    /* renamed from: e */
    public static int m8328e(String str) {
        return Log.e(TAG, str);
    }

    /* renamed from: i */
    public static int m8326i(String str) {
        return Log.i(TAG, str);
    }

    public static void printCallOriginError(Member member) {
        if (member != null) {
            Log.e(TAG, "method <" + member.toString() + "> call origin error!");
        }
    }

    public static void printMethodHookIn(Member member) {
        if (DEBUG && member != null) {
            Log.d(TAG, "method <" + member.toString() + "> hook in");
        }
    }

    /* renamed from: v */
    public static int m8325v(String str) {
        return Log.v(TAG, str);
    }

    /* renamed from: w */
    public static int m8324w(String str) {
        return Log.w(TAG, str);
    }

    /* renamed from: e */
    public static int m8327e(String str, Throwable th) {
        return Log.e(TAG, str, th);
    }
}
