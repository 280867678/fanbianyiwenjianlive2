package com.taobao.sophix.p379e;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: com.taobao.sophix.e.e */
/* loaded from: classes.dex */
public class C6407e {

    /* renamed from: a */
    private static boolean f25721a = true;

    /* renamed from: b */
    private static EnumC6408a f25722b = EnumC6408a.I;

    /* renamed from: com.taobao.sophix.e.e$a */
    /* loaded from: classes.dex */
    public enum EnumC6408a {
        V,
        D,
        I,
        W,
        E
    }

    /* renamed from: a */
    public static int m4621a(String str, String str2, Throwable th, Object... objArr) {
        if (!f25721a || !m4617b(EnumC6408a.W)) {
            return 0;
        }
        return Log.w(m4622a(str), m4619a(str2, objArr), th);
    }

    /* renamed from: a */
    public static int m4620a(String str, String str2, Object... objArr) {
        if (!f25721a || !m4617b(EnumC6408a.V)) {
            return 0;
        }
        return Log.v(m4622a(str), m4619a(str2, objArr));
    }

    /* renamed from: a */
    private static String m4623a(Object obj, Object obj2) {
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
    private static String m4622a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return "Sophix." + str;
        }
        return str;
    }

    /* renamed from: a */
    private static String m4619a(String str, Object... objArr) {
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
                sb.append(m4623a(objArr[i], objArr[i2]));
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
    public static void m4624a(EnumC6408a enumC6408a) {
        if (enumC6408a != null) {
            f25722b = enumC6408a;
            if (!f25721a) {
                return;
            }
            m4614c("LogLevel", "set", "value", enumC6408a);
        }
    }

    /* renamed from: a */
    public static void m4618a(boolean z) {
        f25721a = z;
    }

    /* renamed from: b */
    public static int m4616b(String str, String str2, Throwable th, Object... objArr) {
        if (!f25721a || !m4617b(EnumC6408a.E)) {
            return 0;
        }
        return Log.e(m4622a(str), m4619a(str2, objArr), th);
    }

    /* renamed from: b */
    public static int m4615b(String str, String str2, Object... objArr) {
        if (!f25721a || !m4617b(EnumC6408a.D)) {
            return 0;
        }
        return Log.d(m4622a(str), m4619a(str2, objArr));
    }

    /* renamed from: b */
    private static boolean m4617b(EnumC6408a enumC6408a) {
        return enumC6408a.ordinal() >= f25722b.ordinal();
    }

    /* renamed from: c */
    public static int m4614c(String str, String str2, Object... objArr) {
        if (!f25721a || !m4617b(EnumC6408a.I)) {
            return 0;
        }
        return Log.i(m4622a(str), m4619a(str2, objArr));
    }

    /* renamed from: d */
    public static int m4613d(String str, String str2, Object... objArr) {
        return m4621a(str, str2, null, objArr);
    }

    /* renamed from: e */
    public static int m4612e(String str, String str2, Object... objArr) {
        return m4616b(str, str2, null, objArr);
    }
}
