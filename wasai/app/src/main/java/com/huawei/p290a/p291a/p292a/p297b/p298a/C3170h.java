package com.huawei.p290a.p291a.p292a.p297b.p298a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* renamed from: com.huawei.a.a.a.b.a.h */
/* loaded from: classes.dex */
public class C3170h {

    /* renamed from: a */
    private static SharedPreferences f15213a;

    /* renamed from: a */
    public static synchronized SharedPreferences m9503a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (C3170h.class) {
            if (f15213a == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    f15213a = context.createDeviceProtectedStorageContext().getSharedPreferences("aegis", 0);
                } else {
                    f15213a = context.getApplicationContext().getSharedPreferences("aegis", 0);
                }
            }
            sharedPreferences = f15213a;
        }
        return sharedPreferences;
    }

    /* renamed from: a */
    public static void m9502a(String str, long j, Context context) {
        m9503a(context).edit().putLong(str, j).apply();
    }

    /* renamed from: b */
    public static long m9501b(String str, long j, Context context) {
        return m9503a(context).getLong(str, j);
    }
}
