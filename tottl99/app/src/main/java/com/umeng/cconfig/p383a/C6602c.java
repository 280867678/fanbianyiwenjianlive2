package com.umeng.cconfig.p383a;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.cconfig.a.c */
/* loaded from: classes.dex */
public final class C6602c {
    /* renamed from: a */
    public static SharedPreferences m28839a(Context context) {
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
