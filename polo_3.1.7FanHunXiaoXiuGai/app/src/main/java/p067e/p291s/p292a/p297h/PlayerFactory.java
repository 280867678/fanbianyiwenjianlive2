package p067e.p291s.p292a.p297h;

/* renamed from: e.s.a.h.c */
/* loaded from: classes.dex */
public class PlayerFactory {

    /* renamed from: a */
    public static Class<? extends IPlayerManager> f17475a;

    /* renamed from: a */
    public static void m4632a(Class<? extends IPlayerManager> cls) {
        f17475a = cls;
    }

    /* renamed from: a */
    public static IPlayerManager m4633a() {
        if (f17475a == null) {
            f17475a = IjkPlayerManager.class;
        }
        try {
            return (IPlayerManager) f17475a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
