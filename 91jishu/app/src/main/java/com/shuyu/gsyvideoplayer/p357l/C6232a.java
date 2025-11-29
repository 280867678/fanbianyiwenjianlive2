package com.shuyu.gsyvideoplayer.p357l;

/* renamed from: com.shuyu.gsyvideoplayer.l.a */
/* loaded from: classes.dex */
public class C6232a {

    /* renamed from: a */
    private static Class<? extends AbstractC6233b> f25285a;

    /* renamed from: a */
    public static AbstractC6233b m5012a() {
        if (f25285a == null) {
            f25285a = C6235c.class;
        }
        try {
            return f25285a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m5011b(Class<? extends AbstractC6233b> cls) {
        f25285a = cls;
    }
}
