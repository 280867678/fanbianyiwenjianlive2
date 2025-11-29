package com.tencent.beacon.p023a.p028e;

import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Locale;

/* renamed from: com.tencent.beacon.a.e.c */
/* loaded from: classes2.dex */
public class ELog {

    /* renamed from: a */
    public static boolean f9888a = false;

    /* renamed from: b */
    public static boolean f9889b = true;

    /* renamed from: a */
    public static synchronized void m12907a(boolean z) {
        synchronized (ELog.class) {
            Log.i("beacon", "beacon logAble: " + z);
            f9888a = z;
        }
    }

    /* renamed from: b */
    public static synchronized void m12903b(boolean z) {
        synchronized (ELog.class) {
            f9889b = z;
        }
    }

    /* renamed from: c */
    public static boolean m12902c() {
        return m12912a();
    }

    /* renamed from: d */
    public static void m12899d(String str, Object... objArr) {
        if (m12902c()) {
            Log.i("beacon", m12901c(str, objArr));
        }
    }

    /* renamed from: e */
    public static void m12897e(String str, Object... objArr) {
        if (m12902c()) {
            Log.w("beacon", m12901c(str, objArr));
        }
    }

    /* renamed from: b */
    public static synchronized boolean m12905b() {
        boolean z;
        synchronized (ELog.class) {
            z = f9889b;
        }
        return z;
    }

    /* renamed from: c */
    public static String m12901c(String str, Object... objArr) {
        String e = m12898e();
        if (str == null) {
            return e + "msg is null";
        } else if (objArr == null || objArr.length == 0) {
            return e + str;
        } else {
            return e + String.format(Locale.US, str, objArr);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m12912a() {
        boolean z;
        synchronized (ELog.class) {
            z = f9888a;
        }
        return z;
    }

    /* renamed from: b */
    public static void m12904b(String str, Object... objArr) {
        if (m12902c()) {
            Log.e("beacon", m12901c(str, objArr));
        }
    }

    /* renamed from: d */
    public static StackTraceElement m12900d() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int a = m12906a(stackTrace, ELog.class);
        if (a == -1 && (a = m12906a(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[a];
    }

    /* renamed from: e */
    public static String m12898e() {
        StackTraceElement d;
        String str = "";
        if (!m12905b() || (d = m12900d()) == null) {
            return str;
        }
        String fileName = d.getFileName();
        if (fileName != null) {
            str = fileName;
        }
        String methodName = d.getMethodName();
        if (methodName.contains("$")) {
            methodName = methodName.substring(methodName.indexOf("$") + 1, methodName.lastIndexOf("$") - 2);
        }
        return "(" + str + ":" + d.getLineNumber() + ")" + methodName + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static void m12909a(String str, Object... objArr) {
        if (m12902c()) {
            Log.d("beacon", m12901c(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m12910a(String str, String str2, Object... objArr) {
        if (m12902c()) {
            Log.d("beacon", m12901c(str + ConstantUtils.PLACEHOLDER_STR_ONE + str2, objArr));
        }
    }

    /* renamed from: a */
    public static void m12911a(String str, int i, String str2, Object... objArr) {
        if (m12902c()) {
            Log.d("beacon", m12901c(str + " step: " + i + ". " + str2, objArr));
        }
    }

    /* renamed from: a */
    public static void m12908a(Throwable th) {
        if (th == null) {
            return;
        }
        if (m12902c()) {
            th.printStackTrace();
        } else {
            m12904b(th.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public static int m12906a(StackTraceElement[] stackTraceElementArr, Class cls) {
        for (int i = 5; i < stackTraceElementArr.length; i++) {
            String className = stackTraceElementArr[i].getClassName();
            if ((!cls.equals(Log.class) || i >= stackTraceElementArr.length - 1 || !stackTraceElementArr[i + 1].getClassName().equals(Log.class.getName())) && className.equals(cls.getName())) {
                return i + 1;
            }
        }
        return -1;
    }
}
