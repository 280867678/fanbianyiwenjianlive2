package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

/* renamed from: com.umeng.umzid.c */
/* loaded from: classes.dex */
public class C6817c {
    /* renamed from: a */
    public static String m2791a(Context context) {
        SharedPreferences m2795a;
        if (context == null || (m2795a = C6813a.m2795a(context)) == null) {
            return null;
        }
        return m2795a.getString("aaid", null);
    }

    /* renamed from: a */
    public static String m2789a(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static void m2790a(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        String m2786b = m2786b(str);
        if (context == null || m2786b == null || TextUtils.isEmpty(m2786b) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("mac", m2786b).commit();
    }

    /* renamed from: b */
    public static String m2788b(Context context) {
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
    public static String m2786b(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m2787b(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        String m2786b = m2786b(str);
        if (context == null || m2786b == null || TextUtils.isEmpty(m2786b) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("oaid", m2786b).commit();
    }

    /* renamed from: c */
    public static String m2785c(Context context) {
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
    public static void m2784c(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("resetToken", str).commit();
    }

    /* renamed from: c */
    public static boolean m2783c(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m2786b(m2789a(str)));
    }

    /* renamed from: d */
    public static void m2782d(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("uabc", str).commit();
    }

    /* renamed from: e */
    public static void m2781e(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("aaid", str).commit();
    }

    /* renamed from: f */
    public static void m2780f(Context context, String str) {
        SharedPreferences m2795a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m2795a = C6813a.m2795a(context)) == null || (edit = m2795a.edit()) == null) {
            return;
        }
        edit.putString("zdata", str).commit();
    }
}
