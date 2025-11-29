package p426f.p440x.p442c;

import p426f.p427a0.AbstractC7427b;
import p426f.p427a0.AbstractC7428c;
import p426f.p427a0.AbstractC7429d;

/* renamed from: f.x.c.s */
/* loaded from: classes2.dex */
public class C7611s {

    /* renamed from: a */
    private static final C7612t f29962a;

    /* renamed from: b */
    private static final AbstractC7427b[] f29963b;

    static {
        C7612t c7612t = null;
        try {
            c7612t = (C7612t) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c7612t == null) {
            c7612t = new C7612t();
        }
        f29962a = c7612t;
        f29963b = new AbstractC7427b[0];
    }

    /* renamed from: a */
    public static AbstractC7429d m1966a(C7600i c7600i) {
        return f29962a.m1962a(c7600i);
    }

    /* renamed from: b */
    public static AbstractC7427b m1965b(Class cls) {
        return f29962a.m1961b(cls);
    }

    /* renamed from: c */
    public static AbstractC7428c m1964c(Class cls) {
        return f29962a.m1960c(cls, "");
    }

    /* renamed from: d */
    public static String m1963d(AbstractC7605m abstractC7605m) {
        return f29962a.m1958e(abstractC7605m);
    }
}
