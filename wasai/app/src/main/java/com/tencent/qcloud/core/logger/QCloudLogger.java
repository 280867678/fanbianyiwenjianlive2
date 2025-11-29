package com.tencent.qcloud.core.logger;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public final class QCloudLogger {
    private static final int DEBUG = 3;
    private static final int ERROR = 6;
    private static final int INFO = 4;
    private static final int VERBOSE = 2;
    private static final int WARN = 5;
    private static RecordLog recordLog;

    public static void setUp(Context context) {
        if (context != null) {
            recordLog = RecordLog.getInstance(context, "cloud");
        }
    }

    private QCloudLogger() {
    }

    /* renamed from: v */
    public static int m5418v(String str, String str2, Object... objArr) {
        if (!isLoggable(str, 2)) {
            return 0;
        }
        try {
            return Log.v(str, objArr.length > 0 ? String.format(str2, objArr) : str2);
        } catch (Exception e) {
            return Log.v(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: v */
    public static int m5417v(String str, Throwable th, String str2, Object... objArr) {
        if (!isLoggable(str, 2)) {
            return 0;
        }
        try {
            return Log.v(str, objArr.length > 0 ? String.format(str2, objArr) : str2, th);
        } catch (Exception e) {
            return Log.v(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: d */
    public static int m5424d(String str, String str2, Object... objArr) {
        if (!isLoggable(str, 3)) {
            return 0;
        }
        try {
            return Log.d(str, objArr.length > 0 ? String.format(str2, objArr) : str2);
        } catch (Exception e) {
            return Log.d(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: d */
    public static int m5423d(String str, Throwable th, String str2, Object... objArr) {
        if (!isLoggable(str, 3)) {
            return 0;
        }
        try {
            return Log.d(str, objArr.length > 0 ? String.format(str2, objArr) : str2, th);
        } catch (Exception e) {
            return Log.d(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: i */
    public static int m5420i(String str, String str2, Object... objArr) {
        if (!isLoggable(str, 4)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int i = Log.i(str, format);
            flush(str, RecordLevel.INFO, format, null);
            return i;
        } catch (Exception e) {
            return Log.i(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: i */
    public static int m5419i(String str, Throwable th, String str2, Object... objArr) {
        if (!isLoggable(str, 4)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int i = Log.i(str, format, th);
            flush(str, RecordLevel.INFO, format, th);
            return i;
        } catch (Exception e) {
            return Log.i(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: w */
    public static int m5416w(String str, String str2, Object... objArr) {
        if (!isLoggable(str, 5)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int w = Log.w(str, format);
            flush(str, RecordLevel.INFO, format, null);
            return w;
        } catch (Exception e) {
            return Log.w(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: w */
    public static int m5415w(String str, Throwable th, String str2, Object... objArr) {
        if (!isLoggable(str, 5)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int w = Log.w(str, format, th);
            flush(str, RecordLevel.INFO, format, th);
            return w;
        } catch (Exception e) {
            return Log.w(str, str2 + ": !!!! Log format exception: ", e);
        }
    }

    /* renamed from: e */
    public static int m5422e(String str, String str2, Object... objArr) {
        if (!isLoggable(str, 6)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int e = Log.e(str, format);
            flush(str, RecordLevel.INFO, format, null);
            return e;
        } catch (Exception e2) {
            return Log.e(str, str2 + ": !!!! Log format exception: ", e2);
        }
    }

    /* renamed from: e */
    public static int m5421e(String str, Throwable th, String str2, Object... objArr) {
        if (!isLoggable(str, 6)) {
            return 0;
        }
        try {
            String format = objArr.length > 0 ? String.format(str2, objArr) : str2;
            int e = Log.e(str, format, th);
            flush(str, RecordLevel.INFO, format, th);
            return e;
        } catch (Exception e2) {
            return Log.e(str, str2 + ": !!!! Log format exception: ", e2);
        }
    }

    public static boolean isTagLoggable(String str) {
        return isLoggable(str, 3);
    }

    private static boolean isLoggable(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() >= 23) {
            return false;
        }
        return Log.isLoggable(str, i);
    }

    private static void flush(String str, RecordLevel recordLevel, String str2, Throwable th) {
        RecordLog recordLog2;
        if (recordLevel.ordinal() >= RecordLevel.INFO.ordinal() && (recordLog2 = recordLog) != null) {
            recordLog2.appendRecord(str, recordLevel, str2, th);
        }
    }
}
