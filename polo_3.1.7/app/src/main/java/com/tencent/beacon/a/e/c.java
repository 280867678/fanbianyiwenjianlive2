package com.tencent.beacon.a.e;

import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Locale;

/* compiled from: ELog.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f5980a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5981b = true;

    public static synchronized void a(boolean z) {
        synchronized (c.class) {
            Log.i("beacon", "beacon logAble: " + z);
            f5980a = z;
        }
    }

    public static synchronized void b(boolean z) {
        synchronized (c.class) {
            f5981b = z;
        }
    }

    public static boolean c() {
        return a();
    }

    public static void d(String str, Object... objArr) {
        if (c()) {
            Log.i("beacon", c(str, objArr));
        }
    }

    public static void e(String str, Object... objArr) {
        if (c()) {
            Log.w("beacon", c(str, objArr));
        }
    }

    public static synchronized boolean b() {
        boolean z;
        synchronized (c.class) {
            z = f5981b;
        }
        return z;
    }

    public static String c(String str, Object... objArr) {
        String e2 = e();
        if (str == null) {
            return e2 + "msg is null";
        } else if (objArr == null || objArr.length == 0) {
            return e2 + str;
        } else {
            return e2 + String.format(Locale.US, str, objArr);
        }
    }

    public static synchronized boolean a() {
        boolean z;
        synchronized (c.class) {
            z = f5980a;
        }
        return z;
    }

    public static void b(String str, Object... objArr) {
        if (c()) {
            Log.e("beacon", c(str, objArr));
        }
    }

    public static StackTraceElement d() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int a2 = a(stackTrace, c.class);
        if (a2 == -1 && (a2 = a(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[a2];
    }

    public static String e() {
        StackTraceElement d2;
        String str = "";
        if (!b() || (d2 = d()) == null) {
            return str;
        }
        String fileName = d2.getFileName();
        if (fileName != null) {
            str = fileName;
        }
        String methodName = d2.getMethodName();
        if (methodName.contains("$")) {
            methodName = methodName.substring(methodName.indexOf("$") + 1, methodName.lastIndexOf("$") - 2);
        }
        return "(" + str + ":" + d2.getLineNumber() + ")" + methodName + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    public static void a(String str, Object... objArr) {
        if (c()) {
            Log.d("beacon", c(str, objArr));
        }
    }

    public static void a(String str, String str2, Object... objArr) {
        if (c()) {
            Log.d("beacon", c(str + ConstantUtils.PLACEHOLDER_STR_ONE + str2, objArr));
        }
    }

    public static void a(String str, int i2, String str2, Object... objArr) {
        if (c()) {
            Log.d("beacon", c(str + " step: " + i2 + ". " + str2, objArr));
        }
    }

    public static void a(Throwable th) {
        if (th == null) {
            return;
        }
        if (c()) {
            th.printStackTrace();
        } else {
            b(th.getMessage(), new Object[0]);
        }
    }

    public static int a(StackTraceElement[] stackTraceElementArr, Class cls) {
        for (int i2 = 5; i2 < stackTraceElementArr.length; i2++) {
            String className = stackTraceElementArr[i2].getClassName();
            if ((!cls.equals(Log.class) || i2 >= stackTraceElementArr.length - 1 || !stackTraceElementArr[i2 + 1].getClassName().equals(Log.class.getName())) && className.equals(cls.getName())) {
                return i2 + 1;
            }
        }
        return -1;
    }
}
