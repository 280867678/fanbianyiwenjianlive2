package com.huawei.hms.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* compiled from: PushPreferences.java */
/* renamed from: com.huawei.hms.push.g */
/* loaded from: classes.dex */
public class C3428g {

    /* renamed from: a */
    protected SharedPreferences f16172a;

    public C3428g(Context context, String str) {
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    if (createDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putBoolean(str, true);
                        edit.commit();
                    }
                }
                context = createDeviceProtectedStorageContext;
            }
            this.f16172a = context.getSharedPreferences(str, 0);
            return;
        }
        throw new NullPointerException("context is null!");
    }

    /* renamed from: a */
    public boolean m8176a(String str) {
        SharedPreferences sharedPreferences = this.f16172a;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    /* renamed from: b */
    public String m8173b(String str) {
        SharedPreferences sharedPreferences = this.f16172a;
        return sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
    }

    /* renamed from: a */
    public boolean m8174a(String str, String str2) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = this.f16172a;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return false;
        }
        return edit.putString(str, str2).commit();
    }

    /* renamed from: a */
    public void m8175a(String str, Long l) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = this.f16172a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null) {
            edit.putLong(str, l.longValue()).commit();
        }
    }

    /* renamed from: c */
    public boolean m8172c(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = this.f16172a;
        if (sharedPreferences == null || !sharedPreferences.contains(str) || (edit = this.f16172a.edit()) == null) {
            return false;
        }
        return edit.remove(str).commit();
    }
}
