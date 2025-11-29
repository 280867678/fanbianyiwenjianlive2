package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s;

import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Poolable;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.s.a */
/* loaded from: classes2.dex */
public class FinitePool<T extends Poolable<T>> implements Pool<T> {

    /* renamed from: a */
    public final PoolableManager<T> f19494a;

    /* renamed from: b */
    public final int f19495b;

    /* renamed from: c */
    public final boolean f19496c;

    /* renamed from: d */
    public T f19497d;

    /* renamed from: e */
    public int f19498e;

    public FinitePool(PoolableManager<T> dVar, int i) {
        if (i > 0) {
            this.f19494a = dVar;
            this.f19495b = i;
            this.f19496c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Pool
    /* renamed from: a */
    public void mo2296a(T t) {
        if (!t.mo2295a()) {
            if (this.f19496c || this.f19498e < this.f19495b) {
                this.f19498e++;
                t.mo2294a(this.f19497d);
                t.mo2293a(true);
                this.f19497d = t;
            }
            this.f19494a.mo2290a(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Pool
    public T acquire() {
        T t = this.f19497d;
        if (t != null) {
            this.f19497d = (T) ((Poolable) t.mo2292f());
            this.f19498e--;
        } else {
            t = this.f19494a.mo2291a();
        }
        if (t != null) {
            t.mo2294a(null);
            t.mo2293a(false);
            this.f19494a.mo2289b(t);
        }
        return t;
    }
}
