package e.t.a.h.f.k.n.a.a.a.b.a.r;

import e.t.a.h.f.k.n.a.a.a.b.a.n;
import e.t.a.h.f.k.n.a.a.a.b.a.s.c;

/* compiled from: DrawingCache.java */
/* loaded from: classes2.dex */
public class f implements n<g>, c<f> {

    /* renamed from: c  reason: collision with root package name */
    public f f13434c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13435d;

    /* renamed from: b  reason: collision with root package name */
    public int f13433b = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f13436e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final g f13432a = new g();

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public synchronized void b() {
        this.f13436e--;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public int c() {
        return this.f13432a.f13441e;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public synchronized boolean d() {
        return this.f13436e > 0;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public void destroy() {
        g gVar = this.f13432a;
        if (gVar != null) {
            gVar.a();
        }
        this.f13433b = 0;
        this.f13436e = 0;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public int e() {
        return this.f13432a.f13440d;
    }

    public synchronized void g() {
        this.f13436e++;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public int size() {
        return this.f13433b;
    }

    public void a(int i2, int i3, int i4, boolean z, int i5) {
        this.f13432a.a(i2, i3, i4, z, i5);
        this.f13433b = this.f13432a.f13438b.getRowBytes() * this.f13432a.f13438b.getHeight();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.t.a.h.f.k.n.a.a.a.b.a.s.c
    public f f() {
        return this.f13434c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.t.a.h.f.k.n.a.a.a.b.a.n
    public g get() {
        g gVar = this.f13432a;
        if (gVar.f13438b == null) {
            return null;
        }
        return gVar;
    }

    public void a(f fVar) {
        this.f13434c = fVar;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.s.c
    public boolean a() {
        return this.f13435d;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.s.c
    public void a(boolean z) {
        this.f13435d = z;
    }
}
