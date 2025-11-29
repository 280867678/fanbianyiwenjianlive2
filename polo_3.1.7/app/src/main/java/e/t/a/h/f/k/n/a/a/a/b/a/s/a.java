package e.t.a.h.f.k.n.a.a.a.b.a.s;

import e.t.a.h.f.k.n.a.a.a.b.a.s.c;

/* compiled from: FinitePool.java */
/* loaded from: classes2.dex */
public class a<T extends c<T>> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final d<T> f13448a;

    /* renamed from: b  reason: collision with root package name */
    public final int f13449b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13450c;

    /* renamed from: d  reason: collision with root package name */
    public T f13451d;

    /* renamed from: e  reason: collision with root package name */
    public int f13452e;

    public a(d<T> dVar, int i2) {
        if (i2 > 0) {
            this.f13448a = dVar;
            this.f13449b = i2;
            this.f13450c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.s.b
    public void a(T t) {
        if (!t.a()) {
            if (this.f13450c || this.f13452e < this.f13449b) {
                this.f13452e++;
                t.a(this.f13451d);
                t.a(true);
                this.f13451d = t;
            }
            this.f13448a.a(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.s.b
    public T acquire() {
        T t = this.f13451d;
        if (t != null) {
            this.f13451d = (T) ((c) t.f());
            this.f13452e--;
        } else {
            t = this.f13448a.a();
        }
        if (t != null) {
            t.a(null);
            t.a(false);
            this.f13448a.b(t);
        }
        return t;
    }
}
