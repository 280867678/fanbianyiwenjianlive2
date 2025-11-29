package com.tencent.rtmp.sharp.jni;

import android.content.Context;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;

/* loaded from: classes5.dex */
public class QLog {
    public static final int CLR = 2;
    public static final int DEV = 4;
    public static final String ERR_KEY = "qq_error|";
    public static final int LOG_ITEM_MAX_CACHE_SIZE = 50;
    public static final String TAG_REPORTLEVEL_COLORUSER = "W";
    public static final String TAG_REPORTLEVEL_DEVELOPER = "D";
    public static final String TAG_REPORTLEVEL_USER = "E";
    public static final int USR = 1;
    public static String sBuildNumber = "";

    public static void dumpCacheToFile() {
    }

    public static String getReportLevel(int i) {
        return i != 1 ? i != 2 ? i != 4 ? "E" : TAG_REPORTLEVEL_DEVELOPER : "W" : "E";
    }

    public static void init(Context context) {
    }

    public static boolean isColorLevel() {
        return true;
    }

    public static boolean isDevelopLevel() {
        return true;
    }

    /* renamed from: p */
    public static void m27357p(String str, String str2) {
    }

    public static String getStackTraceString(Throwable th) {
        return Log.getStackTraceString(th);
    }

    /* renamed from: e */
    public static void m27361e(String str, int i, String str2) {
        TXCLog.m29916e(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: e */
    public static void m27360e(String str, int i, String str2, Throwable th) {
        m27361e(str, i, str2);
    }

    /* renamed from: w */
    public static void m27356w(String str, int i, String str2) {
        TXCLog.m29913w(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: w */
    public static void m27355w(String str, int i, String str2, Throwable th) {
        TXCLog.m29913w(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: i */
    public static void m27359i(String str, int i, String str2) {
        TXCLog.m29915i(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: i */
    public static void m27358i(String str, int i, String str2, Throwable th) {
        TXCLog.m29915i(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: d */
    public static void m27363d(String str, int i, String str2) {
        TXCLog.m29917d(str, "[" + getReportLevel(i) + "]" + str2);
    }

    /* renamed from: d */
    public static void m27362d(String str, int i, String str2, Throwable th) {
        TXCLog.m29917d(str, "[" + getReportLevel(i) + "]" + str2);
    }
}
