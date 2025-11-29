package com.shuyu.gsyvideoplayer.p360o;

/* renamed from: com.shuyu.gsyvideoplayer.o.e */
/* loaded from: classes.dex */
public class C6254e {

    /* renamed from: a */
    private static Class<? extends AbstractC6251c> f25316a;

    /* renamed from: a */
    public static AbstractC6251c m4958a() {
        if (f25316a == null) {
            f25316a = C6252d.class;
        }
        try {
            return f25316a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m4957b(Class<? extends AbstractC6251c> cls) {
        f25316a = cls;
    }
}
