package com.one.tomato.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.one.tomato.mvp.base.BaseApplication;

/* compiled from: PreferencesUtil.java */
/* loaded from: classes2.dex */
public class u {
    private static Context c = BaseApplication.g();
    private static u d;
    private SharedPreferences a;
    private SharedPreferences.Editor b;

    private u(Context context) {
        this.a = context.getSharedPreferences("tomato", 0);
        this.b = this.a.edit();
        new Gson();
    }

    public static u b() {
        if (c == null) {
            c = BaseApplication.g();
        }
        if (d == null) {
            d = new u(c);
        }
        return d;
    }

    private boolean e(String str) {
        return TextUtils.isEmpty(str);
    }

    public int a(String str, int i) {
        if (!e(str)) {
            return this.a.getInt(str, i);
        }
        Log.w("PreferencesUtil", "key值为空,无法获取数据.");
        return 0;
    }

    public long c(String str) {
        return a(str, 0L);
    }

    public String d(String str) {
        return a(str, "");
    }

    public long a(String str, long j) {
        if (!e(str)) {
            return this.a.getLong(str, j);
        }
        Log.w("PreferencesUtil", "key值为空,无法获取数据.");
        return 0L;
    }

    public void b(String str, int i) {
        if (e(str)) {
            Log.w("PreferencesUtil", "key值为空,无法保存数据.");
            return;
        }
        this.b.putInt(str, i);
        this.b.commit();
    }

    public boolean a(String str) {
        return a(str, false);
    }

    public boolean a(String str, boolean z) {
        if (!e(str)) {
            return this.a.getBoolean(str, z);
        }
        Log.w("PreferencesUtil", "key值为空,无法获取数据.");
        return false;
    }

    public int b(String str) {
        return a(str, 0);
    }

    public String a(String str, String str2) {
        if (!e(str)) {
            return this.a.getString(str, str2);
        }
        Log.w("PreferencesUtil", "key值为空,无法获取数据.");
        return "";
    }

    public void b(String str, long j) {
        if (e(str)) {
            Log.w("PreferencesUtil", "key值为空,无法保存数据.");
            return;
        }
        this.b.putLong(str, j);
        this.b.commit();
    }

    public void a() {
        this.b.clear().commit();
    }

    public void b(String str, boolean z) {
        if (e(str)) {
            Log.w("PreferencesUtil", "key值为空,无法保存数据.");
            return;
        }
        this.b.putBoolean(str, z);
        this.b.commit();
    }

    public void b(String str, String str2) {
        if (e(str)) {
            Log.w("PreferencesUtil", "key值为空,无法保存数据.");
            return;
        }
        this.b.putString(str, str2);
        this.b.commit();
    }
}
