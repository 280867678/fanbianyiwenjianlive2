package i.c;

import i.c.i.c;
import i.c.i.m;
import i.c.j.e;

/* compiled from: MarkerFactory.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    static b f12722a;

    static {
        try {
            f12722a = a();
        } catch (Exception e2) {
            m.a("Unexpected failure while binding MarkerFactory", e2);
        } catch (NoClassDefFoundError unused) {
            f12722a = new c();
        }
    }

    private g() {
    }

    private static b a() throws NoClassDefFoundError {
        try {
            return e.c().a();
        } catch (NoSuchMethodError unused) {
            return e.SINGLETON.a();
        }
    }

    public static f b(String str) {
        return f12722a.a(str);
    }

    public static b b() {
        return f12722a;
    }

    public static f a(String str) {
        return f12722a.b(str);
    }
}
