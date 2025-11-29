package com.xiaomi.push;

import android.content.SharedPreferences;
import android.os.Build;

/* renamed from: com.xiaomi.push.r */
/* loaded from: classes2.dex */
public final class C6620r {
    /* renamed from: a */
    public static void m912a(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT > 8) {
            editor.apply();
        } else {
            editor.commit();
        }
    }
}
