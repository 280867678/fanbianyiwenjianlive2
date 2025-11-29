package e.a.a.d.b.t;

import e.a.a.d.b.t.c;

/* compiled from: SynchronizedPool.java */
/* loaded from: classes.dex */
class f<T extends c<T>> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f11335a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f11336b;

    public f(b<T> bVar) {
        this.f11335a = bVar;
        this.f11336b = this;
    }

    @Override // e.a.a.d.b.t.b
    public T a() {
        T a2;
        synchronized (this.f11336b) {
            a2 = this.f11335a.a();
        }
        return a2;
    }

    public f(b<T> bVar, Object obj) {
        this.f11335a = bVar;
        this.f11336b = obj;
    }

    @Override // e.a.a.d.b.t.b
    public void a(T t) {
        synchronized (this.f11336b) {
            this.f11335a.a(t);
        }
    }
}
