package p423f.p437x.p439c;

import p423f.p424a0.AbstractC7058b;
import p423f.p424a0.AbstractC7059c;
import p423f.p424a0.AbstractC7060d;

/* renamed from: f.x.c.r */
/* loaded from: classes2.dex */
public class C7241r {

    /* renamed from: a */
    private static final C7242s f26354a;

    /* renamed from: b */
    private static final AbstractC7058b[] f26355b;

    static {
        C7242s c7242s = null;
        try {
            c7242s = (C7242s) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c7242s == null) {
            c7242s = new C7242s();
        }
        f26354a = c7242s;
        f26355b = new AbstractC7058b[0];
    }

    /* renamed from: a */
    public static AbstractC7060d m30631a(C7231i c7231i) {
        return f26354a.mo25034a(c7231i);
    }

    /* renamed from: b */
    public static AbstractC7058b m30632b(Class cls) {
        return f26354a.mo25035b(cls);
    }

    /* renamed from: c */
    public static AbstractC7059c m30633c(Class cls) {
        return f26354a.mo25036c(cls, "");
    }

    /* renamed from: d */
    public static String m30634d(AbstractC7236m abstractC7236m) {
        return f26354a.mo25038e(abstractC7236m);
    }
}
