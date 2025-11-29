package com.umeng.analytics.pro;

import android.util.Log;

/* renamed from: com.umeng.analytics.pro.al */
/* loaded from: classes2.dex */
public class C6816al {

    /* renamed from: a */
    private static final String f26862a = "OpenId";

    /* renamed from: b */
    private static boolean f26863b = false;

    /* renamed from: a */
    private static String m4127a(Object obj, Object obj2) {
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

    /* renamed from: a */
    public static void m4126a(String str, Object... objArr) {
        if (f26863b) {
            Log.d(f26862a, m4121e(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m4125a(boolean z) {
        Log.d(f26862a, "setDebug:" + z);
        f26863b = z;
    }

    /* renamed from: b */
    public static void m4124b(String str, Object... objArr) {
        if (f26863b) {
            Log.i(f26862a, m4121e(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m4123c(String str, Object... objArr) {
        if (f26863b) {
            Log.w(f26862a, m4121e(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m4122d(String str, Object... objArr) {
        if (f26863b) {
            Log.e(f26862a, m4121e(str, objArr));
        }
    }

    /* renamed from: e */
    private static String m4121e(String str, Object... objArr) {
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
                sb.append(m4127a(objArr[i], objArr[i2]));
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
}
