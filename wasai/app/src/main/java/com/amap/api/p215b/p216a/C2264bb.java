package com.amap.api.p215b.p216a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: SPUtil.java */
/* renamed from: com.amap.api.b.a.bb */
/* loaded from: classes.dex */
public class C2264bb {

    /* renamed from: a */
    private String f11089a;

    public C2264bb(String str) {
        this.f11089a = C2364p.m13130b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    /* renamed from: a */
    public void m13491a(Context context, String str, boolean z) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(this.f11089a, 0).edit();
            edit.putBoolean(str, z);
            m13490a(edit);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m13490a(SharedPreferences.Editor editor) {
        if (editor != null) {
            if (Build.VERSION.SDK_INT >= 9) {
                editor.apply();
            } else {
                editor.commit();
            }
        }
    }

    /* renamed from: b */
    public boolean m13489b(Context context, String str, boolean z) {
        if (context == null) {
            return z;
        }
        try {
            return context.getSharedPreferences(this.f11089a, 0).getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }
}
