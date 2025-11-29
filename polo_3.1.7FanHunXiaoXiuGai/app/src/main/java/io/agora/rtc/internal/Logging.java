package io.agora.rtc.internal;

import android.util.Log;

/* loaded from: classes2.dex */
public class Logging {
    public static final int AGORA_LOG_DEBUG = 2048;
    public static final int AGORA_LOG_ERROR = 4;
    public static final int AGORA_LOG_INFO = 1;
    public static final int AGORA_LOG_WARN = 2;

    /* renamed from: d */
    public static void m134d(String str) {
        RtcEngineImpl.nativeLog(2048, str);
    }

    /* renamed from: e */
    public static void m132e(String str) {
        RtcEngineImpl.nativeLog(4, str);
    }

    /* renamed from: i */
    public static void m129i(String str) {
        RtcEngineImpl.nativeLog(1, str);
    }

    public static void log(int i, String str, String str2) {
        RtcEngineImpl.nativeLog(i, "[" + str + "] " + str2);
    }

    /* renamed from: w */
    public static void m127w(String str) {
        RtcEngineImpl.nativeLog(2, str);
    }

    /* renamed from: d */
    public static void m133d(String str, String str2) {
        log(2048, str, str2);
    }

    /* renamed from: e */
    public static void m131e(String str, String str2) {
        log(4, str, str2);
    }

    /* renamed from: i */
    public static void m128i(String str, String str2) {
        log(1, str, str2);
    }

    /* renamed from: w */
    public static void m126w(String str, String str2) {
        log(2, str, str2);
    }

    /* renamed from: e */
    public static void m130e(String str, String str2, Throwable th) {
        log(4, str, str2);
        log(4, str, th.toString());
        log(4, str, Log.getStackTraceString(th));
    }
}
