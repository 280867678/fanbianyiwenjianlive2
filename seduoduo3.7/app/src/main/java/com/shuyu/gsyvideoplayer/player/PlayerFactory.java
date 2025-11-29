package com.shuyu.gsyvideoplayer.player;

/* loaded from: classes2.dex */
public class PlayerFactory {

    /* renamed from: a */
    public static Class<? extends IPlayerManager> f32969a;

    /* renamed from: a */
    public static void m8403a(Class<? extends IPlayerManager> cls) {
        f32969a = cls;
    }

    /* renamed from: a */
    public static IPlayerManager m8404a() {
        if (f32969a == null) {
            f32969a = IjkPlayerManager.class;
        }
        try {
            return f32969a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
