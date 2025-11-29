package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;

/* renamed from: com.amap.api.a.a.ip  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class SPUtil {

    /* renamed from: a */
    private String f10234a;

    public SPUtil(String str) {
        this.f10234a = MD5.m14931b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    /* renamed from: a */
    public void m14491a(Context context, String str, boolean z) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(this.f10234a, 0).edit();
            edit.putBoolean(str, z);
            m14490a(edit);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m14490a(SharedPreferences.Editor editor) {
        if (editor != null) {
            if (Build.VERSION.SDK_INT >= 9) {
                editor.apply();
            } else {
                editor.commit();
            }
        }
    }

    /* renamed from: b */
    public boolean m14489b(Context context, String str, boolean z) {
        if (context == null) {
            return z;
        }
        try {
            return context.getSharedPreferences(this.f10234a, 0).getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }
}
