package d.b.a.q.p;

import a.b.a.g0;
import android.os.Looper;
import d.b.a.q.h;
import d.b.a.w.j;

/* compiled from: EngineResource.java */
/* loaded from: classes.dex */
class o<Z> implements u<Z> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f6694a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6695b;

    /* renamed from: c  reason: collision with root package name */
    private a f6696c;

    /* renamed from: d  reason: collision with root package name */
    private h f6697d;

    /* renamed from: e  reason: collision with root package name */
    private int f6698e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6699f;

    /* renamed from: g  reason: collision with root package name */
    private final u<Z> f6700g;

    /* compiled from: EngineResource.java */
    /* loaded from: classes.dex */
    interface a {
        void a(h hVar, o<?> oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(u<Z> uVar, boolean z, boolean z2) {
        this.f6700g = (u) j.a(uVar);
        this.f6694a = z;
        this.f6695b = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar, a aVar) {
        this.f6697d = hVar;
        this.f6696c = aVar;
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return this.f6700g.b();
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<Z> c() {
        return this.f6700g.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (this.f6699f) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        } else if (Looper.getMainLooper().equals(Looper.myLooper())) {
            this.f6698e++;
        } else {
            throw new IllegalThreadStateException("Must call acquire on the main thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u<Z> e() {
        return this.f6700g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f6694a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        if (this.f6698e <= 0) {
            throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
        } else if (Looper.getMainLooper().equals(Looper.myLooper())) {
            int i2 = this.f6698e - 1;
            this.f6698e = i2;
            if (i2 == 0) {
                this.f6696c.a(this.f6697d, this);
            }
        } else {
            throw new IllegalThreadStateException("Must call release on the main thread");
        }
    }

    @Override // d.b.a.q.p.u
    @g0
    public Z get() {
        return this.f6700g.get();
    }

    public String toString() {
        return "EngineResource{isCacheable=" + this.f6694a + ", listener=" + this.f6696c + ", key=" + this.f6697d + ", acquired=" + this.f6698e + ", isRecycled=" + this.f6699f + ", resource=" + this.f6700g + '}';
    }

    @Override // d.b.a.q.p.u
    public void a() {
        if (this.f6698e > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f6699f) {
            this.f6699f = true;
            if (this.f6695b) {
                this.f6700g.a();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }
}
