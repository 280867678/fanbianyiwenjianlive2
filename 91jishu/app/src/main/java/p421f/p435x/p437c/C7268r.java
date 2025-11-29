package p421f.p435x.p437c;

import p421f.p422a0.AbstractC7085b;
import p421f.p422a0.AbstractC7086c;
import p421f.p422a0.AbstractC7087d;

/* renamed from: f.x.c.r */
/* loaded from: classes2.dex */
public class C7268r {

    /* renamed from: a */
    private static final C7269s f29203a;

    /* renamed from: b */
    private static final AbstractC7085b[] f29204b;

    static {
        C7269s c7269s = null;
        try {
            c7269s = (C7269s) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c7269s == null) {
            c7269s = new C7269s();
        }
        f29203a = c7269s;
        f29204b = new AbstractC7085b[0];
    }

    /* renamed from: a */
    public static AbstractC7087d m1849a(C7258i c7258i) {
        return f29203a.m1845a(c7258i);
    }

    /* renamed from: b */
    public static AbstractC7085b m1848b(Class cls) {
        return f29203a.m1844b(cls);
    }

    /* renamed from: c */
    public static AbstractC7086c m1847c(Class cls) {
        return f29203a.m1843c(cls, "");
    }

    /* renamed from: d */
    public static String m1846d(AbstractC7263m abstractC7263m) {
        return f29203a.m1841e(abstractC7263m);
    }
}
