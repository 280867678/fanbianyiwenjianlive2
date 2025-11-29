package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

/* renamed from: com.umeng.umzid.c */
/* loaded from: classes2.dex */
public class C7159c {
    /* renamed from: a */
    public static String m2920a(Context context) {
        SharedPreferences m2924a;
        if (context == null || (m2924a = C7155a.m2924a(context)) == null) {
            return null;
        }
        return m2924a.getString("aaid", null);
    }

    /* renamed from: a */
    public static String m2918a(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static void m2919a(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        String m2915b = m2915b(str);
        if (context == null || m2915b == null || TextUtils.isEmpty(m2915b) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("mac", m2915b).commit();
    }

    /* renamed from: b */
    public static String m2917b(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod = cls.getDeclaredMethod("getMac", Context.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(cls, context);
                if (invoke != null && (invoke instanceof String)) {
                    return (String) invoke;
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: b */
    public static String m2915b(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m2916b(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        String m2915b = m2915b(str);
        if (context == null || m2915b == null || TextUtils.isEmpty(m2915b) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("oaid", m2915b).commit();
    }

    /* renamed from: c */
    public static String m2914c(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod = cls.getDeclaredMethod("getOaid", Context.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(cls, context);
                if (invoke != null && (invoke instanceof String)) {
                    return (String) invoke;
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: c */
    public static void m2913c(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("resetToken", str).commit();
    }

    /* renamed from: c */
    public static boolean m2912c(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m2915b(m2918a(str)));
    }

    /* renamed from: d */
    public static void m2911d(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("uabc", str).commit();
    }

    /* renamed from: e */
    public static void m2910e(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("aaid", str).commit();
    }

    /* renamed from: f */
    public static void m2909f(Context context, String str) {
        SharedPreferences m2924a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m2924a = C7155a.m2924a(context)) == null || (edit = m2924a.edit()) == null) {
            return;
        }
        edit.putString("zdata", str).commit();
    }
}
