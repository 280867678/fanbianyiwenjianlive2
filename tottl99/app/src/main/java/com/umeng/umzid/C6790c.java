package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

/* renamed from: com.umeng.umzid.c */
/* loaded from: classes.dex */
public class C6790c {
    /* renamed from: a */
    public static String m29526a(Context context) {
        SharedPreferences m29522a;
        if (context == null || (m29522a = C6786a.m29522a(context)) == null) {
            return null;
        }
        return m29522a.getString("aaid", null);
    }

    /* renamed from: a */
    public static String m29527a(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static void m29528a(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        String m29530b = m29530b(str);
        if (context == null || m29530b == null || TextUtils.isEmpty(m29530b) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("mac", m29530b).commit();
    }

    /* renamed from: b */
    public static String m29529b(Context context) {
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
    public static String m29530b(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m29531b(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        String m29530b = m29530b(str);
        if (context == null || m29530b == null || TextUtils.isEmpty(m29530b) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("oaid", m29530b).commit();
    }

    /* renamed from: c */
    public static String m29532c(Context context) {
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
    public static void m29533c(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("resetToken", str).commit();
    }

    /* renamed from: c */
    public static boolean m29534c(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m29530b(m29527a(str)));
    }

    /* renamed from: d */
    public static void m29535d(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        if (context == null || TextUtils.isEmpty(str) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("uabc", str).commit();
    }

    /* renamed from: e */
    public static void m29536e(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("aaid", str).commit();
    }

    /* renamed from: f */
    public static void m29537f(Context context, String str) {
        SharedPreferences m29522a;
        SharedPreferences.Editor edit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (m29522a = C6786a.m29522a(context)) == null || (edit = m29522a.edit()) == null) {
            return;
        }
        edit.putString("zdata", str).commit();
    }
}
