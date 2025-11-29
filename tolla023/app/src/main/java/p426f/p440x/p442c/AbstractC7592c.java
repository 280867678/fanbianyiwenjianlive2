package p426f.p440x.p442c;

import java.io.Serializable;
import p426f.p427a0.AbstractC7426a;
import p426f.p427a0.AbstractC7428c;

/* renamed from: f.x.c.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7592c implements AbstractC7426a, Serializable {

    /* renamed from: a */
    public static final Object f29937a = C7593a.f29944a;

    /* renamed from: b */
    private transient AbstractC7426a f29938b;

    /* renamed from: c */
    protected final Object f29939c;

    /* renamed from: d */
    private final Class f29940d;

    /* renamed from: e */
    private final String f29941e;

    /* renamed from: f */
    private final String f29942f;

    /* renamed from: g */
    private final boolean f29943g;

    /* renamed from: f.x.c.c$a */
    /* loaded from: classes2.dex */
    private static class C7593a implements Serializable {

        /* renamed from: a */
        private static final C7593a f29944a = new C7593a();

        private C7593a() {
        }
    }

    public AbstractC7592c(Object obj, Class cls, String str, String str2, boolean z) {
        this.f29939c = obj;
        this.f29940d = cls;
        this.f29941e = str;
        this.f29942f = str2;
        this.f29943g = z;
    }

    /* renamed from: a */
    public AbstractC7426a m1995a() {
        AbstractC7426a abstractC7426a = this.f29938b;
        if (abstractC7426a == null) {
            AbstractC7426a mo1987b = mo1987b();
            this.f29938b = mo1987b;
            return mo1987b;
        }
        return abstractC7426a;
    }

    /* renamed from: b */
    protected abstract AbstractC7426a mo1987b();

    /* renamed from: d */
    public Object m1994d() {
        return this.f29939c;
    }

    /* renamed from: e */
    public String m1993e() {
        return this.f29941e;
    }

    /* renamed from: f */
    public AbstractC7428c m1992f() {
        Class cls = this.f29940d;
        if (cls == null) {
            return null;
        }
        return this.f29943g ? C7611s.m1964c(cls) : C7611s.m1965b(cls);
    }

    /* renamed from: g */
    public String m1991g() {
        return this.f29942f;
    }
}
