package e.a.a.c;

import android.graphics.Canvas;
import e.a.a.c.h;
import e.a.a.d.b.m;
import e.a.a.d.b.s.d;
import e.a.a.d.c.a;
import e.a.a.d.d.a;

/* compiled from: DrawTask.java */
/* loaded from: classes.dex */
public class e implements h {

    /* renamed from: a  reason: collision with root package name */
    protected final e.a.a.d.b.s.d f11181a;

    /* renamed from: b  reason: collision with root package name */
    protected final e.a.a.d.b.b f11182b;

    /* renamed from: c  reason: collision with root package name */
    protected m f11183c;

    /* renamed from: d  reason: collision with root package name */
    protected e.a.a.d.c.a f11184d;

    /* renamed from: e  reason: collision with root package name */
    h.a f11185e;

    /* renamed from: f  reason: collision with root package name */
    final e.a.a.d.d.a f11186f;

    /* renamed from: g  reason: collision with root package name */
    e.a.a.d.b.f f11187g;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f11189i;
    protected boolean l;
    private long m;
    private long n;
    protected int o;
    private boolean p;
    private e.a.a.d.b.d q;
    private m s;
    private boolean t;

    /* renamed from: h  reason: collision with root package name */
    private m f11188h = new e.a.a.d.b.s.f(4);

    /* renamed from: j  reason: collision with root package name */
    private long f11190j = 0;

    /* renamed from: k  reason: collision with root package name */
    private final a.c f11191k = new a.c();
    private e.a.a.d.b.s.f r = new e.a.a.d.b.s.f(4);
    private d.a u = new a();

    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    class a implements d.a {
        a() {
        }

        @Override // e.a.a.d.b.s.d.a
        public boolean a(e.a.a.d.b.s.d dVar, d.b bVar, Object... objArr) {
            return e.this.b(dVar, bVar, objArr);
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    class b implements a.b {
        b() {
        }

        @Override // e.a.a.d.d.a.b
        public void a(e.a.a.d.b.d dVar) {
            h.a aVar = e.this.f11185e;
            if (aVar != null) {
                aVar.a(dVar);
            }
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    class c extends m.c<e.a.a.d.b.d> {
        c() {
        }

        public int a(e.a.a.d.b.d dVar) {
            if (!dVar.z) {
                return 0;
            }
            e.this.b(dVar);
            return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    public class d extends m.c<e.a.a.d.b.d> {

        /* renamed from: a  reason: collision with root package name */
        long f11195a = e.a.a.d.e.c.a();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f11196b;

        d(int i2) {
            this.f11196b = i2;
        }

        public int a(e.a.a.d.b.d dVar) {
            boolean t = dVar.t();
            if (e.a.a.d.e.c.a() - this.f11195a > this.f11196b || !t) {
                return 1;
            }
            e.this.f11183c.a(dVar);
            e.this.b(dVar);
            return 2;
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.a.a.c.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0317e extends m.c<e.a.a.d.b.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f11198a;

        C0317e(m mVar) {
            this.f11198a = mVar;
        }

        public int a(e.a.a.d.b.d dVar) {
            if (!dVar.s() || dVar.q()) {
                return 0;
            }
            this.f11198a.b(dVar);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    public class f implements a.AbstractC0319a {
        f() {
        }

        @Override // e.a.a.d.c.a.AbstractC0319a
        public void b(e.a.a.d.b.d dVar) {
            h.a aVar = e.this.f11185e;
            if (aVar != null) {
                aVar.b(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawTask.java */
    /* loaded from: classes.dex */
    public class g extends m.c<e.a.a.d.b.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f11201a;

        g(long j2) {
            this.f11201a = j2;
        }

        public int a(e.a.a.d.b.d dVar) {
            if (dVar.q()) {
                return 2;
            }
            dVar.d(this.f11201a + dVar.f11210b);
            return dVar.f11210b == 0 ? 2 : 0;
        }
    }

    public e(e.a.a.d.b.f fVar, e.a.a.d.b.s.d dVar, h.a aVar) {
        if (dVar != null) {
            this.f11181a = dVar;
            this.f11182b = dVar.c();
            this.f11185e = aVar;
            this.f11186f = new e.a.a.d.d.c.a(dVar);
            this.f11186f.a(new b());
            this.f11186f.a(this.f11181a.n() || this.f11181a.m());
            a(fVar);
            Boolean valueOf = Boolean.valueOf(this.f11181a.l());
            if (valueOf == null) {
                return;
            }
            if (valueOf.booleanValue()) {
                this.f11181a.z.b(e.a.a.c.b.TAG_DUPLICATE_FILTER);
            } else {
                this.f11181a.z.c(e.a.a.c.b.TAG_DUPLICATE_FILTER);
            }
        } else {
            throw new IllegalArgumentException("context is null");
        }
    }

    protected void a(e.a.a.d.b.f fVar) {
        this.f11187g = fVar;
    }

    protected synchronized void b(int i2) {
        if (this.f11183c != null && !this.f11183c.isEmpty() && !this.r.isEmpty()) {
            this.r.b(new d(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(e.a.a.d.b.d dVar) {
    }

    @Override // e.a.a.c.h
    public m c(long j2) {
        m mVar;
        long j3 = this.f11181a.A.f11295f;
        long j4 = (j2 - j3) - 100;
        long j5 = j2 + j3;
        int i2 = 0;
        while (true) {
            i2++;
            if (i2 >= 3) {
                mVar = null;
                break;
            }
            try {
                mVar = this.f11183c.a(j4, j5);
                break;
            } catch (Exception unused) {
            }
        }
        e.a.a.d.b.s.f fVar = new e.a.a.d.b.s.f();
        if (mVar != null && !mVar.isEmpty()) {
            mVar.b(new C0317e(fVar));
        }
        return fVar;
    }

    @Override // e.a.a.c.h
    public synchronized void d() {
        if (this.f11188h != null && !this.f11188h.isEmpty()) {
            synchronized (this.f11188h) {
                this.f11188h.b(new c());
            }
        }
    }

    @Override // e.a.a.c.h
    public void e() {
        this.p = true;
    }

    @Override // e.a.a.c.h
    public void f() {
        this.n = 0L;
        this.m = 0L;
        this.p = false;
    }

    @Override // e.a.a.c.h
    public void reset() {
        if (this.f11188h != null) {
            this.f11188h = new e.a.a.d.b.s.f();
        }
        e.a.a.d.d.a aVar = this.f11186f;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // e.a.a.c.h
    public void start() {
        this.f11181a.a(this.u);
    }

    @Override // e.a.a.c.h
    public void w() {
        e.a.a.d.c.a aVar = this.f11184d;
        if (aVar != null) {
            b(aVar);
            this.n = 0L;
            this.m = 0L;
            h.a aVar2 = this.f11185e;
            if (aVar2 != null) {
                aVar2.a();
                this.l = true;
            }
        }
    }

    @Override // e.a.a.c.h
    public synchronized void a(e.a.a.d.b.d dVar) {
        boolean b2;
        if (this.f11183c != null) {
            if (dVar.z) {
                this.r.b(dVar);
                b(10);
            }
            dVar.s = this.f11183c.size();
            boolean z = true;
            if (this.m <= dVar.a() && dVar.a() <= this.n) {
                synchronized (this.f11188h) {
                    z = this.f11188h.b(dVar);
                }
            } else if (dVar.z) {
                z = false;
            }
            synchronized (this.f11183c) {
                b2 = this.f11183c.b(dVar);
            }
            if (!z || !b2) {
                this.n = 0L;
                this.m = 0L;
            }
            if (b2 && this.f11185e != null) {
                this.f11185e.b(dVar);
            }
            if (this.q == null || !(dVar == null || this.q == null || dVar.a() <= this.q.a())) {
                this.q = dVar;
            }
        }
    }

    @Override // e.a.a.c.h
    public void b(long j2) {
        reset();
        this.f11181a.y.h();
        this.f11181a.y.d();
        this.f11190j = j2;
    }

    @Override // e.a.a.c.h
    public void c() {
        this.f11181a.p();
        e.a.a.d.d.a aVar = this.f11186f;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(e.a.a.d.c.a aVar) {
        this.f11183c = aVar.a(this.f11181a).a(this.f11182b).a(this.f11187g).a(new f()).a();
        this.f11181a.y.a();
        m mVar = this.f11183c;
        if (mVar != null) {
            this.q = mVar.c();
        }
    }

    @Override // e.a.a.c.h
    public void b() {
        this.f11189i = true;
    }

    public boolean b(e.a.a.d.b.s.d dVar, d.b bVar, Object... objArr) {
        boolean a2 = a(dVar, bVar, objArr);
        h.a aVar = this.f11185e;
        if (aVar != null) {
            aVar.c();
        }
        return a2;
    }

    @Override // e.a.a.c.h
    public void a(e.a.a.d.b.d dVar, boolean z) {
        this.f11181a.c().k().a(dVar);
        dVar.J |= 2;
        if (z) {
            dVar.p = -1.0f;
            dVar.q = -1.0f;
            dVar.J |= 1;
            dVar.v++;
        }
    }

    @Override // e.a.a.c.h
    public synchronized void a(boolean z) {
        if (this.f11183c != null && !this.f11183c.isEmpty()) {
            synchronized (this.f11183c) {
                if (!z) {
                    m a2 = this.f11183c.a((this.f11187g.f11220a - this.f11181a.A.f11295f) - 100, this.f11187g.f11220a + this.f11181a.A.f11295f);
                    if (a2 != null) {
                        this.f11188h = a2;
                    }
                }
                this.f11183c.clear();
            }
        }
    }

    @Override // e.a.a.c.h
    public synchronized a.c a(e.a.a.d.b.b bVar) {
        return a(bVar, this.f11187g);
    }

    @Override // e.a.a.c.h
    public void a(long j2) {
        e.a.a.d.b.d c2;
        reset();
        this.f11181a.y.h();
        this.f11181a.y.d();
        this.f11181a.y.g();
        this.f11181a.y.f();
        this.s = new e.a.a.d.b.s.f(4);
        if (j2 < 1000) {
            j2 = 0;
        }
        this.f11190j = j2;
        this.f11191k.b();
        this.f11191k.o = this.f11190j;
        this.n = 0L;
        this.m = 0L;
        m mVar = this.f11183c;
        if (mVar != null && (c2 = mVar.c()) != null && !c2.t()) {
            this.q = c2;
        }
    }

    @Override // e.a.a.c.h
    public void a(int i2) {
        this.o = i2;
    }

    @Override // e.a.a.c.h
    public void a(e.a.a.d.c.a aVar) {
        this.f11184d = aVar;
        this.l = false;
    }

    protected a.c a(e.a.a.d.b.b bVar, e.a.a.d.b.f fVar) {
        long j2;
        m mVar;
        m mVar2;
        if (this.f11189i) {
            this.f11186f.b();
            this.f11189i = false;
        }
        if (this.f11183c == null) {
            return null;
        }
        e.a.a.c.d.a((Canvas) bVar.l());
        if (this.p && !this.t) {
            return this.f11191k;
        }
        this.t = false;
        a.c cVar = this.f11191k;
        long j3 = fVar.f11220a;
        long j4 = this.f11181a.A.f11295f;
        long j5 = (j3 - j4) - 100;
        long j6 = j4 + j3;
        m mVar3 = this.f11188h;
        long j7 = this.m;
        if (j7 <= j5) {
            j2 = this.n;
            if (j3 <= j2) {
                mVar = mVar3;
                mVar2 = this.s;
                a(cVar, mVar2, mVar);
                if (mVar2 != null && !mVar2.isEmpty()) {
                    a.c cVar2 = this.f11191k;
                    cVar2.f11353a = true;
                    this.f11186f.a(bVar, mVar2, 0L, cVar2);
                }
                this.f11191k.f11353a = false;
                if (mVar != null || mVar.isEmpty()) {
                    cVar.p = true;
                    cVar.n = j7;
                    cVar.o = j2;
                    return cVar;
                }
                this.f11186f.a(this.f11182b, mVar, this.f11190j, cVar);
                a(cVar);
                if (cVar.p) {
                    e.a.a.d.b.d dVar = this.q;
                    if (dVar != null && dVar.t()) {
                        this.q = null;
                        h.a aVar = this.f11185e;
                        if (aVar != null) {
                            aVar.b();
                        }
                    }
                    if (cVar.n == -1) {
                        cVar.n = j7;
                    }
                    if (cVar.o == -1) {
                        cVar.o = j2;
                    }
                }
                return cVar;
            }
        }
        m b2 = this.f11183c.b(j5, j6);
        if (b2 != null) {
            this.f11188h = b2;
        }
        this.m = j5;
        this.n = j6;
        j2 = j6;
        j7 = j5;
        mVar = b2;
        mVar2 = this.s;
        a(cVar, mVar2, mVar);
        if (mVar2 != null) {
            a.c cVar22 = this.f11191k;
            cVar22.f11353a = true;
            this.f11186f.a(bVar, mVar2, 0L, cVar22);
        }
        this.f11191k.f11353a = false;
        if (mVar != null) {
        }
        cVar.p = true;
        cVar.n = j7;
        cVar.o = j2;
        return cVar;
    }

    @Override // e.a.a.c.h
    public void a(long j2, long j3, long j4) {
        m a2 = this.f11191k.a();
        this.s = a2;
        a2.b(new g(j4));
        this.f11190j = j3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(e.a.a.d.b.s.d dVar, d.b bVar, Object[] objArr) {
        Boolean bool;
        boolean z = false;
        if (bVar == null || d.b.MAXIMUM_NUMS_IN_SCREEN.equals(bVar)) {
            return true;
        }
        if (d.b.DUPLICATE_MERGING_ENABLED.equals(bVar)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.f11181a.z.b(e.a.a.c.b.TAG_DUPLICATE_FILTER);
                    return true;
                }
                this.f11181a.z.c(e.a.a.c.b.TAG_DUPLICATE_FILTER);
                return true;
            }
        } else if (d.b.SCALE_TEXTSIZE.equals(bVar) || d.b.SCROLL_SPEED_FACTOR.equals(bVar) || d.b.DANMAKU_MARGIN.equals(bVar)) {
            b();
        } else if (d.b.MAXIMUN_LINES.equals(bVar) || d.b.OVERLAPPING_ENABLE.equals(bVar)) {
            e.a.a.d.d.a aVar = this.f11186f;
            if (aVar == null) {
                return true;
            }
            if (this.f11181a.n() || this.f11181a.m()) {
                z = true;
            }
            aVar.a(z);
            return true;
        } else if (d.b.ALIGN_BOTTOM.equals(bVar) && (bool = (Boolean) objArr[0]) != null) {
            e.a.a.d.d.a aVar2 = this.f11186f;
            if (aVar2 == null) {
                return true;
            }
            aVar2.b(bool.booleanValue());
            return true;
        }
        return false;
    }

    @Override // e.a.a.c.h
    public void a() {
        this.t = true;
    }

    private void a(a.c cVar, m mVar, m mVar2) {
        cVar.b();
        cVar.f11354b.b(e.a.a.d.e.c.a());
        int i2 = 0;
        cVar.f11355c = 0;
        int size = mVar != null ? mVar.size() : 0;
        if (mVar2 != null) {
            i2 = mVar2.size();
        }
        cVar.f11356d = size + i2;
    }

    private void a(a.c cVar) {
        cVar.p = cVar.f11363k == 0;
        long j2 = -1;
        if (cVar.p) {
            cVar.n = -1L;
        }
        e.a.a.d.b.d dVar = cVar.f11357e;
        cVar.f11357e = null;
        if (dVar != null) {
            j2 = dVar.a();
        }
        cVar.o = j2;
        cVar.m = cVar.f11354b.b(e.a.a.d.e.c.a());
    }
}
