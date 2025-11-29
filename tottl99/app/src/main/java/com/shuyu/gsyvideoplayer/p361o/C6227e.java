package com.shuyu.gsyvideoplayer.p361o;

/* renamed from: com.shuyu.gsyvideoplayer.o.e */
/* loaded from: classes.dex */
public class C6227e {

    /* renamed from: a */
    private static Class<? extends AbstractC6224c> f23162a;

    /* renamed from: a */
    public static AbstractC6224c m27078a() {
        if (f23162a == null) {
            f23162a = C6225d.class;
        }
        try {
            return f23162a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m27079b(Class<? extends AbstractC6224c> cls) {
        f23162a = cls;
    }
}
