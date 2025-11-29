package com.shuyu.gsyvideoplayer.p292b;

/* renamed from: com.shuyu.gsyvideoplayer.b.a */
/* loaded from: classes2.dex */
public class CacheFactory {

    /* renamed from: a */
    private static Class<? extends ICacheManager> f30033a;

    /* renamed from: a */
    public static void m5725a(Class<? extends ICacheManager> cls) {
        f30033a = cls;
    }

    /* renamed from: a */
    public static ICacheManager m5726a() {
        if (f30033a == null) {
            f30033a = ProxyCacheManager.class;
        }
        try {
            return (ICacheManager) f30033a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
