package p063c.p254o.p255a.p260f;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;

/* renamed from: c.o.a.f.h */
/* loaded from: classes.dex */
public class C3187h {

    /* renamed from: a */
    private static boolean f13233a = false;

    /* renamed from: b */
    private static boolean f13234b = false;

    /* renamed from: a */
    private static StackTraceElement m14955a() {
        StackTraceElement[] stackTrace;
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(C3187h.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: b */
    private static String m14956b(Object obj, Object obj2) {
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
    private static String m14957c(String str, Object... objArr) {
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
                sb.append(m14956b(objArr[i], objArr[i2]));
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
    public static void m14958d(String str, Throwable th, Object... objArr) {
        if (f13233a) {
            Log.e(m14964j(), m14957c(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m14959e(String str, Object... objArr) {
        if (f13233a) {
            Log.d(m14964j(), m14957c(str, objArr));
        }
    }

    /* renamed from: f */
    public static void m14960f(String str, Throwable th, Object... objArr) {
        if (f13234b) {
            Log.e(m14964j(), m14957c(str, objArr), th);
        }
    }

    /* renamed from: g */
    public static void m14961g(String str, Object... objArr) {
        if (f13234b) {
            Log.d(m14964j(), m14957c(str, objArr));
        }
    }

    /* renamed from: h */
    public static boolean m14962h() {
        return f13233a;
    }

    /* renamed from: i */
    public static void m14963i() {
        if (f13233a) {
            Log.d(m14964j(), m14957c(null, new Object[0]));
        }
    }

    /* renamed from: j */
    private static String m14964j() {
        String str;
        String str2;
        StackTraceElement m14955a = m14955a();
        if (m14955a != null) {
            String className = m14955a.getClassName();
            str2 = !TextUtils.isEmpty(className) ? className.substring(className.lastIndexOf(46) + 1) : "";
            str = m14955a.getMethodName();
        } else {
            str = "";
            str2 = str;
        }
        return "Utdid." + str2 + "." + str + "." + String.valueOf(Process.myPid()) + "." + (Thread.currentThread().getId() + "");
    }
}
