package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.push.z */
/* loaded from: classes3.dex */
class C17237z {

    /* renamed from: a */
    private static volatile boolean f54851a;

    /* renamed from: a */
    private static void m19045a(Class<?> cls, Context context) {
        if (!f54851a) {
            try {
                f54851a = true;
                cls.getDeclaredMethod("InitEntry", Context.class).invoke(cls, context);
            } catch (Throwable th) {
                AbstractC16662c.m22023a("mdid:load lib error " + th);
            }
        }
    }

    /* renamed from: a */
    public static boolean m19046a(Context context) {
        try {
            Class<?> a = C17076je.m19647a(context, "com.bun.miitmdid.core.JLibrary");
            if (a == null) {
                return false;
            }
            m19045a(a, context);
            return true;
        } catch (Throwable th) {
            AbstractC16662c.m22023a("mdid:check error " + th);
            return false;
        }
    }
}
