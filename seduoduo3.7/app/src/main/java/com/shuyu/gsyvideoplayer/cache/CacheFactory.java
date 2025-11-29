package com.shuyu.gsyvideoplayer.cache;

/* loaded from: classes2.dex */
public class CacheFactory {

    /* renamed from: a */
    public static Class<? extends ICacheManager> f32939a;

    /* renamed from: a */
    public static ICacheManager m8433a() {
        if (f32939a == null) {
            f32939a = ProxyCacheManager.class;
        }
        try {
            return f32939a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
