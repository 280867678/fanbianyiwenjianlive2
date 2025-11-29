package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class Log {
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_ERROR = 3;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_OFF = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_WARNING = 2;
    public static int logLevel = 0;
    public static boolean logStackTraces = true;

    public static String appendThrowableMessage(String str, @Nullable Throwable th) {
        if (th == null) {
            return str;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return str;
        }
        return str + " - " + message;
    }

    /* renamed from: d */
    public static void m974d(String str, String str2) {
        int i = logLevel;
    }

    /* renamed from: e */
    public static void m972e(String str, String str2) {
        int i = logLevel;
    }

    public static int getLogLevel() {
        return logLevel;
    }

    /* renamed from: i */
    public static void m970i(String str, String str2) {
        int i = logLevel;
    }

    public static void setLogLevel(int i) {
        logLevel = i;
    }

    public static void setLogStackTraces(boolean z) {
        logStackTraces = z;
    }

    /* renamed from: w */
    public static void m968w(String str, String str2) {
        int i = logLevel;
    }

    public boolean getLogStackTraces() {
        return logStackTraces;
    }

    /* renamed from: d */
    public static void m973d(String str, String str2, @Nullable Throwable th) {
        if (!logStackTraces) {
            m974d(str, appendThrowableMessage(str2, th));
        } else {
            int i = logLevel;
        }
    }

    /* renamed from: e */
    public static void m971e(String str, String str2, @Nullable Throwable th) {
        if (!logStackTraces) {
            m972e(str, appendThrowableMessage(str2, th));
        } else {
            int i = logLevel;
        }
    }

    /* renamed from: i */
    public static void m969i(String str, String str2, @Nullable Throwable th) {
        if (!logStackTraces) {
            m970i(str, appendThrowableMessage(str2, th));
        } else {
            int i = logLevel;
        }
    }

    /* renamed from: w */
    public static void m967w(String str, String str2, @Nullable Throwable th) {
        if (!logStackTraces) {
            m968w(str, appendThrowableMessage(str2, th));
        } else {
            int i = logLevel;
        }
    }
}
