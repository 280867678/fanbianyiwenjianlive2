package com.shuyu.gsyvideoplayer.p295e;

/* renamed from: com.shuyu.gsyvideoplayer.e.c */
/* loaded from: classes2.dex */
public class PlayerFactory {

    /* renamed from: a */
    private static Class<? extends IPlayerManager> f30104a;

    /* renamed from: a */
    public static void m5623a(Class<? extends IPlayerManager> cls) {
        f30104a = cls;
    }

    /* renamed from: a */
    public static IPlayerManager m5624a() {
        if (f30104a == null) {
            f30104a = IjkPlayerManager.class;
        }
        try {
            return (IPlayerManager) f30104a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
