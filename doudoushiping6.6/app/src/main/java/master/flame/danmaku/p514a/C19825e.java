package master.flame.danmaku.p514a;

import android.graphics.Canvas;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.danmaku.p517b.AbstractC19845a;
import master.flame.danmaku.danmaku.p517b.p518a.C19849a;
import master.flame.danmaku.danmaku.p519c.C19865c;
import master.flame.danmaku.p514a.AbstractC19836h;

/* renamed from: master.flame.danmaku.a.e */
/* loaded from: classes.dex */
public class C19825e implements AbstractC19836h {

    /* renamed from: a */
    protected final DanmakuContext f60578a;

    /* renamed from: b */
    protected final AbstractC19892b f60579b;

    /* renamed from: c */
    protected AbstractC19903m f60580c;

    /* renamed from: d */
    protected AbstractC19840a f60581d;

    /* renamed from: e */
    AbstractC19836h.AbstractC19837a f60582e;

    /* renamed from: f */
    final AbstractC19845a f60583f;

    /* renamed from: g */
    C19896f f60584g;

    /* renamed from: h */
    protected boolean f60585h;

    /* renamed from: i */
    protected boolean f60586i;

    /* renamed from: j */
    protected int f60587j;

    /* renamed from: p */
    private long f60591p;

    /* renamed from: q */
    private long f60592q;

    /* renamed from: r */
    private boolean f60593r;

    /* renamed from: s */
    private AbstractC19894d f60594s;

    /* renamed from: u */
    private AbstractC19903m f60596u;

    /* renamed from: v */
    private boolean f60597v;

    /* renamed from: m */
    private AbstractC19903m f60588m = new C19884e(4);

    /* renamed from: n */
    private long f60589n = 0;

    /* renamed from: o */
    private final AbstractC19845a.C19848c f60590o = new AbstractC19845a.C19848c();

    /* renamed from: t */
    private C19884e f60595t = new C19884e(4);

    /* renamed from: w */
    private DanmakuContext.AbstractC19877a f60598w = new DanmakuContext.AbstractC19877a() { // from class: master.flame.danmaku.a.e.1
        @Override // master.flame.danmaku.danmaku.model.android.DanmakuContext.AbstractC19877a
        /* renamed from: a */
        public boolean mo9022a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
            return C19825e.this.mo9195a(danmakuContext, danmakuConfigTag, objArr);
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo9190b(AbstractC19894d dVar) {
    }

    public C19825e(C19896f fVar, DanmakuContext danmakuContext, AbstractC19836h.AbstractC19837a aVar) {
        if (danmakuContext != null) {
            this.f60578a = danmakuContext;
            this.f60579b = danmakuContext.m9050c();
            this.f60582e = aVar;
            this.f60583f = new C19849a(danmakuContext);
            this.f60583f.setOnDanmakuShownListener(new AbstractC19845a.AbstractC19847b() { // from class: master.flame.danmaku.a.e.2
                @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a.AbstractC19847b
                /* renamed from: a */
                public void mo9129a(AbstractC19894d dVar) {
                    if (C19825e.this.f60582e != null) {
                        C19825e.this.f60582e.mo9163b(dVar);
                    }
                }
            });
            this.f60583f.mo9141a(this.f60578a.m9025o() || this.f60578a.m9026n());
            mo9193a(fVar);
            Boolean valueOf = Boolean.valueOf(this.f60578a.m9028l());
            if (valueOf == null) {
                return;
            }
            if (valueOf.booleanValue()) {
                this.f60578a.f60739s.m9296b(C19803b.f60498r);
            } else {
                this.f60578a.f60739s.m9291c(C19803b.f60498r);
            }
        } else {
            throw new IllegalArgumentException("context is null");
        }
    }

    /* renamed from: a */
    protected void mo9193a(C19896f fVar) {
        this.f60584g = fVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public synchronized void mo9180a(AbstractC19894d dVar) {
        boolean a;
        if (this.f60580c != null) {
            if (dVar.f60870I) {
                this.f60595t.mo8876a(dVar);
                m9192b(10);
            }
            dVar.f60864C = this.f60580c.mo8878a();
            boolean z = true;
            if (this.f60591p <= dVar.m8900s() && dVar.m8900s() <= this.f60592q) {
                synchronized (this.f60588m) {
                    z = this.f60588m.mo8876a(dVar);
                }
            } else if (dVar.f60870I) {
                z = false;
            }
            synchronized (this.f60580c) {
                a = this.f60580c.mo8876a(dVar);
            }
            if (!z || !a) {
                this.f60592q = 0L;
                this.f60591p = 0L;
            }
            if (a && this.f60582e != null) {
                this.f60582e.mo9165a(dVar);
            }
            if (this.f60594s == null || !(dVar == null || this.f60594s == null || dVar.m8900s() <= this.f60594s.m8900s())) {
                this.f60594s = dVar;
            }
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9179a(AbstractC19894d dVar, boolean z) {
        this.f60578a.m9050c().mo8926d().clearCache(dVar);
        dVar.f60880S |= 2;
        if (z) {
            dVar.f60899z = -1.0f;
            dVar.f60862A = -1.0f;
            dVar.f60880S |= 1;
            dVar.f60866E++;
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public synchronized void mo9178a(boolean z) {
        if (this.f60580c != null && !this.f60580c.mo8866e()) {
            synchronized (this.f60580c) {
                if (!z) {
                    AbstractC19903m a = this.f60580c.mo8877a((this.f60584g.f60900a - this.f60578a.f60740t.f60816l) - 100, this.f60584g.f60900a + this.f60578a.f60740t.f60816l);
                    if (a != null) {
                        this.f60588m = a;
                    }
                }
                this.f60580c.mo8873b();
            }
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: d */
    public synchronized void mo9172d() {
        if (this.f60588m != null && !this.f60588m.mo8866e()) {
            synchronized (this.f60588m) {
                this.f60588m.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.e.3
                    /* renamed from: a */
                    public int mo8721a(AbstractC19894d dVar) {
                        if (!dVar.f60870I) {
                            return 0;
                        }
                        C19825e.this.mo9190b(dVar);
                        return 2;
                    }
                });
            }
        }
    }

    /* renamed from: b */
    protected synchronized void m9192b(final int i) {
        if (this.f60580c != null && !this.f60580c.mo8866e() && !this.f60595t.mo8866e()) {
            this.f60595t.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.e.4

                /* renamed from: a */
                long f60602a = C19865c.m9098a();

                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    boolean f = dVar.m8908f();
                    if (C19865c.m9098a() - this.f60602a > i || !f) {
                        return 1;
                    }
                    C19825e.this.f60580c.mo8871b(dVar);
                    C19825e.this.mo9190b(dVar);
                    return 2;
                }
            });
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: b */
    public AbstractC19903m mo9176b(long j) {
        AbstractC19903m mVar;
        long j2 = (j - this.f60578a.f60740t.f60816l) - 100;
        long j3 = j + this.f60578a.f60740t.f60816l;
        int i = 0;
        while (true) {
            i++;
            if (i >= 3) {
                mVar = null;
                break;
            }
            try {
                mVar = this.f60580c.mo8877a(j2, j3);
                break;
            } catch (Exception unused) {
            }
        }
        final C19884e eVar = new C19884e();
        if (mVar != null && !mVar.mo8866e()) {
            mVar.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.e.5
                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    if (!dVar.mo8898e() || dVar.m8907g()) {
                        return 0;
                    }
                    eVar.mo8876a(dVar);
                    return 0;
                }
            });
        }
        return eVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public synchronized AbstractC19845a.C19848c mo9181a(AbstractC19892b bVar) {
        return m9194a(bVar, this.f60584g);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: e */
    public void mo9171e() {
        if (this.f60588m != null) {
            this.f60588m = new C19884e();
        }
        AbstractC19845a aVar = this.f60583f;
        if (aVar != null) {
            aVar.mo9149a();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9183a(long j) {
        AbstractC19894d d;
        mo9171e();
        this.f60578a.f60738r.m8889c();
        this.f60578a.f60738r.m8886f();
        this.f60578a.f60738r.m8885g();
        this.f60578a.f60738r.m8884h();
        this.f60596u = new C19884e(4);
        if (j < 1000) {
            j = 0;
        }
        this.f60589n = j;
        this.f60590o.m9117a();
        this.f60590o.f60644p = this.f60589n;
        this.f60592q = 0L;
        this.f60591p = 0L;
        AbstractC19903m mVar = this.f60580c;
        if (mVar != null && (d = mVar.mo8867d()) != null && !d.m8908f()) {
            this.f60594s = d;
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: c */
    public void mo9173c(long j) {
        mo9171e();
        this.f60578a.f60738r.m8889c();
        this.f60578a.f60738r.m8886f();
        this.f60589n = j;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9185a() {
        this.f60578a.m9067a(this.f60598w);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: b */
    public void mo9177b() {
        this.f60578a.m9024p();
        AbstractC19845a aVar = this.f60583f;
        if (aVar != null) {
            aVar.mo9137c();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: c */
    public void mo9174c() {
        AbstractC19840a aVar = this.f60581d;
        if (aVar != null) {
            m9198a(aVar);
            this.f60592q = 0L;
            this.f60591p = 0L;
            AbstractC19836h.AbstractC19837a aVar2 = this.f60582e;
            if (aVar2 != null) {
                aVar2.mo9166a();
                this.f60586i = true;
            }
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9184a(int i) {
        this.f60587j = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m9198a(AbstractC19840a aVar) {
        this.f60580c = aVar.setConfig(this.f60578a).setDisplayer(this.f60579b).setTimer(this.f60584g).setListener(new AbstractC19840a.AbstractC19841a() { // from class: master.flame.danmaku.a.e.6
            @Override // master.flame.danmaku.danmaku.p515a.AbstractC19840a.AbstractC19841a
            /* renamed from: a */
            public void mo9157a(AbstractC19894d dVar) {
                if (C19825e.this.f60582e != null) {
                    C19825e.this.f60582e.mo9165a(dVar);
                }
            }
        }).getDanmakus();
        this.f60578a.f60738r.m8891a();
        AbstractC19903m mVar = this.f60580c;
        if (mVar != null) {
            this.f60594s = mVar.mo8867d();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: b */
    public void mo9175b(AbstractC19840a aVar) {
        this.f60581d = aVar;
        this.f60586i = false;
    }

    /* renamed from: a */
    protected AbstractC19845a.C19848c m9194a(AbstractC19892b bVar, C19896f fVar) {
        long j;
        long j2;
        AbstractC19903m mVar;
        AbstractC19903m mVar2;
        if (this.f60585h) {
            this.f60583f.mo9148b();
            this.f60585h = false;
        }
        if (this.f60580c == null) {
            return null;
        }
        C19824d.m9204a((Canvas) bVar.mo8935a());
        if (this.f60593r && !this.f60597v) {
            return this.f60590o;
        }
        this.f60597v = false;
        AbstractC19845a.C19848c cVar = this.f60590o;
        long j3 = (fVar.f60900a - this.f60578a.f60740t.f60816l) - 100;
        long j4 = fVar.f60900a + this.f60578a.f60740t.f60816l;
        AbstractC19903m mVar3 = this.f60588m;
        if (this.f60591p <= j3) {
            long j5 = fVar.f60900a;
            long j6 = this.f60592q;
            if (j5 <= j6) {
                mVar = mVar3;
                j = j6;
                j2 = this.f60591p;
                mVar2 = this.f60596u;
                m9196a(cVar, mVar2, mVar);
                if (mVar2 != null && !mVar2.mo8866e()) {
                    AbstractC19845a.C19848c cVar2 = this.f60590o;
                    cVar2.f60630b = true;
                    this.f60583f.mo9142a(bVar, mVar2, 0L, cVar2);
                }
                this.f60590o.f60630b = false;
                if (mVar != null || mVar.mo8866e()) {
                    cVar.f60645q = true;
                    cVar.f60643o = j2;
                    cVar.f60644p = j;
                    return cVar;
                }
                this.f60583f.mo9142a(this.f60579b, mVar, this.f60589n, cVar);
                m9197a(cVar);
                if (cVar.f60645q) {
                    AbstractC19894d dVar = this.f60594s;
                    if (dVar != null && dVar.m8908f()) {
                        this.f60594s = null;
                        AbstractC19836h.AbstractC19837a aVar = this.f60582e;
                        if (aVar != null) {
                            aVar.mo9164b();
                        }
                    }
                    if (cVar.f60643o == -1) {
                        cVar.f60643o = j2;
                    }
                    if (cVar.f60644p == -1) {
                        cVar.f60644p = j;
                    }
                }
                return cVar;
            }
        }
        AbstractC19903m b = this.f60580c.mo8872b(j3, j4);
        if (b != null) {
            this.f60588m = b;
        }
        this.f60591p = j3;
        this.f60592q = j4;
        j2 = j3;
        j = j4;
        mVar = b;
        mVar2 = this.f60596u;
        m9196a(cVar, mVar2, mVar);
        if (mVar2 != null) {
            AbstractC19845a.C19848c cVar22 = this.f60590o;
            cVar22.f60630b = true;
            this.f60583f.mo9142a(bVar, mVar2, 0L, cVar22);
        }
        this.f60590o.f60630b = false;
        if (mVar != null) {
        }
        cVar.f60645q = true;
        cVar.f60643o = j2;
        cVar.f60644p = j;
        return cVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: f */
    public void mo9170f() {
        this.f60592q = 0L;
        this.f60591p = 0L;
        this.f60593r = false;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: g */
    public void mo9169g() {
        this.f60585h = true;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9182a(long j, long j2, final long j3) {
        AbstractC19903m b = this.f60590o.m9112b();
        this.f60596u = b;
        b.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.e.7
            /* renamed from: a */
            public int mo8721a(AbstractC19894d dVar) {
                if (dVar.m8907g()) {
                    return 2;
                }
                dVar.m8911c(j3 + dVar.f60885l);
                return dVar.f60885l == 0 ? 2 : 0;
            }
        });
        this.f60589n = j2;
    }

    /* renamed from: a */
    public boolean mo9195a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        boolean b = m9191b(danmakuContext, danmakuConfigTag, objArr);
        AbstractC19836h.AbstractC19837a aVar = this.f60582e;
        if (aVar != null) {
            aVar.mo9162c();
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public boolean m9191b(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object[] objArr) {
        Boolean bool;
        boolean z = false;
        if (danmakuConfigTag == null || DanmakuContext.DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN.equals(danmakuConfigTag)) {
            return true;
        }
        if (DanmakuContext.DanmakuConfigTag.DUPLICATE_MERGING_ENABLED.equals(danmakuConfigTag)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.f60578a.f60739s.m9296b(C19803b.f60498r);
                    return true;
                }
                this.f60578a.f60739s.m9291c(C19803b.f60498r);
                return true;
            }
        } else if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_MARGIN.equals(danmakuConfigTag)) {
            mo9169g();
        } else if (DanmakuContext.DanmakuConfigTag.MAXIMUN_LINES.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.OVERLAPPING_ENABLE.equals(danmakuConfigTag)) {
            AbstractC19845a aVar = this.f60583f;
            if (aVar == null) {
                return true;
            }
            if (this.f60578a.m9025o() || this.f60578a.m9026n()) {
                z = true;
            }
            aVar.mo9141a(z);
            return true;
        } else if (DanmakuContext.DanmakuConfigTag.ALIGN_BOTTOM.equals(danmakuConfigTag) && (bool = (Boolean) objArr[0]) != null) {
            AbstractC19845a aVar2 = this.f60583f;
            if (aVar2 == null) {
                return true;
            }
            aVar2.mo9138b(bool.booleanValue());
            return true;
        }
        return false;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: h */
    public void mo9168h() {
        this.f60593r = true;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: i */
    public void mo9167i() {
        this.f60597v = true;
    }

    /* renamed from: a */
    private void m9196a(AbstractC19845a.C19848c cVar, AbstractC19903m mVar, AbstractC19903m mVar2) {
        cVar.m9117a();
        cVar.f60631c.m8896a(C19865c.m9098a());
        int i = 0;
        cVar.f60632d = 0;
        int a = mVar != null ? mVar.mo8878a() : 0;
        if (mVar2 != null) {
            i = mVar2.mo8878a();
        }
        cVar.f60633e = a + i;
    }

    /* renamed from: a */
    private void m9197a(AbstractC19845a.C19848c cVar) {
        cVar.f60645q = cVar.f60640l == 0;
        long j = -1;
        if (cVar.f60645q) {
            cVar.f60643o = -1L;
        }
        AbstractC19894d dVar = cVar.f60634f;
        cVar.f60634f = null;
        if (dVar != null) {
            j = dVar.m8900s();
        }
        cVar.f60644p = j;
        cVar.f60642n = cVar.f60631c.m8896a(C19865c.m9098a());
    }
}
