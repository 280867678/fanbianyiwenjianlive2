package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a;

import android.graphics.Canvas;
import com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.DanmakuTimer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.Danmakus;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakuRenderer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p380d.C5885b;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.e */
/* loaded from: classes2.dex */
public class DrawTask implements IDrawTask {

    /* renamed from: a */
    public final DanmakuContext f19282a;

    /* renamed from: b */
    public final AbsDisplayer f19283b;

    /* renamed from: c */
    public IDanmakus f19284c;

    /* renamed from: d */
    public BaseDanmakuParser f19285d;

    /* renamed from: e */
    public IDrawTask.AbstractC5856a f19286e;

    /* renamed from: f */
    public final IRenderer f19287f;

    /* renamed from: g */
    public DanmakuTimer f19288g;

    /* renamed from: i */
    public boolean f19290i;

    /* renamed from: l */
    public boolean f19293l;

    /* renamed from: m */
    public long f19294m;

    /* renamed from: n */
    public long f19295n;

    /* renamed from: o */
    public boolean f19296o;

    /* renamed from: p */
    public BaseDanmaku f19297p;

    /* renamed from: r */
    public IDanmakus f19299r;

    /* renamed from: s */
    public boolean f19300s;

    /* renamed from: h */
    public IDanmakus f19289h = new Danmakus(4);

    /* renamed from: j */
    public long f19291j = 0;

    /* renamed from: k */
    public final IRenderer.C5872b f19292k = new IRenderer.C5872b();

    /* renamed from: q */
    public Danmakus f19298q = new Danmakus(4);

    /* renamed from: t */
    public DanmakuContext.AbstractC2883a f19301t = new C5849a();

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$a */
    /* loaded from: classes2.dex */
    public class C5849a implements DanmakuContext.AbstractC2883a {
        public C5849a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext.AbstractC2883a
        /* renamed from: a */
        public boolean mo2508a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
            return DrawTask.this.mo2512b(danmakuContext, danmakuConfigTag, objArr);
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$b */
    /* loaded from: classes2.dex */
    public class C5850b implements IRenderer.AbstractC5871a {
        public C5850b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer.AbstractC5871a
        /* renamed from: a */
        public void mo2276a(BaseDanmaku dVar) {
            IDrawTask.AbstractC5856a aVar = DrawTask.this.f19286e;
            if (aVar != null) {
                aVar.mo2484a(dVar);
            }
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$c */
    /* loaded from: classes2.dex */
    public class C5851c extends IDanmakus.AbstractC5860c<BaseDanmaku> {

        /* renamed from: a */
        public long f19304a = C5885b.m2236a();

        /* renamed from: b */
        public final /* synthetic */ int f19305b;

        public C5851c(int i) {
            this.f19305b = i;
        }

        /* renamed from: a */
        public int mo2219a(BaseDanmaku dVar) {
            boolean t = dVar.m2452t();
            if (C5885b.m2236a() - this.f19304a > this.f19305b || !t) {
                return 1;
            }
            DrawTask.this.f19284c.mo2337a(dVar);
            DrawTask.this.mo2511b(dVar);
            return 2;
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$d */
    /* loaded from: classes2.dex */
    public class C5852d extends IDanmakus.AbstractC5860c<BaseDanmaku> {

        /* renamed from: a */
        public final /* synthetic */ IDanmakus f19307a;

        public C5852d(DrawTask eVar, IDanmakus lVar) {
            this.f19307a = lVar;
        }

        /* renamed from: a */
        public int mo2219a(BaseDanmaku dVar) {
            if (!dVar.mo2451s() || dVar.m2454q()) {
                return 0;
            }
            this.f19307a.mo2327c(dVar);
            return 0;
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$e */
    /* loaded from: classes2.dex */
    public class C5853e implements BaseDanmakuParser.AbstractC5870a {
        public C5853e(DrawTask eVar) {
        }
    }

    /* compiled from: DrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.e$f */
    /* loaded from: classes2.dex */
    public class C5854f extends IDanmakus.AbstractC5860c<BaseDanmaku> {

        /* renamed from: a */
        public final /* synthetic */ long f19308a;

        public C5854f(DrawTask eVar, long j) {
            this.f19308a = j;
        }

        /* renamed from: a */
        public int mo2219a(BaseDanmaku dVar) {
            if (dVar.m2454q()) {
                return 2;
            }
            dVar.m2463d(this.f19308a + dVar.f19323b);
            return dVar.f19323b == 0 ? 2 : 0;
        }
    }

    public DrawTask(DanmakuTimer fVar, DanmakuContext danmakuContext, IDrawTask.AbstractC5856a aVar) {
        if (danmakuContext != null) {
            this.f19282a = danmakuContext;
            this.f19283b = danmakuContext.m14131a();
            this.f19286e = aVar;
            this.f19287f = new DanmakuRenderer(danmakuContext);
            this.f19287f.setOnDanmakuShownListener(new C5850b());
            this.f19287f.mo2265a(this.f19282a.m14115e() || this.f19282a.m14116d());
            mo2516a(fVar);
            Boolean valueOf = Boolean.valueOf(this.f19282a.m14118c());
            if (valueOf == null) {
                return;
            }
            if (valueOf.booleanValue()) {
                this.f19282a.f8465n.m2614a("1017_Filter");
            } else {
                this.f19282a.f8465n.m2610b("1017_Filter");
            }
        } else {
            throw new IllegalArgumentException("context is null");
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2497a(int i) {
    }

    /* renamed from: a */
    public void mo2516a(DanmakuTimer fVar) {
        this.f19288g = fVar;
    }

    /* renamed from: b */
    public synchronized void m2513b(int i) {
        if (this.f19284c != null && !this.f19284c.isEmpty() && !this.f19298q.isEmpty()) {
            this.f19298q.mo2330b(new C5851c(i));
        }
    }

    /* renamed from: b */
    public void mo2511b(BaseDanmaku dVar) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: c */
    public IDanmakus mo2488c(long j) {
        IDanmakus lVar;
        long j2 = this.f19282a.f8466o.f19462f;
        long j3 = (j - j2) - 100;
        long j4 = j + j2;
        int i = 0;
        while (true) {
            i++;
            if (i >= 3) {
                lVar = null;
                break;
            }
            try {
                lVar = this.f19284c.mo2338a(j3, j4);
                break;
            } catch (Exception unused) {
            }
        }
        Danmakus eVar = new Danmakus();
        if (lVar != null && !lVar.isEmpty()) {
            lVar.mo2330b(new C5852d(this, eVar));
        }
        return eVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: d */
    public void mo2487d() {
        this.f19296o = true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: e */
    public void mo2486e() {
        this.f19295n = 0L;
        this.f19294m = 0L;
        this.f19296o = false;
    }

    /* renamed from: f */
    public void m2509f() {
        if (this.f19289h != null) {
            this.f19289h = new Danmakus();
        }
        IRenderer aVar = this.f19287f;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    public void prepare() {
        BaseDanmakuParser aVar = this.f19285d;
        if (aVar != null) {
            m2510b(aVar);
            this.f19295n = 0L;
            this.f19294m = 0L;
            IDrawTask.AbstractC5856a aVar2 = this.f19286e;
            if (aVar2 != null) {
                aVar2.mo2485a();
                this.f19293l = true;
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    public void start() {
        this.f19282a.m14128a(this.f19301t);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public synchronized void mo2493a(BaseDanmaku dVar) {
        boolean c;
        if (this.f19284c != null) {
            if (dVar.f19346y) {
                this.f19298q.mo2327c(dVar);
                m2513b(10);
            }
            dVar.f19339r = this.f19284c.size();
            boolean z = true;
            if (this.f19294m <= dVar.m2474a() && dVar.m2474a() <= this.f19295n) {
                synchronized (this.f19289h) {
                    z = this.f19289h.mo2327c(dVar);
                }
            } else if (dVar.f19346y) {
                z = false;
            }
            synchronized (this.f19284c) {
                c = this.f19284c.mo2327c(dVar);
            }
            if (!z || !c) {
                this.f19295n = 0L;
                this.f19294m = 0L;
            }
            if (c && this.f19286e != null) {
                this.f19286e.mo2482b(dVar);
            }
            if (this.f19297p == null || !(dVar == null || this.f19297p == null || dVar.m2474a() <= this.f19297p.m2474a())) {
                this.f19297p = dVar;
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: b */
    public void mo2490b(long j) {
        m2509f();
        this.f19282a.f8464m.m2437h();
        this.f19282a.f8464m.m2441d();
        this.f19291j = j;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: c */
    public void mo2489c() {
        this.f19282a.m14113g();
        IRenderer aVar = this.f19287f;
        if (aVar != null) {
            aVar.release();
        }
    }

    /* renamed from: b */
    public void m2510b(BaseDanmakuParser aVar) {
        aVar.m2286a(this.f19282a);
        BaseDanmakuParser a = aVar.mo2284a(this.f19283b);
        a.m2285a(this.f19288g);
        a.m2283a(new C5853e(this));
        this.f19284c = a.m2287a();
        this.f19282a.f8464m.m2444a();
        IDanmakus lVar = this.f19284c;
        if (lVar != null) {
            this.f19297p = lVar.mo2329c();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: b */
    public void mo2491b() {
        this.f19290i = true;
    }

    /* renamed from: b */
    public boolean mo2512b(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        boolean a = m2518a(danmakuContext, danmakuConfigTag, objArr);
        IDrawTask.AbstractC5856a aVar = this.f19286e;
        if (aVar != null) {
            aVar.mo2481c();
        }
        return a;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public synchronized IRenderer.C5872b mo2494a(AbsDisplayer bVar) {
        return m2517a(bVar, this.f19288g);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2496a(long j) {
        BaseDanmaku c;
        m2509f();
        this.f19282a.f8464m.m2437h();
        this.f19282a.f8464m.m2441d();
        this.f19282a.f8464m.m2438g();
        this.f19282a.f8464m.m2439f();
        this.f19299r = new Danmakus(4);
        if (j < 1000) {
            j = 0;
        }
        this.f19291j = j;
        this.f19292k.m2270b();
        this.f19292k.f19521o = this.f19291j;
        this.f19295n = 0L;
        this.f19294m = 0L;
        IDanmakus lVar = this.f19284c;
        if (lVar != null && (c = lVar.mo2329c()) != null && !c.m2452t()) {
            this.f19297p = c;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2492a(BaseDanmakuParser aVar) {
        this.f19285d = aVar;
        this.f19293l = false;
    }

    /* renamed from: a */
    public IRenderer.C5872b m2517a(AbsDisplayer bVar, DanmakuTimer fVar) {
        long j;
        IDanmakus lVar;
        IDanmakus lVar2;
        if (this.f19290i) {
            this.f19287f.mo2269a();
            this.f19290i = false;
        }
        if (this.f19284c == null) {
            return null;
        }
        DrawHelper.m2523a((Canvas) bVar.mo2377k());
        if (this.f19296o && !this.f19300s) {
            return this.f19292k;
        }
        this.f19300s = false;
        IRenderer.C5872b bVar2 = this.f19292k;
        long j2 = fVar.f19348a;
        long j3 = this.f19282a.f8466o.f19462f;
        long j4 = (j2 - j3) - 100;
        long j5 = j3 + j2;
        IDanmakus lVar3 = this.f19289h;
        long j6 = this.f19294m;
        if (j6 <= j4) {
            j = this.f19295n;
            if (j2 <= j) {
                lVar = lVar3;
                lVar2 = this.f19299r;
                m2514a(bVar2, lVar2, lVar);
                if (lVar2 != null && !lVar2.isEmpty()) {
                    IRenderer.C5872b bVar3 = this.f19292k;
                    bVar3.f19507a = true;
                    this.f19287f.mo2267a(bVar, lVar2, 0L, bVar3);
                }
                this.f19292k.f19507a = false;
                if (lVar != null || lVar.isEmpty()) {
                    bVar2.f19522p = true;
                    bVar2.f19520n = j6;
                    bVar2.f19521o = j;
                    return bVar2;
                }
                this.f19287f.mo2267a(this.f19283b, lVar, this.f19291j, bVar2);
                m2515a(bVar2);
                if (bVar2.f19522p) {
                    BaseDanmaku dVar = this.f19297p;
                    if (dVar != null && dVar.m2452t()) {
                        this.f19297p = null;
                        IDrawTask.AbstractC5856a aVar = this.f19286e;
                        if (aVar != null) {
                            aVar.mo2483b();
                        }
                    }
                    if (bVar2.f19520n == -1) {
                        bVar2.f19520n = j6;
                    }
                    if (bVar2.f19521o == -1) {
                        bVar2.f19521o = j;
                    }
                }
                return bVar2;
            }
        }
        IDanmakus b = this.f19284c.mo2332b(j4, j5);
        if (b != null) {
            this.f19289h = b;
        }
        this.f19294m = j4;
        this.f19295n = j5;
        j = j5;
        j6 = j4;
        lVar = b;
        lVar2 = this.f19299r;
        m2514a(bVar2, lVar2, lVar);
        if (lVar2 != null) {
            IRenderer.C5872b bVar32 = this.f19292k;
            bVar32.f19507a = true;
            this.f19287f.mo2267a(bVar, lVar2, 0L, bVar32);
        }
        this.f19292k.f19507a = false;
        if (lVar != null) {
        }
        bVar2.f19522p = true;
        bVar2.f19520n = j6;
        bVar2.f19521o = j;
        return bVar2;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2495a(long j, long j2, long j3) {
        IDanmakus a = this.f19292k.m2275a();
        this.f19299r = a;
        a.mo2330b(new C5854f(this, j3));
        this.f19291j = j2;
    }

    /* renamed from: a */
    public boolean m2518a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object[] objArr) {
        Boolean bool;
        boolean z = false;
        if (danmakuConfigTag == null || DanmakuContext.DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN.equals(danmakuConfigTag)) {
            return true;
        }
        if (DanmakuContext.DanmakuConfigTag.DUPLICATE_MERGING_ENABLED.equals(danmakuConfigTag)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.f19282a.f8465n.m2614a("1017_Filter");
                    return true;
                }
                this.f19282a.f8465n.m2610b("1017_Filter");
                return true;
            }
        } else if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_MARGIN.equals(danmakuConfigTag)) {
            mo2491b();
        } else if (DanmakuContext.DanmakuConfigTag.MAXIMUN_LINES.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.OVERLAPPING_ENABLE.equals(danmakuConfigTag)) {
            IRenderer aVar = this.f19287f;
            if (aVar == null) {
                return true;
            }
            if (this.f19282a.m14115e() || this.f19282a.m14116d()) {
                z = true;
            }
            aVar.mo2265a(z);
            return true;
        } else if (DanmakuContext.DanmakuConfigTag.ALIGN_BOTTOM.equals(danmakuConfigTag) && (bool = (Boolean) objArr[0]) != null) {
            IRenderer aVar2 = this.f19287f;
            if (aVar2 == null) {
                return true;
            }
            aVar2.mo2263b(bool.booleanValue());
            return true;
        }
        return false;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2498a() {
        this.f19300s = true;
    }

    /* renamed from: a */
    public final void m2514a(IRenderer.C5872b bVar, IDanmakus lVar, IDanmakus lVar2) {
        bVar.m2270b();
        bVar.f19508b.m2448b(C5885b.m2236a());
        int i = 0;
        bVar.f19509c = 0;
        int size = lVar != null ? lVar.size() : 0;
        if (lVar2 != null) {
            i = lVar2.size();
        }
        bVar.f19510d = size + i;
    }

    /* renamed from: a */
    public final void m2515a(IRenderer.C5872b bVar) {
        bVar.f19522p = bVar.f19517k == 0;
        long j = -1;
        if (bVar.f19522p) {
            bVar.f19520n = -1L;
        }
        BaseDanmaku dVar = bVar.f19511e;
        bVar.f19511e = null;
        if (dVar != null) {
            j = dVar.m2474a();
        }
        bVar.f19521o = j;
        bVar.f19519m = bVar.f19508b.m2448b(C5885b.m2236a());
    }
}
