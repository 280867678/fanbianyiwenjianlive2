package com.shuyu.gsyvideoplayer.p365o;

/* renamed from: com.shuyu.gsyvideoplayer.o.e */
/* loaded from: classes.dex */
public class C6596e {

    /* renamed from: a */
    private static Class<? extends AbstractC6593c> f26074a;

    /* renamed from: a */
    public static AbstractC6593c m5085a() {
        if (f26074a == null) {
            f26074a = C6594d.class;
        }
        try {
            return f26074a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m5084b(Class<? extends AbstractC6593c> cls) {
        f26074a = cls;
    }
}
