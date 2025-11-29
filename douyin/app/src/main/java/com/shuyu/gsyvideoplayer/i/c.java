package com.shuyu.gsyvideoplayer.i;

/* compiled from: PlayerFactory.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static Class<? extends a> f9473a;

    public static void a(Class<? extends a> cls) {
        f9473a = cls;
    }

    public static a a() {
        if (f9473a == null) {
            f9473a = b.class;
        }
        try {
            return (a) f9473a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
