package e.t.a.h.f.k.n.a.a.a.a;

import android.graphics.Canvas;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.a.h;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.b.a;
import e.t.a.h.f.k.n.a.a.a.b.c.a;

/* compiled from: DrawTask.java */
/* loaded from: classes2.dex */
public class e implements h {

    /* renamed from: a  reason: collision with root package name */
    public final DanmakuContext f13332a;

    /* renamed from: b  reason: collision with root package name */
    public final e.t.a.h.f.k.n.a.a.a.b.a.b f13333b;

    /* renamed from: c  reason: collision with root package name */
    public l f13334c;

    /* renamed from: d  reason: collision with root package name */
    public e.t.a.h.f.k.n.a.a.a.b.b.a f13335d;

    /* renamed from: e  reason: collision with root package name */
    public h.a f13336e;

    /* renamed from: f  reason: collision with root package name */
    public final e.t.a.h.f.k.n.a.a.a.b.c.a f13337f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.n.a.a.a.b.a.f f13338g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f13340i;
    public boolean l;
    public long m;
    public long n;
    public boolean o;
    public e.t.a.h.f.k.n.a.a.a.b.a.d p;
    public l r;
    public boolean s;

    /* renamed from: h  reason: collision with root package name */
    public l f13339h = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(4);
    public long j = 0;
    public final a.b k = new a.b();
    public e.t.a.h.f.k.n.a.a.a.b.a.r.e q = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(4);
    public DanmakuContext.a t = new a();

    /* compiled from: DrawTask.java */
    /* loaded from: classes2.dex */
    public class a implements DanmakuContext.a {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext.a
        public boolean a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
            return e.this.b(danmakuContext, danmakuConfigTag, objArr);
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes2.dex */
    public class b implements a.AbstractC0150a {
        public b() {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.a.AbstractC0150a
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            h.a aVar = e.this.f13336e;
            if (aVar != null) {
                aVar.a(dVar);
            }
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes2.dex */
    public class c extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

        /* renamed from: a  reason: collision with root package name */
        public long f13343a = e.t.a.h.f.k.n.a.a.a.b.d.b.a();

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f13344b;

        public c(int i2) {
            this.f13344b = i2;
        }

        public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            boolean t = dVar.t();
            if (e.t.a.h.f.k.n.a.a.a.b.d.b.a() - this.f13343a > this.f13344b || !t) {
                return 1;
            }
            e.this.f13334c.a(dVar);
            e.this.b(dVar);
            return 2;
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes2.dex */
    public class d extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ l f13346a;

        public d(e eVar, l lVar) {
            this.f13346a = lVar;
        }

        public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (!dVar.s() || dVar.q()) {
                return 0;
            }
            this.f13346a.c(dVar);
            return 0;
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0147e implements a.AbstractC0149a {
        public C0147e(e eVar) {
        }
    }

    /* compiled from: DrawTask.java */
    /* loaded from: classes2.dex */
    public class f extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ long f13347a;

        public f(e eVar, long j) {
            this.f13347a = j;
        }

        public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (dVar.q()) {
                return 2;
            }
            dVar.d(this.f13347a + dVar.f13352b);
            return dVar.f13352b == 0 ? 2 : 0;
        }
    }

    public e(e.t.a.h.f.k.n.a.a.a.b.a.f fVar, DanmakuContext danmakuContext, h.a aVar) {
        if (danmakuContext != null) {
            this.f13332a = danmakuContext;
            this.f13333b = danmakuContext.a();
            this.f13336e = aVar;
            this.f13337f = new e.t.a.h.f.k.n.a.a.a.b.c.c.a(danmakuContext);
            this.f13337f.setOnDanmakuShownListener(new b());
            this.f13337f.a(this.f13332a.e() || this.f13332a.d());
            a(fVar);
            Boolean valueOf = Boolean.valueOf(this.f13332a.c());
            if (valueOf == null) {
                return;
            }
            if (valueOf.booleanValue()) {
                this.f13332a.n.a("1017_Filter");
            } else {
                this.f13332a.n.b("1017_Filter");
            }
        } else {
            throw new IllegalArgumentException("context is null");
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void a(int i2) {
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.f fVar) {
        this.f13338g = fVar;
    }

    public synchronized void b(int i2) {
        if (this.f13334c != null && !this.f13334c.isEmpty() && !this.q.isEmpty()) {
            this.q.b(new c(i2));
        }
    }

    public void b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public l c(long j) {
        l lVar;
        long j2 = this.f13332a.o.f13419f;
        long j3 = (j - j2) - 100;
        long j4 = j + j2;
        int i2 = 0;
        while (true) {
            i2++;
            if (i2 >= 3) {
                lVar = null;
                break;
            }
            try {
                lVar = this.f13334c.a(j3, j4);
                break;
            } catch (Exception unused) {
            }
        }
        e.t.a.h.f.k.n.a.a.a.b.a.r.e eVar = new e.t.a.h.f.k.n.a.a.a.b.a.r.e();
        if (lVar != null && !lVar.isEmpty()) {
            lVar.b(new d(this, eVar));
        }
        return eVar;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void d() {
        this.o = true;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void e() {
        this.n = 0L;
        this.m = 0L;
        this.o = false;
    }

    public void f() {
        if (this.f13339h != null) {
            this.f13339h = new e.t.a.h.f.k.n.a.a.a.b.a.r.e();
        }
        e.t.a.h.f.k.n.a.a.a.b.c.a aVar = this.f13337f;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void prepare() {
        e.t.a.h.f.k.n.a.a.a.b.b.a aVar = this.f13335d;
        if (aVar != null) {
            b(aVar);
            this.n = 0L;
            this.m = 0L;
            h.a aVar2 = this.f13336e;
            if (aVar2 != null) {
                aVar2.a();
                this.l = true;
            }
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void start() {
        this.f13332a.a(this.t);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public synchronized void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
        boolean c2;
        if (this.f13334c != null) {
            if (dVar.y) {
                this.q.c(dVar);
                b(10);
            }
            dVar.r = this.f13334c.size();
            boolean z = true;
            if (this.m <= dVar.a() && dVar.a() <= this.n) {
                synchronized (this.f13339h) {
                    z = this.f13339h.c(dVar);
                }
            } else if (dVar.y) {
                z = false;
            }
            synchronized (this.f13334c) {
                c2 = this.f13334c.c(dVar);
            }
            if (!z || !c2) {
                this.n = 0L;
                this.m = 0L;
            }
            if (c2 && this.f13336e != null) {
                this.f13336e.b(dVar);
            }
            if (this.p == null || !(dVar == null || this.p == null || dVar.a() <= this.p.a())) {
                this.p = dVar;
            }
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void b(long j) {
        f();
        this.f13332a.m.h();
        this.f13332a.m.d();
        this.j = j;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void c() {
        this.f13332a.g();
        e.t.a.h.f.k.n.a.a.a.b.c.a aVar = this.f13337f;
        if (aVar != null) {
            aVar.release();
        }
    }

    public void b(e.t.a.h.f.k.n.a.a.a.b.b.a aVar) {
        aVar.a(this.f13332a);
        e.t.a.h.f.k.n.a.a.a.b.b.a a2 = aVar.a(this.f13333b);
        a2.a(this.f13338g);
        a2.a(new C0147e(this));
        this.f13334c = a2.a();
        this.f13332a.m.a();
        l lVar = this.f13334c;
        if (lVar != null) {
            this.p = lVar.c();
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void b() {
        this.f13340i = true;
    }

    public boolean b(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        boolean a2 = a(danmakuContext, danmakuConfigTag, objArr);
        h.a aVar = this.f13336e;
        if (aVar != null) {
            aVar.c();
        }
        return a2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public synchronized a.b a(e.t.a.h.f.k.n.a.a.a.b.a.b bVar) {
        return a(bVar, this.f13338g);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void a(long j) {
        e.t.a.h.f.k.n.a.a.a.b.a.d c2;
        f();
        this.f13332a.m.h();
        this.f13332a.m.d();
        this.f13332a.m.g();
        this.f13332a.m.f();
        this.r = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(4);
        if (j < 1000) {
            j = 0;
        }
        this.j = j;
        this.k.b();
        this.k.o = this.j;
        this.n = 0L;
        this.m = 0L;
        l lVar = this.f13334c;
        if (lVar != null && (c2 = lVar.c()) != null && !c2.t()) {
            this.p = c2;
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void a(e.t.a.h.f.k.n.a.a.a.b.b.a aVar) {
        this.f13335d = aVar;
        this.l = false;
    }

    public a.b a(e.t.a.h.f.k.n.a.a.a.b.a.b bVar, e.t.a.h.f.k.n.a.a.a.b.a.f fVar) {
        long j;
        l lVar;
        l lVar2;
        if (this.f13340i) {
            this.f13337f.a();
            this.f13340i = false;
        }
        if (this.f13334c == null) {
            return null;
        }
        e.t.a.h.f.k.n.a.a.a.a.d.a((Canvas) bVar.k());
        if (this.o && !this.s) {
            return this.k;
        }
        this.s = false;
        a.b bVar2 = this.k;
        long j2 = fVar.f13360a;
        long j3 = this.f13332a.o.f13419f;
        long j4 = (j2 - j3) - 100;
        long j5 = j3 + j2;
        l lVar3 = this.f13339h;
        long j6 = this.m;
        if (j6 <= j4) {
            j = this.n;
            if (j2 <= j) {
                lVar = lVar3;
                lVar2 = this.r;
                a(bVar2, lVar2, lVar);
                if (lVar2 != null && !lVar2.isEmpty()) {
                    a.b bVar3 = this.k;
                    bVar3.f13461a = true;
                    this.f13337f.a(bVar, lVar2, 0L, bVar3);
                }
                this.k.f13461a = false;
                if (lVar != null || lVar.isEmpty()) {
                    bVar2.p = true;
                    bVar2.n = j6;
                    bVar2.o = j;
                    return bVar2;
                }
                this.f13337f.a(this.f13333b, lVar, this.j, bVar2);
                a(bVar2);
                if (bVar2.p) {
                    e.t.a.h.f.k.n.a.a.a.b.a.d dVar = this.p;
                    if (dVar != null && dVar.t()) {
                        this.p = null;
                        h.a aVar = this.f13336e;
                        if (aVar != null) {
                            aVar.b();
                        }
                    }
                    if (bVar2.n == -1) {
                        bVar2.n = j6;
                    }
                    if (bVar2.o == -1) {
                        bVar2.o = j;
                    }
                }
                return bVar2;
            }
        }
        l b2 = this.f13334c.b(j4, j5);
        if (b2 != null) {
            this.f13339h = b2;
        }
        this.m = j4;
        this.n = j5;
        j = j5;
        j6 = j4;
        lVar = b2;
        lVar2 = this.r;
        a(bVar2, lVar2, lVar);
        if (lVar2 != null) {
            a.b bVar32 = this.k;
            bVar32.f13461a = true;
            this.f13337f.a(bVar, lVar2, 0L, bVar32);
        }
        this.k.f13461a = false;
        if (lVar != null) {
        }
        bVar2.p = true;
        bVar2.n = j6;
        bVar2.o = j;
        return bVar2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void a(long j, long j2, long j3) {
        l a2 = this.k.a();
        this.r = a2;
        a2.b(new f(this, j3));
        this.j = j2;
    }

    public boolean a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object[] objArr) {
        Boolean bool;
        boolean z = false;
        if (danmakuConfigTag == null || DanmakuContext.DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN.equals(danmakuConfigTag)) {
            return true;
        }
        if (DanmakuContext.DanmakuConfigTag.DUPLICATE_MERGING_ENABLED.equals(danmakuConfigTag)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.f13332a.n.a("1017_Filter");
                    return true;
                }
                this.f13332a.n.b("1017_Filter");
                return true;
            }
        } else if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_MARGIN.equals(danmakuConfigTag)) {
            b();
        } else if (DanmakuContext.DanmakuConfigTag.MAXIMUN_LINES.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.OVERLAPPING_ENABLE.equals(danmakuConfigTag)) {
            e.t.a.h.f.k.n.a.a.a.b.c.a aVar = this.f13337f;
            if (aVar == null) {
                return true;
            }
            if (this.f13332a.e() || this.f13332a.d()) {
                z = true;
            }
            aVar.a(z);
            return true;
        } else if (DanmakuContext.DanmakuConfigTag.ALIGN_BOTTOM.equals(danmakuConfigTag) && (bool = (Boolean) objArr[0]) != null) {
            e.t.a.h.f.k.n.a.a.a.b.c.a aVar2 = this.f13337f;
            if (aVar2 == null) {
                return true;
            }
            aVar2.b(bool.booleanValue());
            return true;
        }
        return false;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.h
    public void a() {
        this.s = true;
    }

    public final void a(a.b bVar, l lVar, l lVar2) {
        bVar.b();
        bVar.f13462b.b(e.t.a.h.f.k.n.a.a.a.b.d.b.a());
        int i2 = 0;
        bVar.f13463c = 0;
        int size = lVar != null ? lVar.size() : 0;
        if (lVar2 != null) {
            i2 = lVar2.size();
        }
        bVar.f13464d = size + i2;
    }

    public final void a(a.b bVar) {
        bVar.p = bVar.k == 0;
        long j = -1;
        if (bVar.p) {
            bVar.n = -1L;
        }
        e.t.a.h.f.k.n.a.a.a.b.a.d dVar = bVar.f13465e;
        bVar.f13465e = null;
        if (dVar != null) {
            j = dVar.a();
        }
        bVar.o = j;
        bVar.m = bVar.f13462b.b(e.t.a.h.f.k.n.a.a.a.b.d.b.a());
    }
}
