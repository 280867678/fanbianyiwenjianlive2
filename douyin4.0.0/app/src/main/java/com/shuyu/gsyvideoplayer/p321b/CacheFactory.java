package com.shuyu.gsyvideoplayer.p321b;

/* renamed from: com.shuyu.gsyvideoplayer.b.a */
/* loaded from: classes2.dex */
public class CacheFactory {

    /* renamed from: a */
    private static Class<? extends ICacheManager> f33666a;

    /* renamed from: a */
    public static void m5646a(Class<? extends ICacheManager> cls) {
        f33666a = cls;
    }

    /* renamed from: a */
    public static ICacheManager m5647a() {
        if (f33666a == null) {
            f33666a = ProxyCacheManager.class;
        }
        try {
            return (ICacheManager) f33666a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
