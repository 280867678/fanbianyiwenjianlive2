package com.umeng.cconfig.p382a;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.cconfig.a.c */
/* loaded from: classes.dex */
public final class C6629c {
    /* renamed from: a */
    public static SharedPreferences m3425a(Context context) {
        if (context != null) {
            try {
                return context.getSharedPreferences("cconfig_sharedpreference", 0);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
