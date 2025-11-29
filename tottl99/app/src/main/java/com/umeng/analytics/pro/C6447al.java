package com.umeng.analytics.pro;

import android.util.Log;

/* renamed from: com.umeng.analytics.pro.al */
/* loaded from: classes.dex */
public class C6447al {

    /* renamed from: a */
    private static final String f23943a = "OpenId";

    /* renamed from: b */
    private static boolean f23944b = false;

    /* renamed from: a */
    private static String m28124a(Object obj, Object obj2) {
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
    public static void m28125a(String str, Object... objArr) {
        if (f23944b) {
            Log.d(f23943a, m28130e(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m28126a(boolean z) {
        Log.d(f23943a, "setDebug:" + z);
        f23944b = z;
    }

    /* renamed from: b */
    public static void m28127b(String str, Object... objArr) {
        if (f23944b) {
            Log.i(f23943a, m28130e(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m28128c(String str, Object... objArr) {
        if (f23944b) {
            Log.w(f23943a, m28130e(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m28129d(String str, Object... objArr) {
        if (f23944b) {
            Log.e(f23943a, m28130e(str, objArr));
        }
    }

    /* renamed from: e */
    private static String m28130e(String str, Object... objArr) {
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
                sb.append(m28124a(objArr[i], objArr[i2]));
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
