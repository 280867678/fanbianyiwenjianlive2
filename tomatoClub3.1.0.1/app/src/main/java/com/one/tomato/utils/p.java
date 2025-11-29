package com.one.tomato.utils;

import android.util.Log;

/* compiled from: LogUtil.java */
/* loaded from: classes2.dex */
public class p {
    private static boolean a = false;

    public static void a(boolean z) {
        a = z;
    }

    public static void b(Object obj) {
        a(5, null, obj);
    }

    public static void c(Object obj) {
        a(3, null, obj);
    }

    public static void a(Object obj) {
        a(2, null, obj);
    }

    public static void b(String str, Object obj) {
        a(5, str, obj);
    }

    public static void a(String str, Object obj) {
        a(2, str, obj);
    }

    public static void a(String str, String str2) {
        a(3, str, str2);
    }

    private static void a(int i, String str, Object obj) {
        if (a) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb = new StringBuilder();
            String obj2 = obj == null ? "Log with null Object" : obj.toString();
            if (obj2 != null) {
                sb.append("(");
                sb.append(fileName);
                sb.append(":");
                sb.append(lineNumber);
                sb.append(")  #");
                sb.append(str2);
                sb.append("\n");
                sb.append(obj2);
                sb.append("\n");
                sb.append("===============================================================================");
            }
            String sb2 = sb.toString();
            if (i == 1) {
                Log.v(str, sb2);
            } else if (i == 2) {
                Log.d(str, sb2);
            } else if (i == 3) {
                Log.i(str, sb2);
            } else if (i == 4) {
                Log.w(str, sb2);
            } else if (i == 5) {
                Log.e(str, sb2);
            }
        }
    }
}
