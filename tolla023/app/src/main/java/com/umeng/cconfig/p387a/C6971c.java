package com.umeng.cconfig.p387a;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.cconfig.a.c */
/* loaded from: classes2.dex */
public final class C6971c {
    /* renamed from: a */
    public static SharedPreferences m3554a(Context context) {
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
