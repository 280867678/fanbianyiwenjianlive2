package com.huawei.updatesdk.service.p370a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;

/* renamed from: com.huawei.updatesdk.service.a.b */
/* loaded from: classes.dex */
public class C3524b {

    /* renamed from: a */
    private SharedPreferences f16495a;

    private C3524b(SharedPreferences sharedPreferences) {
        this.f16495a = sharedPreferences;
    }

    /* renamed from: a */
    public static C3524b m7591a(String str, Context context) {
        SharedPreferences sharedPreferences;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                context = context.createDeviceProtectedStorageContext();
            }
            sharedPreferences = context.getSharedPreferences(str, 0);
        } catch (Exception unused) {
            C3484a.m7777d("SharedPreferencesWrapper", "getSharedPreference error");
            sharedPreferences = null;
        }
        return new C3524b(sharedPreferences);
    }

    /* renamed from: a */
    public void m7593a(String str) {
        try {
            SharedPreferences.Editor edit = this.f16495a.edit();
            edit.remove(str);
            edit.commit();
        } catch (Exception unused) {
            C3484a.m7777d("SharedPreferencesWrapper", "remove error!!key:" + str);
        }
    }

    /* renamed from: a */
    public void m7592a(String str, long j) {
        try {
            SharedPreferences.Editor edit = this.f16495a.edit();
            edit.putLong(str, j);
            edit.commit();
        } catch (Exception e) {
            C3484a.m7780a("SharedPreferencesWrapper", "putLong error!!key:" + str, e);
        }
    }

    /* renamed from: a */
    public void m7590a(String str, String str2) {
        try {
            SharedPreferences.Editor edit = this.f16495a.edit();
            edit.putString(str, str2);
            edit.commit();
        } catch (Exception e) {
            C3484a.m7780a("SharedPreferencesWrapper", "putString error!!key:" + str, e);
        }
    }

    /* renamed from: b */
    public long m7589b(String str, long j) {
        try {
            return this.f16495a.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    /* renamed from: b */
    public String m7588b(String str, String str2) {
        try {
            return this.f16495a.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
