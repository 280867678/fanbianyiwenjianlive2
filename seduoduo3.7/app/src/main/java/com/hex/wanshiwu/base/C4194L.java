package com.hex.wanshiwu.base;

import android.content.Context;
import android.util.Log;

/* renamed from: com.hex.wanshiwu.base.L */
/* loaded from: classes2.dex */
public class C4194L {

    /* renamed from: a */
    public static boolean f28557a;

    /* renamed from: a */
    public static void m14955a(Context context) {
        f28557a = m14953b(context);
    }

    /* renamed from: b */
    public static boolean m14953b(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m14954a(String str) {
        if (f28557a) {
            Log.d("qiancenglanglog", str);
        }
    }

    /* renamed from: b */
    public static void m14952b(String str) {
        if (f28557a) {
            Log.e("qiancenglanglog", str);
        }
    }
}
