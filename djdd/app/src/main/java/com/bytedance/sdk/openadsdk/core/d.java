package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.d.a;

/* compiled from: AdPreference.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static volatile d f1974a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f1975b;

    private d(Context context) {
        this.f1975b = context.getSharedPreferences("ttopenadsdk", 0);
    }

    public static d a(Context context) {
        if (f1974a == null) {
            synchronized (d.class) {
                if (f1974a == null) {
                    f1974a = new d(context);
                }
            }
        }
        return f1974a;
    }

    public String b(String str, String str2) {
        if (b.b()) {
            return a.b("ttopenadsdk", str, str2);
        }
        return this.f1975b.getString(str, str2);
    }

    public int b(String str, int i2) {
        if (b.b()) {
            return a.a("ttopenadsdk", str, i2);
        }
        return this.f1975b.getInt(str, i2);
    }

    public void a(String str, String str2) {
        if (b.b()) {
            a.a("ttopenadsdk", str, str2);
        } else {
            this.f1975b.edit().putString(str, str2).apply();
        }
    }

    public boolean b(String str, boolean z) {
        if (b.b()) {
            return a.a("ttopenadsdk", str, z);
        }
        return this.f1975b.getBoolean(str, z);
    }

    public void a(String str, int i2) {
        if (b.b()) {
            a.a("ttopenadsdk", str, Integer.valueOf(i2));
        } else {
            this.f1975b.edit().putInt(str, i2).apply();
        }
    }

    public Long b(String str, long j2) {
        long j3;
        if (b.b()) {
            j3 = a.a("ttopenadsdk", str, j2);
        } else {
            j3 = this.f1975b.getLong(str, j2);
        }
        return Long.valueOf(j3);
    }

    public void a(String str, boolean z) {
        if (b.b()) {
            a.a("ttopenadsdk", str, Boolean.valueOf(z));
        } else {
            this.f1975b.edit().putBoolean(str, z).apply();
        }
    }

    public float b(String str, float f2) {
        if (b.b()) {
            return a.a("ttopenadsdk", str, f2);
        }
        return this.f1975b.getFloat(str, f2);
    }

    public void a(String str, long j2) {
        if (b.b()) {
            a.a("ttopenadsdk", str, Long.valueOf(j2));
        } else {
            this.f1975b.edit().putLong(str, j2).apply();
        }
    }

    public void a(String str, float f2) {
        if (b.b()) {
            a.a("ttopenadsdk", str, Float.valueOf(f2));
        } else {
            this.f1975b.edit().putFloat(str, f2).apply();
        }
    }
}
