package com.p232b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: SPUtil.java */
/* renamed from: com.b.ai */
/* loaded from: classes.dex */
public final class C2525ai {

    /* renamed from: a */
    private String f12440a;

    public C2525ai(String str) {
        this.f12440a = C2647dk.m11768b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    /* renamed from: a */
    public final void m12527a(Context context, String str, boolean z) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(this.f12440a, 0).edit();
            edit.putBoolean(str, z);
            if (edit == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 9) {
                edit.apply();
            } else {
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final boolean m12528a(Context context, String str) {
        if (context == null) {
            return true;
        }
        try {
            return context.getSharedPreferences(this.f12440a, 0).getBoolean(str, true);
        } catch (Throwable unused) {
            return true;
        }
    }
}
