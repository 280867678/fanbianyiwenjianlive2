package com.one.cucumber.utils;

import android.annotation.SuppressLint;
import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.one.cucumber.utils.ag */
/* loaded from: classes2.dex */
public class C10624ag {

    /* renamed from: a */
    private static final int f36104a = 1;

    /* renamed from: b */
    private static final int f36105b = 2;

    /* renamed from: c */
    private static final int f36106c = 3;

    /* renamed from: d */
    private static final int f36107d = 4;

    /* renamed from: e */
    private static final int f36108e = 5;

    /* renamed from: f */
    private static boolean f36109f;

    /* renamed from: a */
    public static void m36659a(boolean z) {
        f36109f = z;
    }

    /* renamed from: a */
    public static void m36662a(Object obj) {
        m36663a(1, null, obj);
    }

    /* renamed from: a */
    public static void m36661a(String str, Object obj) {
        m36663a(1, str, obj);
    }

    /* renamed from: b */
    public static void m36658b(Object obj) {
        m36663a(2, null, obj);
    }

    /* renamed from: b */
    public static void m36657b(String str, Object obj) {
        m36663a(2, str, obj);
    }

    /* renamed from: c */
    public static void m36656c(Object obj) {
        m36663a(3, null, obj);
    }

    /* renamed from: a */
    public static void m36660a(String str, String str2) {
        m36663a(3, str, str2);
    }

    /* renamed from: d */
    public static void m36654d(Object obj) {
        m36663a(4, null, obj);
    }

    /* renamed from: c */
    public static void m36655c(String str, Object obj) {
        m36663a(4, str, obj);
    }

    /* renamed from: e */
    public static void m36652e(Object obj) {
        m36663a(5, null, obj);
    }

    /* renamed from: d */
    public static void m36653d(String str, Object obj) {
        m36663a(5, str, obj);
    }

    @SuppressLint({"LogNotTimber"})
    /* renamed from: a */
    private static void m36663a(int i, String str, Object obj) {
        if (f36109f) {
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
                sb.append(C16737c.f52579I);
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
