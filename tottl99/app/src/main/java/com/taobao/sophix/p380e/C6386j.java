package com.taobao.sophix.p380e;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.taobao.sophix.e.j */
/* loaded from: classes.dex */
public class C6386j {
    /* renamed from: a */
    public static int m27507a(Context context, String str, int i) {
        return context == null ? i : context.getSharedPreferences("sp_sophix", 0).getInt(str, i);
    }

    /* renamed from: a */
    public static String m27508a(Context context, String str, String str2) {
        return context == null ? str2 : context.getSharedPreferences("sp_sophix", 0).getString(str, str2);
    }

    /* renamed from: a */
    public static void m27509a(Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.clear();
        if (edit.commit()) {
            return;
        }
        C6380e.m27491d("SharedPrefUtils", "clear fail", new Object[0]);
    }

    /* renamed from: a */
    public static void m27510a(Context context, String str) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.remove(str);
        if (edit.commit()) {
            return;
        }
        C6380e.m27491d("SharedPrefUtils", "remove fail", "key", str);
    }

    /* renamed from: a */
    public static boolean m27511a(Context context, String str, boolean z) {
        return context == null ? z : context.getSharedPreferences("sp_sophix", 0).getBoolean(str, z);
    }

    /* renamed from: b */
    public static void m27512b(Context context, String str, int i) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putInt(str, i);
        if (edit.commit()) {
            return;
        }
        C6380e.m27491d("SharedPrefUtils", "putInt fail", "key", str);
    }

    /* renamed from: b */
    public static void m27513b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putString(str, str2);
        if (edit.commit()) {
            return;
        }
        C6380e.m27491d("SharedPrefUtils", "putString fail", "key", str);
    }

    /* renamed from: b */
    public static void m27514b(Context context, String str, boolean z) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putBoolean(str, z);
        if (edit.commit()) {
            return;
        }
        C6380e.m27491d("SharedPrefUtils", "putBoolean fail", "key", str);
    }
}
