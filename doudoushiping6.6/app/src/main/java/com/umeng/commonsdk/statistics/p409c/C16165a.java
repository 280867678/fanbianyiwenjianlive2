package com.umeng.commonsdk.statistics.p409c;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.commonsdk.statistics.c.a */
/* loaded from: classes3.dex */
public class C16165a {

    /* renamed from: a */
    private static final String f50291a = "umeng_general_config";

    private C16165a() {
    }

    /* renamed from: a */
    public static SharedPreferences m23796a(Context context, String str) {
        if (context != null) {
            return context.getSharedPreferences(str, 0);
        }
        return null;
    }

    /* renamed from: a */
    public static SharedPreferences m23797a(Context context) {
        if (context != null) {
            return context.getSharedPreferences(f50291a, 0);
        }
        return null;
    }
}
