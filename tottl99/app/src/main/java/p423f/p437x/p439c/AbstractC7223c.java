package p423f.p437x.p439c;

import java.io.Serializable;
import p423f.p424a0.AbstractC7057a;
import p423f.p424a0.AbstractC7059c;

/* renamed from: f.x.c.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7223c implements AbstractC7057a, Serializable {

    /* renamed from: a */
    public static final Object f26330a = C7224a.f26337a;

    /* renamed from: b */
    private transient AbstractC7057a f26331b;

    /* renamed from: c */
    protected final Object f26332c;

    /* renamed from: d */
    private final Class f26333d;

    /* renamed from: e */
    private final String f26334e;

    /* renamed from: f */
    private final String f26335f;

    /* renamed from: g */
    private final boolean f26336g;

    /* renamed from: f.x.c.c$a */
    /* loaded from: classes2.dex */
    private static class C7224a implements Serializable {

        /* renamed from: a */
        private static final C7224a f26337a = new C7224a();

        private C7224a() {
        }
    }

    public AbstractC7223c(Object obj, Class cls, String str, String str2, boolean z) {
        this.f26332c = obj;
        this.f26333d = cls;
        this.f26334e = str;
        this.f26335f = str2;
        this.f26336g = z;
    }

    /* renamed from: a */
    public AbstractC7057a mo25014a() {
        AbstractC7057a abstractC7057a = this.f26331b;
        if (abstractC7057a == null) {
            AbstractC7057a mo25015b = mo25015b();
            this.f26331b = mo25015b;
            return mo25015b;
        }
        return abstractC7057a;
    }

    /* renamed from: b */
    protected abstract AbstractC7057a mo25015b();

    /* renamed from: d */
    public Object mo25016d() {
        return this.f26332c;
    }

    /* renamed from: e */
    public String mo25017e() {
        return this.f26334e;
    }

    /* renamed from: f */
    public AbstractC7059c mo25018f() {
        Class cls = this.f26333d;
        if (cls == null) {
            return null;
        }
        return this.f26336g ? C7241r.m30633c(cls) : C7241r.m30632b(cls);
    }

    /* renamed from: g */
    public String mo25019g() {
        return this.f26335f;
    }
}
