package d.b.a.q.p;

import a.b.a.g0;
import a.b.v.l.p;
import d.b.a.w.j;
import d.b.a.w.n.a;
import d.b.a.w.n.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LockedResource.java */
/* loaded from: classes.dex */
public final class t<Z> implements u<Z>, a.f {

    /* renamed from: e  reason: collision with root package name */
    private static final p.a<t<?>> f6718e = d.b.a.w.n.a.b(20, new a());

    /* renamed from: a  reason: collision with root package name */
    private final c f6719a = c.b();

    /* renamed from: b  reason: collision with root package name */
    private u<Z> f6720b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6721c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f6722d;

    /* compiled from: LockedResource.java */
    /* loaded from: classes.dex */
    class a implements a.d<t<?>> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.w.n.a.d
        public t<?> a() {
            return new t<>();
        }
    }

    t() {
    }

    private void a(u<Z> uVar) {
        this.f6722d = false;
        this.f6721c = true;
        this.f6720b = uVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public static <Z> t<Z> b(u<Z> uVar) {
        t<Z> tVar = (t) j.a(f6718e.a());
        tVar.a(uVar);
        return tVar;
    }

    private void f() {
        this.f6720b = null;
        f6718e.a(this);
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<Z> c() {
        return this.f6720b.c();
    }

    @Override // d.b.a.w.n.a.f
    @g0
    public c d() {
        return this.f6719a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void e() {
        this.f6719a.a();
        if (this.f6721c) {
            this.f6721c = false;
            if (this.f6722d) {
                a();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // d.b.a.q.p.u
    @g0
    public Z get() {
        return this.f6720b.get();
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return this.f6720b.b();
    }

    @Override // d.b.a.q.p.u
    public synchronized void a() {
        this.f6719a.a();
        this.f6722d = true;
        if (!this.f6721c) {
            this.f6720b.a();
            f();
        }
    }
}
