package d.b.a.q.r;

import a.b.a.g0;
import d.b.a.q.p.u;
import d.b.a.w.j;

/* compiled from: SimpleResource.java */
/* loaded from: classes.dex */
public class a<T> implements u<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final T f6925a;

    public a(@g0 T t) {
        this.f6925a = (T) j.a(t);
    }

    @Override // d.b.a.q.p.u
    public void a() {
    }

    @Override // d.b.a.q.p.u
    public final int b() {
        return 1;
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<T> c() {
        return (Class<T>) this.f6925a.getClass();
    }

    @Override // d.b.a.q.p.u
    @g0
    public final T get() {
        return this.f6925a;
    }
}
