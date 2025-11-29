package p421f.p435x.p437c;

import java.io.Serializable;
import p421f.p422a0.AbstractC7084a;
import p421f.p422a0.AbstractC7086c;

/* renamed from: f.x.c.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7250c implements AbstractC7084a, Serializable {

    /* renamed from: a */
    public static final Object f29179a = C7251a.f29186a;

    /* renamed from: b */
    private transient AbstractC7084a f29180b;

    /* renamed from: c */
    protected final Object f29181c;

    /* renamed from: d */
    private final Class f29182d;

    /* renamed from: e */
    private final String f29183e;

    /* renamed from: f */
    private final String f29184f;

    /* renamed from: g */
    private final boolean f29185g;

    /* renamed from: f.x.c.c$a */
    /* loaded from: classes2.dex */
    private static class C7251a implements Serializable {

        /* renamed from: a */
        private static final C7251a f29186a = new C7251a();

        private C7251a() {
        }
    }

    public AbstractC7250c(Object obj, Class cls, String str, String str2, boolean z) {
        this.f29181c = obj;
        this.f29182d = cls;
        this.f29183e = str;
        this.f29184f = str2;
        this.f29185g = z;
    }

    /* renamed from: a */
    public AbstractC7084a m1878a() {
        AbstractC7084a abstractC7084a = this.f29180b;
        if (abstractC7084a == null) {
            AbstractC7084a mo1870b = mo1870b();
            this.f29180b = mo1870b;
            return mo1870b;
        }
        return abstractC7084a;
    }

    /* renamed from: b */
    protected abstract AbstractC7084a mo1870b();

    /* renamed from: d */
    public Object m1877d() {
        return this.f29181c;
    }

    /* renamed from: e */
    public String m1876e() {
        return this.f29183e;
    }

    /* renamed from: f */
    public AbstractC7086c m1875f() {
        Class cls = this.f29182d;
        if (cls == null) {
            return null;
        }
        return this.f29185g ? C7268r.m1847c(cls) : C7268r.m1848b(cls);
    }

    /* renamed from: g */
    public String m1874g() {
        return this.f29184f;
    }
}
