package p067e.p291s.p292a.p294e;

/* renamed from: e.s.a.e.a */
/* loaded from: classes.dex */
public class CacheFactory {

    /* renamed from: a */
    public static Class<? extends ICacheManager> f17450a;

    /* renamed from: a */
    public static void m4683a(Class<? extends ICacheManager> cls) {
        f17450a = cls;
    }

    /* renamed from: a */
    public static ICacheManager m4684a() {
        if (f17450a == null) {
            f17450a = ProxyCacheManager.class;
        }
        try {
            return (ICacheManager) f17450a.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
