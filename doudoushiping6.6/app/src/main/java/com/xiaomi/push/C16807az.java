package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.xiaomi.push.az */
/* loaded from: classes3.dex */
public class C16807az {

    /* renamed from: a */
    private static volatile C16807az f52772a;

    /* renamed from: b */
    private Context f52773b;

    private C16807az(Context context) {
        this.f52773b = context;
    }

    /* renamed from: a */
    public static C16807az m21329a(Context context) {
        if (f52772a == null) {
            synchronized (C16807az.class) {
                if (f52772a == null) {
                    f52772a = new C16807az(context);
                }
            }
        }
        return f52772a;
    }

    /* renamed from: a */
    public synchronized void m21328a(String str, String str2, long j) {
        SharedPreferences.Editor edit = this.f52773b.getSharedPreferences(str, 4).edit();
        edit.putLong(str2, j);
        edit.commit();
    }

    /* renamed from: a */
    public synchronized void m21327a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f52773b.getSharedPreferences(str, 4).edit();
        edit.putString(str2, str3);
        edit.commit();
    }

    /* renamed from: b */
    public synchronized long m21326b(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f52773b.getSharedPreferences(str, 4).getLong(str2, j);
    }

    /* renamed from: b */
    public synchronized String m21325b(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f52773b.getSharedPreferences(str, 4).getString(str2, str3);
    }
}
