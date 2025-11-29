package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* renamed from: com.kuaishou.weapon.p0.ʻˋ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0073 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final int f21 = 0;

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final int f22 = 1;

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final int f23 = 2;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final int f24 = 3;

    /* renamed from: ʿ  reason: contains not printable characters */
    public static final int f25 = -1;

    /* renamed from: ˆ  reason: contains not printable characters */
    public static int f26 = -1;

    /* renamed from: ˈ  reason: contains not printable characters */
    public static int f27 = 0;

    /* renamed from: ˉ  reason: contains not printable characters */
    public static final boolean f28 = true;

    /* renamed from: ˊ  reason: contains not printable characters */
    public static ThreadLocal<StringBuilder> f29 = new ThreadLocal<>();

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1478(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1479(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length < 3) {
                return;
            }
            String fileName = stackTrace[2].getFileName();
            int lineNumber = stackTrace[2].getLineNumber();
            String methodName = stackTrace[2].getMethodName();
            if (fileName.length() > 5) {
                fileName = fileName.substring(0, fileName.length() - 5);
            }
            StringBuilder sb = f29.get();
            if (sb == null) {
                sb = new StringBuilder();
                f29.set(sb);
            }
            synchronized (sb) {
                sb.setLength(0);
                sb.append("[");
                sb.append(f27);
                sb.append("][");
                sb.append(fileName);
                sb.append(':');
                sb.append(lineNumber);
                sb.append('.');
                sb.append(methodName);
                sb.append("] ");
                sb.append(str);
                f27++;
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1480(String str) {
        int i = f26;
        if (i == -1 || i == 0 || i == 1) {
            m1479(1, str);
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1481(String str, Throwable th) {
        int i = f26;
        if (i == -1 || i == 0 || i == 1) {
            m1479(1, str + "\n" + m1478(th));
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1482(String str) {
        int i = f26;
        if (i == -1 || i == 0 || i == 1 || i == 2) {
            m1479(2, str);
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1483(String str, Throwable th) {
        int i = f26;
        if (i == -1 || i == 0 || i == 1 || i == 2) {
            m1479(2, str + "\n" + m1478(th));
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static void m1484(String str) {
        int i = f26;
        if (i == -1 || i == 0) {
            m1479(0, str);
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static void m1485(String str, Throwable th) {
        int i = f26;
        if (i == -1 || i == 0) {
            m1479(0, str + "\n" + m1478(th));
        }
    }
}
