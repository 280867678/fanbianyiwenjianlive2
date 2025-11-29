package com.facebook.stetho.common;

import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: classes7.dex */
public class LogRedirector {
    private static volatile Logger sLogger;

    /* loaded from: classes7.dex */
    public interface Logger {
        boolean isLoggable(String str, int i);

        void log(int i, String str, String str2);
    }

    public static void setLogger(Logger logger) {
        Util.throwIfNull(logger);
        Util.throwIfNotNull(sLogger);
        sLogger = logger;
    }

    /* renamed from: e */
    public static void m1569e(String str, String str2, Throwable th) {
        m1570e(str, str2 + IOUtils.LINE_SEPARATOR_UNIX + formatThrowable(th));
    }

    /* renamed from: e */
    public static void m1570e(String str, String str2) {
        log(6, str, str2);
    }

    /* renamed from: w */
    public static void m1563w(String str, String str2, Throwable th) {
        m1564w(str, str2 + IOUtils.LINE_SEPARATOR_UNIX + formatThrowable(th));
    }

    /* renamed from: w */
    public static void m1564w(String str, String str2) {
        log(5, str, str2);
    }

    /* renamed from: i */
    public static void m1567i(String str, String str2, Throwable th) {
        m1568i(str, str2 + IOUtils.LINE_SEPARATOR_UNIX + formatThrowable(th));
    }

    /* renamed from: i */
    public static void m1568i(String str, String str2) {
        log(4, str, str2);
    }

    /* renamed from: d */
    public static void m1571d(String str, String str2, Throwable th) {
        m1572d(str, str2 + IOUtils.LINE_SEPARATOR_UNIX + formatThrowable(th));
    }

    /* renamed from: d */
    public static void m1572d(String str, String str2) {
        log(3, str, str2);
    }

    /* renamed from: v */
    public static void m1565v(String str, String str2, Throwable th) {
        m1566v(str, str2 + IOUtils.LINE_SEPARATOR_UNIX + formatThrowable(th));
    }

    /* renamed from: v */
    public static void m1566v(String str, String str2) {
        log(2, str, str2);
    }

    private static String formatThrowable(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace();
        printWriter.flush();
        return stringWriter.toString();
    }

    private static void log(int i, String str, String str2) {
        Logger logger = sLogger;
        if (logger != null) {
            logger.log(i, str, str2);
        } else {
            Log.println(i, str, str2);
        }
    }

    public static boolean isLoggable(String str, int i) {
        Logger logger = sLogger;
        if (logger != null) {
            return logger.isLoggable(str, i);
        }
        return Log.isLoggable(str, i);
    }
}
