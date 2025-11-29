package com.shuyu.gsyvideoplayer.f;

/* compiled from: CacheFactory.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Class<? extends b> f9457a;

    public static void a(Class<? extends b> cls) {
        f9457a = cls;
    }

    public static b a() {
        if (f9457a == null) {
            f9457a = c.class;
        }
        try {
            return (b) f9457a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
