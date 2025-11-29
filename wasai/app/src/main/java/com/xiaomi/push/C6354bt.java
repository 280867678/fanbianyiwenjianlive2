package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.xiaomi.push.bt */
/* loaded from: classes2.dex */
public class C6354bt {

    /* renamed from: a */
    private static volatile C6354bt f24111a;

    /* renamed from: a */
    private Context f24112a;

    private C6354bt(Context context) {
        this.f24112a = context;
    }

    /* renamed from: a */
    public static C6354bt m2496a(Context context) {
        if (f24111a == null) {
            synchronized (C6354bt.class) {
                if (f24111a == null) {
                    f24111a = new C6354bt(context);
                }
            }
        }
        return f24111a;
    }

    /* renamed from: a */
    public synchronized long m2495a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f24112a.getSharedPreferences(str, 4).getLong(str2, j);
    }

    /* renamed from: a */
    public synchronized String m2493a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f24112a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a */
    public synchronized void m2494a(String str, String str2, long j) {
        SharedPreferences.Editor edit = this.f24112a.getSharedPreferences(str, 4).edit();
        edit.putLong(str2, j);
        edit.commit();
    }

    /* renamed from: a */
    public synchronized void m2492a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f24112a.getSharedPreferences(str, 4).edit();
        edit.putString(str2, str3);
        edit.commit();
    }
}
