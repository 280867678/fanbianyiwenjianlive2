package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c;

import com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbstractC5857k;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.DanmakuTimer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.AbstractC5873b;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.a */
/* loaded from: classes2.dex */
public class DanmakuRenderer extends AbstractC5873b {

    /* renamed from: a */
    public DanmakuTimer f19528a;

    /* renamed from: b */
    public final DanmakuContext f19529b;

    /* renamed from: c */
    public DanmakusRetainer.AbstractC5884g f19530c;

    /* renamed from: e */
    public final DanmakusRetainer f19532e;

    /* renamed from: f */
    public AbstractC5857k f19533f;

    /* renamed from: g */
    public IRenderer.AbstractC5871a f19534g;

    /* renamed from: d */
    public final DanmakusRetainer.AbstractC5884g f19531d = new C5874a();

    /* renamed from: h */
    public C5875b f19535h = new C5875b(this, null);

    /* compiled from: DanmakuRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.a$a */
    /* loaded from: classes2.dex */
    public class C5874a implements DanmakusRetainer.AbstractC5884g {
        public C5874a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.AbstractC5884g
        /* renamed from: a */
        public boolean mo2245a(BaseDanmaku dVar, float f, int i, boolean z) {
            if (dVar.f19335n != 0 || !DanmakuRenderer.this.f19529b.f8465n.m2611b(dVar, i, 0, DanmakuRenderer.this.f19528a, z, DanmakuRenderer.this.f19529b)) {
                return false;
            }
            dVar.m2469a(false);
            return true;
        }
    }

    /* compiled from: DanmakuRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.a$b */
    /* loaded from: classes2.dex */
    public class C5875b extends IDanmakus.AbstractC5860c<BaseDanmaku> {

        /* renamed from: a */
        public BaseDanmaku f19537a;

        /* renamed from: b */
        public IDisplayer f19538b;

        /* renamed from: c */
        public IRenderer.C5872b f19539c;

        /* renamed from: d */
        public long f19540d;

        public C5875b() {
        }

        public /* synthetic */ C5875b(DanmakuRenderer aVar, C5874a aVar2) {
            this();
        }

        /* renamed from: a */
        public int mo2219a(BaseDanmaku dVar) {
            this.f19537a = dVar;
            if (dVar.m2452t()) {
                this.f19538b.mo2405a(dVar);
                return this.f19539c.f19507a ? 2 : 0;
            } else if (!this.f19539c.f19507a && dVar.m2455p()) {
                return 0;
            } else {
                if (!dVar.m2459l()) {
                    DanmakuFilters bVar = DanmakuRenderer.this.f19529b.f8465n;
                    IRenderer.C5872b bVar2 = this.f19539c;
                    bVar.m2615a(dVar, bVar2.f19509c, bVar2.f19510d, bVar2.f19508b, false, DanmakuRenderer.this.f19529b);
                }
                if (dVar.m2474a() >= this.f19540d && (dVar.f19335n != 0 || !dVar.m2458m())) {
                    if (dVar.m2457n()) {
                        IDrawingCache<?> d = dVar.m2464d();
                        if (DanmakuRenderer.this.f19533f != null && (d == null || d.get() == null)) {
                            DanmakuRenderer.this.f19533f.mo2436a(dVar);
                        }
                        return 1;
                    }
                    if (dVar.mo2420k() == 1) {
                        this.f19539c.f19509c++;
                    }
                    if (!dVar.m2456o()) {
                        dVar.mo2427a(this.f19538b, false);
                    }
                    if (!dVar.m2453r()) {
                        dVar.m2466b(this.f19538b, false);
                    }
                    DanmakuRenderer.this.f19532e.m2255a(dVar, this.f19538b, DanmakuRenderer.this.f19530c);
                    if (!dVar.mo2451s() || (dVar.f19325d == null && dVar.mo2424c() > this.f19538b.getHeight())) {
                        return 0;
                    }
                    int a = dVar.m2471a(this.f19538b);
                    if (a == 1) {
                        this.f19539c.f19524r++;
                    } else if (a == 2) {
                        this.f19539c.f19525s++;
                        if (DanmakuRenderer.this.f19533f != null) {
                            DanmakuRenderer.this.f19533f.mo2436a(dVar);
                        }
                    }
                    this.f19539c.m2273a(dVar.mo2420k(), 1);
                    this.f19539c.m2274a(1);
                    this.f19539c.m2272a(dVar);
                    if (!(DanmakuRenderer.this.f19534g == null || dVar.f19321J == DanmakuRenderer.this.f19529b.f8464m.f19362d)) {
                        dVar.f19321J = DanmakuRenderer.this.f19529b.f8464m.f19362d;
                        DanmakuRenderer.this.f19534g.mo2276a(dVar);
                    }
                }
                return 0;
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.AbstractC5859b
        /* renamed from: a */
        public void mo2258a() {
            this.f19539c.f19511e = this.f19537a;
            super.mo2258a();
        }
    }

    public DanmakuRenderer(DanmakuContext danmakuContext) {
        this.f19529b = danmakuContext;
        this.f19532e = new DanmakusRetainer(danmakuContext.m14122b());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    public void clear() {
        mo2269a();
        this.f19529b.f8465n.m2616a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    public void release() {
        this.f19532e.m2253b();
        this.f19529b.f8465n.m2616a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    public void setOnDanmakuShownListener(IRenderer.AbstractC5871a aVar) {
        this.f19534g = aVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    /* renamed from: a */
    public void mo2269a() {
        this.f19532e.m2256a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    /* renamed from: b */
    public void mo2263b(boolean z) {
        DanmakusRetainer bVar = this.f19532e;
        if (bVar != null) {
            bVar.m2254a(z);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    /* renamed from: a */
    public void mo2265a(boolean z) {
        this.f19530c = z ? this.f19531d : null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    /* renamed from: a */
    public void mo2267a(IDisplayer mVar, IDanmakus lVar, long j, IRenderer.C5872b bVar) {
        this.f19528a = bVar.f19508b;
        C5875b bVar2 = this.f19535h;
        bVar2.f19538b = mVar;
        bVar2.f19539c = bVar;
        bVar2.f19540d = j;
        lVar.mo2330b(bVar2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.IRenderer
    /* renamed from: a */
    public void mo2268a(AbstractC5857k kVar) {
        this.f19533f = kVar;
    }
}
