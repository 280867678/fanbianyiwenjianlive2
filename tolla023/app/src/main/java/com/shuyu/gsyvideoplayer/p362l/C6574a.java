package com.shuyu.gsyvideoplayer.p362l;

/* renamed from: com.shuyu.gsyvideoplayer.l.a */
/* loaded from: classes.dex */
public class C6574a {

    /* renamed from: a */
    private static Class<? extends AbstractC6575b> f26043a;

    /* renamed from: a */
    public static AbstractC6575b m5139a() {
        if (f26043a == null) {
            f26043a = C6577c.class;
        }
        try {
            return f26043a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m5138b(Class<? extends AbstractC6575b> cls) {
        f26043a = cls;
    }
}
