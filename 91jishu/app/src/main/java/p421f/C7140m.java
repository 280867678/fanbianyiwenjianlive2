package p421f;

import java.io.Serializable;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.m */
/* loaded from: classes2.dex */
public final class C7140m<T> implements AbstractC7130e<T>, Serializable {

    /* renamed from: a */
    private AbstractC7225a<? extends T> f29136a;

    /* renamed from: b */
    private volatile Object f29137b;

    /* renamed from: c */
    private final Object f29138c;

    public C7140m(AbstractC7225a<? extends T> abstractC7225a, Object obj) {
        C7261l.m1863e(abstractC7225a, "initializer");
        this.f29136a = abstractC7225a;
        this.f29137b = C7143p.f29142a;
        this.f29138c = obj == null ? this : obj;
    }

    public /* synthetic */ C7140m(AbstractC7225a abstractC7225a, Object obj, int i, C7256g c7256g) {
        this(abstractC7225a, (i & 2) != 0 ? null : obj);
    }

    /* renamed from: a */
    public boolean m2073a() {
        return this.f29137b != C7143p.f29142a;
    }

    @Override // p421f.AbstractC7130e
    public T getValue() {
        T t;
        T t2 = (T) this.f29137b;
        C7143p c7143p = C7143p.f29142a;
        if (t2 != c7143p) {
            return t2;
        }
        synchronized (this.f29138c) {
            t = (T) this.f29137b;
            if (t == c7143p) {
                AbstractC7225a<? extends T> abstractC7225a = this.f29136a;
                C7261l.m1865c(abstractC7225a);
                t = abstractC7225a.mo803b();
                this.f29137b = t;
                this.f29136a = null;
            }
        }
        return t;
    }

    public String toString() {
        return m2073a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
