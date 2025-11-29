package com.taobao.sophix.p384e;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.taobao.sophix.e.j */
/* loaded from: classes.dex */
public class C6755j {
    /* renamed from: a */
    public static int m4724a(Context context, String str, int i) {
        return context == null ? i : context.getSharedPreferences("sp_sophix", 0).getInt(str, i);
    }

    /* renamed from: a */
    public static String m4723a(Context context, String str, String str2) {
        return context == null ? str2 : context.getSharedPreferences("sp_sophix", 0).getString(str, str2);
    }

    /* renamed from: a */
    public static void m4726a(Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.clear();
        if (edit.commit()) {
            return;
        }
        C6749e.m4742d("SharedPrefUtils", "clear fail", new Object[0]);
    }

    /* renamed from: a */
    public static void m4725a(Context context, String str) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.remove(str);
        if (edit.commit()) {
            return;
        }
        C6749e.m4742d("SharedPrefUtils", "remove fail", "key", str);
    }

    /* renamed from: a */
    public static boolean m4722a(Context context, String str, boolean z) {
        return context == null ? z : context.getSharedPreferences("sp_sophix", 0).getBoolean(str, z);
    }

    /* renamed from: b */
    public static void m4721b(Context context, String str, int i) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putInt(str, i);
        if (edit.commit()) {
            return;
        }
        C6749e.m4742d("SharedPrefUtils", "putInt fail", "key", str);
    }

    /* renamed from: b */
    public static void m4720b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putString(str, str2);
        if (edit.commit()) {
            return;
        }
        C6749e.m4742d("SharedPrefUtils", "putString fail", "key", str);
    }

    /* renamed from: b */
    public static void m4719b(Context context, String str, boolean z) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("sp_sophix", 0).edit();
        edit.putBoolean(str, z);
        if (edit.commit()) {
            return;
        }
        C6749e.m4742d("SharedPrefUtils", "putBoolean fail", "key", str);
    }
}
