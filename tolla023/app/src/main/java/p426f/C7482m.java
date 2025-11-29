package p426f;

import java.io.Serializable;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.m */
/* loaded from: classes2.dex */
public final class C7482m<T> implements AbstractC7472e<T>, Serializable {

    /* renamed from: a */
    private AbstractC7567a<? extends T> f29894a;

    /* renamed from: b */
    private volatile Object f29895b;

    /* renamed from: c */
    private final Object f29896c;

    public C7482m(AbstractC7567a<? extends T> abstractC7567a, Object obj) {
        C7603l.m1980e(abstractC7567a, "initializer");
        this.f29894a = abstractC7567a;
        this.f29895b = C7485p.f29900a;
        this.f29896c = obj == null ? this : obj;
    }

    public /* synthetic */ C7482m(AbstractC7567a abstractC7567a, Object obj, int i, C7598g c7598g) {
        this(abstractC7567a, (i & 2) != 0 ? null : obj);
    }

    /* renamed from: a */
    public boolean m2197a() {
        return this.f29895b != C7485p.f29900a;
    }

    @Override // p426f.AbstractC7472e
    public T getValue() {
        T t;
        T t2 = (T) this.f29895b;
        C7485p c7485p = C7485p.f29900a;
        if (t2 != c7485p) {
            return t2;
        }
        synchronized (this.f29896c) {
            t = (T) this.f29895b;
            if (t == c7485p) {
                AbstractC7567a<? extends T> abstractC7567a = this.f29894a;
                C7603l.m1982c(abstractC7567a);
                t = abstractC7567a.mo851b();
                this.f29895b = t;
                this.f29894a = null;
            }
        }
        return t;
    }

    public String toString() {
        return m2197a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
