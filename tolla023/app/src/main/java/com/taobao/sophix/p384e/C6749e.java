package com.taobao.sophix.p384e;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: com.taobao.sophix.e.e */
/* loaded from: classes.dex */
public class C6749e {

    /* renamed from: a */
    private static boolean f26479a = true;

    /* renamed from: b */
    private static EnumC6750a f26480b = EnumC6750a.I;

    /* renamed from: com.taobao.sophix.e.e$a */
    /* loaded from: classes.dex */
    public enum EnumC6750a {
        V,
        D,
        I,
        W,
        E
    }

    /* renamed from: a */
    public static int m4750a(String str, String str2, Throwable th, Object... objArr) {
        if (!f26479a || !m4746b(EnumC6750a.W)) {
            return 0;
        }
        return Log.w(m4751a(str), m4748a(str2, objArr), th);
    }

    /* renamed from: a */
    public static int m4749a(String str, String str2, Object... objArr) {
        if (!f26479a || !m4746b(EnumC6750a.V)) {
            return 0;
        }
        return Log.v(m4751a(str), m4748a(str2, objArr));
    }

    /* renamed from: a */
    private static String m4752a(Object obj, Object obj2) {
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
    private static String m4751a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return "Sophix." + str;
        }
        return str;
    }

    /* renamed from: a */
    private static String m4748a(String str, Object... objArr) {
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
                sb.append(m4752a(objArr[i], objArr[i2]));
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
    public static void m4753a(EnumC6750a enumC6750a) {
        if (enumC6750a != null) {
            f26480b = enumC6750a;
            if (!f26479a) {
                return;
            }
            m4743c("LogLevel", "set", "value", enumC6750a);
        }
    }

    /* renamed from: a */
    public static void m4747a(boolean z) {
        f26479a = z;
    }

    /* renamed from: b */
    public static int m4745b(String str, String str2, Throwable th, Object... objArr) {
        if (!f26479a || !m4746b(EnumC6750a.E)) {
            return 0;
        }
        return Log.e(m4751a(str), m4748a(str2, objArr), th);
    }

    /* renamed from: b */
    public static int m4744b(String str, String str2, Object... objArr) {
        if (!f26479a || !m4746b(EnumC6750a.D)) {
            return 0;
        }
        return Log.d(m4751a(str), m4748a(str2, objArr));
    }

    /* renamed from: b */
    private static boolean m4746b(EnumC6750a enumC6750a) {
        return enumC6750a.ordinal() >= f26480b.ordinal();
    }

    /* renamed from: c */
    public static int m4743c(String str, String str2, Object... objArr) {
        if (!f26479a || !m4746b(EnumC6750a.I)) {
            return 0;
        }
        return Log.i(m4751a(str), m4748a(str2, objArr));
    }

    /* renamed from: d */
    public static int m4742d(String str, String str2, Object... objArr) {
        return m4750a(str, str2, null, objArr);
    }

    /* renamed from: e */
    public static int m4741e(String str, String str2, Object... objArr) {
        return m4745b(str, str2, null, objArr);
    }
}
