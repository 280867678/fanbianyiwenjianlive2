package com.yaoxiaowen.download.utils;

import android.util.Log;
import com.alibaba.android.arouter.utils.Consts;
import com.yaoxiaowen.download.BuildConfig;

/* loaded from: classes6.dex */
public class LogUtils {
    public static final String PREFIX = "weny ";
    private static boolean debug;

    public static void setDebug(boolean z) {
        debug = z;
    }

    @Deprecated
    public static void v(String str) {
        if (!debug) {
            return;
        }
        Log.v(getTAG(), str);
    }

    @Deprecated
    public static void v(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.v(PREFIX + str, str2);
    }

    @Deprecated
    public static void d(String str) {
        if (!debug) {
            return;
        }
        Log.d(getTAG(), str);
    }

    @Deprecated
    public static void d(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.d(PREFIX + str, str2);
    }

    public static void i(String str) {
        if (!debug) {
            return;
        }
        Log.i(getTAG(), str);
    }

    public static void i(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.i(PREFIX + str, str2);
    }

    public static void w(String str) {
        if (!debug) {
            return;
        }
        Log.w(getTAG(), str);
    }

    public static void w(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.w(PREFIX + str, str2);
    }

    public static void e(String str) {
        if (!debug) {
            return;
        }
        Log.e(getTAG(), str);
    }

    public static void e(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.e(PREFIX + str, str2);
    }

    public static void wtf(String str) {
        if (!debug) {
            return;
        }
        Log.wtf(getTAG(), str);
    }

    public static void wtf(String str, String str2) {
        if (!debug) {
            return;
        }
        Log.wtf(PREFIX + str, str2);
    }

    private static String getTAG() {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        sb.append("weny  ");
        StringBuilder sb2 = new StringBuilder();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            sb2.delete(0, sb2.length());
            sb2.append(stackTraceElement.getClassName());
            if (sb2.indexOf(BuildConfig.APPLICATION_ID) >= 0 && !sb2.toString().contains("LogUtils")) {
                sb.append(sb2.subSequence(sb2.lastIndexOf(Consts.DOT) + 1, sb2.length()));
                sb.append(" ");
                sb.append(stackTraceElement.getMethodName() + "()");
                sb.append(" " + stackTraceElement.getLineNumber() + " ");
                break;
            }
            i++;
        }
        return sb.toString();
    }
}
