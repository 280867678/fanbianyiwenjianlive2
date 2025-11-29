package com.shuyu.gsyvideoplayer.p358l;

/* renamed from: com.shuyu.gsyvideoplayer.l.a */
/* loaded from: classes.dex */
public class C6205a {

    /* renamed from: a */
    private static Class<? extends AbstractC6206b> f23131a;

    /* renamed from: a */
    public static AbstractC6206b m27001a() {
        if (f23131a == null) {
            f23131a = C6208c.class;
        }
        try {
            return f23131a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m27002b(Class<? extends AbstractC6206b> cls) {
        f23131a = cls;
    }
}
