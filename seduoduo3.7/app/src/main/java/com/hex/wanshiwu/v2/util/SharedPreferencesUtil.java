package com.hex.wanshiwu.v2.util;

import android.app.Application;
import android.content.SharedPreferences;

/* renamed from: com.hex.wanshiwu.v2.util.SharedPreferencesUtil */
/* loaded from: classes2.dex */
public class SharedPreferencesUtil {

    /* renamed from: a */
    public static SharedPreferencesUtil f32299a;

    /* renamed from: b */
    public String f32300b = "wswu718";

    /* renamed from: c */
    public SharedPreferences f32301c;

    /* renamed from: d */
    public SharedPreferences.Editor f32302d;

    /* renamed from: e */
    public Application f32303e;

    public SharedPreferencesUtil(Application application) {
        this.f32303e = application;
        m8897c();
    }

    /* renamed from: a */
    public static SharedPreferencesUtil m8905a(Application application) {
        if (f32299a == null) {
            synchronized (SharedPreferencesUtil.class) {
                if (f32299a == null) {
                    f32299a = new SharedPreferencesUtil(application);
                }
            }
        }
        return f32299a;
    }

    /* renamed from: b */
    public SharedPreferencesUtil m8898b(String str, String str2) {
        this.f32302d.putString(str, str2);
        return this;
    }

    /* renamed from: c */
    public final void m8897c() {
        this.f32301c = this.f32303e.getSharedPreferences(this.f32300b, 0);
        this.f32302d = this.f32301c.edit();
    }

    /* renamed from: b */
    public SharedPreferencesUtil m8900b(String str, int i) {
        this.f32302d.putInt(str, i);
        return this;
    }

    /* renamed from: b */
    public SharedPreferencesUtil m8899b(String str, Boolean bool) {
        this.f32302d.putBoolean(str, bool.booleanValue());
        return this;
    }

    /* renamed from: b */
    public void m8901b() {
        this.f32302d.commit();
    }

    /* renamed from: a */
    public String m8902a(String str, String str2) {
        return this.f32301c.getString(str, str2);
    }

    /* renamed from: a */
    public int m8904a(String str, int i) {
        return this.f32301c.getInt(str, i);
    }

    /* renamed from: a */
    public Boolean m8903a(String str, Boolean bool) {
        return Boolean.valueOf(this.f32301c.getBoolean(str, bool.booleanValue()));
    }

    /* renamed from: a */
    public void m8906a() {
        this.f32302d.apply();
    }
}
