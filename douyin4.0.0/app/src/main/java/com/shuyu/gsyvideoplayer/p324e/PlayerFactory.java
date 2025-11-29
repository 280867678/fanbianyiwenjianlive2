package com.shuyu.gsyvideoplayer.p324e;

/* renamed from: com.shuyu.gsyvideoplayer.e.c */
/* loaded from: classes2.dex */
public class PlayerFactory {

    /* renamed from: a */
    private static Class<? extends IPlayerManager> f33737a;

    /* renamed from: a */
    public static void m5544a(Class<? extends IPlayerManager> cls) {
        f33737a = cls;
    }

    /* renamed from: a */
    public static IPlayerManager m5545a() {
        if (f33737a == null) {
            f33737a = IjkPlayerManager.class;
        }
        try {
            return (IPlayerManager) f33737a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
