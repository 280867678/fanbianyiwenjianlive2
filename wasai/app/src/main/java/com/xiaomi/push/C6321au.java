package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.au */
/* loaded from: classes2.dex */
class C6321au {

    /* renamed from: a */
    private static volatile boolean f24041a = false;

    /* renamed from: a */
    private static void m2636a(Class<?> cls, Context context) {
        if (!f24041a) {
            try {
                f24041a = true;
                cls.getDeclaredMethod("InitEntry", Context.class).invoke(cls, context);
            } catch (Throwable th) {
                AbstractC6188c.m3173a("mdid:load lib error " + th);
            }
        }
    }

    /* renamed from: a */
    public static boolean m2637a(Context context) {
        try {
            Class<?> a = C6749t.m417a(context, "com.bun.miitmdid.core.JLibrary");
            if (a == null) {
                return false;
            }
            m2636a(a, context);
            return true;
        } catch (Throwable th) {
            AbstractC6188c.m3173a("mdid:check error " + th);
            return false;
        }
    }
}
