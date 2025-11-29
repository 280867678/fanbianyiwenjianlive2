package e.a.a.d.d.c;

import e.a.a.d.b.f;
import e.a.a.d.b.k;
import e.a.a.d.b.m;
import e.a.a.d.b.n;
import e.a.a.d.b.o;
import e.a.a.d.b.s.d;
import e.a.a.d.d.a;
import e.a.a.d.d.c.b;

/* compiled from: DanmakuRenderer.java */
/* loaded from: classes.dex */
public class a extends e.a.a.d.d.b {

    /* renamed from: a  reason: collision with root package name */
    private f f11364a;

    /* renamed from: b  reason: collision with root package name */
    private final d f11365b;

    /* renamed from: c  reason: collision with root package name */
    private b.g f11366c;

    /* renamed from: e  reason: collision with root package name */
    private final e.a.a.d.d.c.b f11368e;

    /* renamed from: f  reason: collision with root package name */
    private k f11369f;

    /* renamed from: g  reason: collision with root package name */
    private a.b f11370g;

    /* renamed from: d  reason: collision with root package name */
    private final b.g f11367d = new C0321a();

    /* renamed from: h  reason: collision with root package name */
    private b f11371h = new b(this, null);

    /* compiled from: DanmakuRenderer.java */
    /* renamed from: e.a.a.d.d.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0321a implements b.g {
        C0321a() {
        }

        @Override // e.a.a.d.d.c.b.g
        public boolean a(e.a.a.d.b.d dVar, float f2, int i2, boolean z) {
            if (dVar.o != 0 || !a.this.f11365b.z.b(dVar, i2, 0, a.this.f11364a, z, a.this.f11365b)) {
                return false;
            }
            dVar.a(false);
            return true;
        }
    }

    /* compiled from: DanmakuRenderer.java */
    /* loaded from: classes.dex */
    private class b extends m.c<e.a.a.d.b.d> {

        /* renamed from: a  reason: collision with root package name */
        private e.a.a.d.b.d f11373a;

        /* renamed from: b  reason: collision with root package name */
        public n f11374b;

        /* renamed from: c  reason: collision with root package name */
        public a.c f11375c;

        /* renamed from: d  reason: collision with root package name */
        public long f11376d;

        private b() {
        }

        /* synthetic */ b(a aVar, C0321a aVar2) {
            this();
        }

        public int a(e.a.a.d.b.d dVar) {
            this.f11373a = dVar;
            if (dVar.t()) {
                this.f11374b.b(dVar);
                return this.f11375c.f11353a ? 2 : 0;
            } else if (!this.f11375c.f11353a && dVar.p()) {
                return 0;
            } else {
                if (!dVar.l()) {
                    e.a.a.c.b bVar = a.this.f11365b.z;
                    a.c cVar = this.f11375c;
                    bVar.a(dVar, cVar.f11355c, cVar.f11356d, cVar.f11354b, false, a.this.f11365b);
                }
                if (dVar.a() >= this.f11376d && (dVar.o != 0 || !dVar.m())) {
                    if (dVar.n()) {
                        o<?> d2 = dVar.d();
                        if (a.this.f11369f != null && (d2 == null || d2.get() == null)) {
                            a.this.f11369f.a(dVar);
                        }
                        return 1;
                    }
                    if (dVar.k() == 1) {
                        this.f11375c.f11355c++;
                    }
                    if (!dVar.o()) {
                        dVar.a(this.f11374b, false);
                    }
                    if (!dVar.r()) {
                        dVar.b(this.f11374b, false);
                    }
                    a.this.f11368e.a(dVar, this.f11374b, a.this.f11366c);
                    if (!dVar.s() || (dVar.f11212d == null && dVar.c() > this.f11374b.getHeight())) {
                        return 0;
                    }
                    int a2 = dVar.a(this.f11374b);
                    if (a2 == 1) {
                        this.f11375c.r++;
                    } else if (a2 == 2) {
                        this.f11375c.s++;
                        if (a.this.f11369f != null) {
                            a.this.f11369f.a(dVar);
                        }
                    }
                    this.f11375c.a(dVar.k(), 1);
                    this.f11375c.a(1);
                    this.f11375c.a(dVar);
                    if (!(a.this.f11370g == null || dVar.K == a.this.f11365b.y.f11228d)) {
                        dVar.K = a.this.f11365b.y.f11228d;
                        a.this.f11370g.a(dVar);
                    }
                }
                return 0;
            }
        }

        @Override // e.a.a.d.b.m.b
        public void a() {
            this.f11375c.f11357e = this.f11373a;
            super.a();
        }
    }

    public a(d dVar) {
        this.f11365b = dVar;
        this.f11368e = new e.a.a.d.d.c.b(dVar.k());
    }

    @Override // e.a.a.d.d.a
    public void clear() {
        b();
        this.f11365b.z.a();
    }

    @Override // e.a.a.d.d.a
    public void a() {
        this.f11368e.b();
        this.f11365b.z.a();
    }

    @Override // e.a.a.d.d.a
    public void b() {
        this.f11368e.a();
    }

    @Override // e.a.a.d.d.a
    public void c() {
        this.f11370g = null;
    }

    @Override // e.a.a.d.d.a
    public void b(boolean z) {
        e.a.a.d.d.c.b bVar = this.f11368e;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    @Override // e.a.a.d.d.a
    public void a(boolean z) {
        this.f11366c = z ? this.f11367d : null;
    }

    @Override // e.a.a.d.d.a
    public void a(n nVar, m mVar, long j2, a.c cVar) {
        this.f11364a = cVar.f11354b;
        b bVar = this.f11371h;
        bVar.f11374b = nVar;
        bVar.f11375c = cVar;
        bVar.f11376d = j2;
        mVar.b(bVar);
    }

    @Override // e.a.a.d.d.a
    public void a(k kVar) {
        this.f11369f = kVar;
    }

    @Override // e.a.a.d.d.a
    public void a(a.b bVar) {
        this.f11370g = bVar;
    }
}
