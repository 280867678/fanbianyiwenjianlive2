package com.huawei.hms.p321f;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* renamed from: com.huawei.hms.f.p */
/* loaded from: classes.dex */
public class PushPreferences {

    /* renamed from: a */
    protected SharedPreferences f15646a;

    public PushPreferences(Context context, String str) {
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    if (createDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putBoolean(str, true);
                        edit.apply();
                    }
                }
                context = createDeviceProtectedStorageContext;
            }
            this.f15646a = context.getSharedPreferences(str, 0);
            return;
        }
        throw new NullPointerException("context is null!");
    }

    /* renamed from: a */
    public boolean m8970a(String str) {
        SharedPreferences sharedPreferences = this.f15646a;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    /* renamed from: b */
    public String m8967b(String str) {
        SharedPreferences sharedPreferences = this.f15646a;
        return sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
    }

    /* renamed from: a */
    public boolean m8968a(String str, String str2) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = this.f15646a;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return false;
        }
        return edit.putString(str, str2).commit();
    }

    /* renamed from: a */
    public void m8969a(String str, Long l) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = this.f15646a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null) {
            edit.putLong(str, l.longValue()).commit();
        }
    }

    /* renamed from: c */
    public boolean m8966c(String str) {
        SharedPreferences sharedPreferences = this.f15646a;
        return sharedPreferences != null && sharedPreferences.contains(str);
    }
}
