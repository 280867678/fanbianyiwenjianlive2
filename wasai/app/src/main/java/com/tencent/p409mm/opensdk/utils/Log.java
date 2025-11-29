package com.tencent.p409mm.opensdk.utils;

/* renamed from: com.tencent.mm.opensdk.utils.Log */
/* loaded from: classes.dex */
public class Log {
    private static ILog logImpl;

    /* renamed from: d */
    public static void m5670d(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.d(str, str2);
        } else {
            iLog.m5675d(str, str2);
        }
    }

    /* renamed from: e */
    public static void m5669e(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.e(str, str2);
        } else {
            iLog.m5674e(str, str2);
        }
    }

    /* renamed from: i */
    public static void m5668i(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.i(str, str2);
        } else {
            iLog.m5673i(str, str2);
        }
    }

    public static void setLogImpl(ILog iLog) {
        logImpl = iLog;
    }

    /* renamed from: v */
    public static void m5667v(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.v(str, str2);
        } else {
            iLog.m5672v(str, str2);
        }
    }

    /* renamed from: w */
    public static void m5666w(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.w(str, str2);
        } else {
            iLog.m5671w(str, str2);
        }
    }
}
