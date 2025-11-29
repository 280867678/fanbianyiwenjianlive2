package e.s.a.h;

/* compiled from: PlayerFactory.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static Class<? extends a> f11705a;

    public static void a(Class<? extends a> cls) {
        f11705a = cls;
    }

    public static a a() {
        if (f11705a == null) {
            f11705a = b.class;
        }
        try {
            return (a) f11705a.newInstance();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
