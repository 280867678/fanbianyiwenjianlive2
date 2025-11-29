package com.taobao.sophix.p380e;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: com.taobao.sophix.e.e */
/* loaded from: classes.dex */
public class C6380e {

    /* renamed from: a */
    private static boolean f23564a = true;

    /* renamed from: b */
    private static EnumC6381a f23565b = EnumC6381a.I;

    /* renamed from: com.taobao.sophix.e.e$a */
    /* loaded from: classes.dex */
    public enum EnumC6381a {
        V,
        D,
        I,
        W,
        E
    }

    /* renamed from: a */
    public static int m27480a(String str, String str2, Throwable th, Object... objArr) {
        if (!f23564a || !m27489b(EnumC6381a.W)) {
            return 0;
        }
        return Log.w(m27483a(str), m27484a(str2, objArr), th);
    }

    /* renamed from: a */
    public static int m27481a(String str, String str2, Object... objArr) {
        if (!f23564a || !m27489b(EnumC6381a.V)) {
            return 0;
        }
        return Log.v(m27483a(str), m27484a(str2, objArr));
    }

    /* renamed from: a */
    private static String m27482a(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(": ");
        if (obj2 == null) {
            obj2 = "";
        }
        sb.append(obj2);
        return sb.toString();
    }

    /* renamed from: a */
    private static String m27483a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return "Sophix." + str;
        }
        return str;
    }

    /* renamed from: a */
    private static String m27484a(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        if (objArr != null) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(" ");
                sb.append(m27482a(objArr[i], objArr[i2]));
                i = i2 + 1;
            }
            if (i == objArr.length - 1) {
                sb.append(" ");
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m27485a(EnumC6381a enumC6381a) {
        if (enumC6381a != null) {
            f23565b = enumC6381a;
            if (!f23564a) {
                return;
            }
            m27490c("LogLevel", "set", "value", enumC6381a);
        }
    }

    /* renamed from: a */
    public static void m27486a(boolean z) {
        f23564a = z;
    }

    /* renamed from: b */
    public static int m27487b(String str, String str2, Throwable th, Object... objArr) {
        if (!f23564a || !m27489b(EnumC6381a.E)) {
            return 0;
        }
        return Log.e(m27483a(str), m27484a(str2, objArr), th);
    }

    /* renamed from: b */
    public static int m27488b(String str, String str2, Object... objArr) {
        if (!f23564a || !m27489b(EnumC6381a.D)) {
            return 0;
        }
        return Log.d(m27483a(str), m27484a(str2, objArr));
    }

    /* renamed from: b */
    private static boolean m27489b(EnumC6381a enumC6381a) {
        return enumC6381a.ordinal() >= f23565b.ordinal();
    }

    /* renamed from: c */
    public static int m27490c(String str, String str2, Object... objArr) {
        if (!f23564a || !m27489b(EnumC6381a.I)) {
            return 0;
        }
        return Log.i(m27483a(str), m27484a(str2, objArr));
    }

    /* renamed from: d */
    public static int m27491d(String str, String str2, Object... objArr) {
        return m27480a(str, str2, null, objArr);
    }

    /* renamed from: e */
    public static int m27492e(String str, String str2, Object... objArr) {
        return m27487b(str, str2, null, objArr);
    }
}
