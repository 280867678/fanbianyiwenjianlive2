package e.s.a.e;

/* compiled from: CacheFactory.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static Class<? extends b> f11680a;

    public static void a(Class<? extends b> cls) {
        f11680a = cls;
    }

    public static b a() {
        if (f11680a == null) {
            f11680a = c.class;
        }
        try {
            return (b) f11680a.newInstance();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
