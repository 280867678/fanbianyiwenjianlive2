package e.t.a.h.f.k.n.a.a.a.b.c.c;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.k;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.n;
import e.t.a.h.f.k.n.a.a.a.b.c.a;
import e.t.a.h.f.k.n.a.a.a.b.c.c.b;

/* compiled from: DanmakuRenderer.java */
/* loaded from: classes2.dex */
public class a extends e.t.a.h.f.k.n.a.a.a.b.c.b {

    /* renamed from: a  reason: collision with root package name */
    public f f13470a;

    /* renamed from: b  reason: collision with root package name */
    public final DanmakuContext f13471b;

    /* renamed from: c  reason: collision with root package name */
    public b.g f13472c;

    /* renamed from: e  reason: collision with root package name */
    public final e.t.a.h.f.k.n.a.a.a.b.c.c.b f13474e;

    /* renamed from: f  reason: collision with root package name */
    public k f13475f;

    /* renamed from: g  reason: collision with root package name */
    public a.AbstractC0150a f13476g;

    /* renamed from: d  reason: collision with root package name */
    public final b.g f13473d = new C0151a();

    /* renamed from: h  reason: collision with root package name */
    public b f13477h = new b(this, null);

    /* compiled from: DanmakuRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0151a implements b.g {
        public C0151a() {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.g
        public boolean a(d dVar, float f2, int i2, boolean z) {
            if (dVar.n != 0 || !a.this.f13471b.n.b(dVar, i2, 0, a.this.f13470a, z, a.this.f13471b)) {
                return false;
            }
            dVar.a(false);
            return true;
        }
    }

    /* compiled from: DanmakuRenderer.java */
    /* loaded from: classes2.dex */
    public class b extends l.c<d> {

        /* renamed from: a  reason: collision with root package name */
        public d f13479a;

        /* renamed from: b  reason: collision with root package name */
        public m f13480b;

        /* renamed from: c  reason: collision with root package name */
        public a.b f13481c;

        /* renamed from: d  reason: collision with root package name */
        public long f13482d;

        public b() {
        }

        public /* synthetic */ b(a aVar, C0151a aVar2) {
            this();
        }

        public int a(d dVar) {
            this.f13479a = dVar;
            if (dVar.t()) {
                this.f13480b.a(dVar);
                return this.f13481c.f13461a ? 2 : 0;
            } else if (!this.f13481c.f13461a && dVar.p()) {
                return 0;
            } else {
                if (!dVar.l()) {
                    e.t.a.h.f.k.n.a.a.a.a.b bVar = a.this.f13471b.n;
                    a.b bVar2 = this.f13481c;
                    bVar.a(dVar, bVar2.f13463c, bVar2.f13464d, bVar2.f13462b, false, a.this.f13471b);
                }
                if (dVar.a() >= this.f13482d && (dVar.n != 0 || !dVar.m())) {
                    if (dVar.n()) {
                        n<?> d2 = dVar.d();
                        if (a.this.f13475f != null && (d2 == null || d2.get() == null)) {
                            a.this.f13475f.a(dVar);
                        }
                        return 1;
                    }
                    if (dVar.k() == 1) {
                        this.f13481c.f13463c++;
                    }
                    if (!dVar.o()) {
                        dVar.a(this.f13480b, false);
                    }
                    if (!dVar.r()) {
                        dVar.b(this.f13480b, false);
                    }
                    a.this.f13474e.a(dVar, this.f13480b, a.this.f13472c);
                    if (!dVar.s() || (dVar.f13354d == null && dVar.c() > this.f13480b.getHeight())) {
                        return 0;
                    }
                    int a2 = dVar.a(this.f13480b);
                    if (a2 == 1) {
                        this.f13481c.r++;
                    } else if (a2 == 2) {
                        this.f13481c.s++;
                        if (a.this.f13475f != null) {
                            a.this.f13475f.a(dVar);
                        }
                    }
                    this.f13481c.a(dVar.k(), 1);
                    this.f13481c.a(1);
                    this.f13481c.a(dVar);
                    if (!(a.this.f13476g == null || dVar.J == a.this.f13471b.m.f13368d)) {
                        dVar.J = a.this.f13471b.m.f13368d;
                        a.this.f13476g.a(dVar);
                    }
                }
                return 0;
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.b
        public void a() {
            this.f13481c.f13465e = this.f13479a;
            super.a();
        }
    }

    public a(DanmakuContext danmakuContext) {
        this.f13471b = danmakuContext;
        this.f13474e = new e.t.a.h.f.k.n.a.a.a.b.c.c.b(danmakuContext.b());
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void clear() {
        a();
        this.f13471b.n.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void release() {
        this.f13474e.b();
        this.f13471b.n.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void setOnDanmakuShownListener(a.AbstractC0150a aVar) {
        this.f13476g = aVar;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void a() {
        this.f13474e.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void b(boolean z) {
        e.t.a.h.f.k.n.a.a.a.b.c.c.b bVar = this.f13474e;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void a(boolean z) {
        this.f13472c = z ? this.f13473d : null;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void a(m mVar, l lVar, long j, a.b bVar) {
        this.f13470a = bVar.f13462b;
        b bVar2 = this.f13477h;
        bVar2.f13480b = mVar;
        bVar2.f13481c = bVar;
        bVar2.f13482d = j;
        lVar.b(bVar2);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.c.a
    public void a(k kVar) {
        this.f13475f = kVar;
    }
}
