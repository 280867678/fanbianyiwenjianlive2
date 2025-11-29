package p063c.p258p.p259a.p264f;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;

/* renamed from: c.p.a.f.h */
/* loaded from: classes.dex */
public class C3234h {

    /* renamed from: a */
    private static boolean f13294a = false;

    /* renamed from: b */
    private static boolean f13295b = false;

    /* renamed from: a */
    private static StackTraceElement m15812a() {
        StackTraceElement[] stackTrace;
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(C3234h.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: b */
    private static String m15811b(Object obj, Object obj2) {
        Object[] objArr = new Object[2];
        if (obj == null) {
            obj = "";
        }
        objArr[0] = obj;
        if (obj2 == null) {
            obj2 = "";
        }
        objArr[1] = obj2;
        return String.format("%s:%s", objArr);
    }

    /* renamed from: c */
    private static String m15810c(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = "-";
        }
        int i = 0;
        objArr2[0] = str;
        sb.append(String.format("[%s] ", objArr2));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(m15811b(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(",");
                }
                i = i2 + 1;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static void m15809d(String str, Throwable th, Object... objArr) {
        if (f13294a) {
            Log.e(m15803j(), m15810c(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m15808e(String str, Object... objArr) {
        if (f13294a) {
            Log.d(m15803j(), m15810c(str, objArr));
        }
    }

    /* renamed from: f */
    public static void m15807f(String str, Throwable th, Object... objArr) {
        if (f13295b) {
            Log.e(m15803j(), m15810c(str, objArr), th);
        }
    }

    /* renamed from: g */
    public static void m15806g(String str, Object... objArr) {
        if (f13295b) {
            Log.d(m15803j(), m15810c(str, objArr));
        }
    }

    /* renamed from: h */
    public static boolean m15805h() {
        return f13294a;
    }

    /* renamed from: i */
    public static void m15804i() {
        if (f13294a) {
            Log.d(m15803j(), m15810c(null, new Object[0]));
        }
    }

    /* renamed from: j */
    private static String m15803j() {
        String str;
        String str2;
        StackTraceElement m15812a = m15812a();
        if (m15812a != null) {
            String className = m15812a.getClassName();
            str2 = !TextUtils.isEmpty(className) ? className.substring(className.lastIndexOf(46) + 1) : "";
            str = m15812a.getMethodName();
        } else {
            str = "";
            str2 = str;
        }
        return "Utdid." + str2 + "." + str + "." + String.valueOf(Process.myPid()) + "." + (Thread.currentThread().getId() + "");
    }
}
