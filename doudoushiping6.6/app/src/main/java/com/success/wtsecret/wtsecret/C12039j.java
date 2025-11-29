package com.success.wtsecret.wtsecret;

import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* renamed from: com.success.wtsecret.wtsecret.j */
/* loaded from: classes3.dex */
public class C12039j {

    /* renamed from: a */
    public static boolean f40924a = false;

    /* renamed from: b */
    private static final String f40925b = "wtsecret-域名系统";

    /* renamed from: c */
    private static final int f40926c = 1;

    /* renamed from: d */
    private static final int f40927d = 2;

    /* renamed from: e */
    private static final int f40928e = 3;

    /* renamed from: f */
    private static final int f40929f = 4;

    /* renamed from: g */
    private static final int f40930g = 5;

    /* renamed from: a */
    public static void m31562a(Object... objArr) {
        m31564a(1, null, m31557f(objArr));
    }

    /* renamed from: b */
    public static void m31561b(Object... objArr) {
        m31564a(2, null, m31557f(objArr));
    }

    /* renamed from: c */
    public static void m31560c(Object... objArr) {
        m31564a(3, null, m31557f(objArr));
    }

    /* renamed from: d */
    public static void m31559d(Object... objArr) {
        m31564a(4, null, m31557f(objArr));
    }

    /* renamed from: e */
    public static void m31558e(Object... objArr) {
        m31564a(5, null, m31557f(objArr));
    }

    /* renamed from: a */
    public static String m31563a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: f */
    private static String m31557f(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return "空数据";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                sb.append(th.getMessage());
                sb.append("\n");
                sb.append(m31563a(th));
                sb.append("\n");
            } else {
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static void m31564a(int i, String str, Object obj) {
        if (f40924a) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName + C16737c.f52603s + f40925b;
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
