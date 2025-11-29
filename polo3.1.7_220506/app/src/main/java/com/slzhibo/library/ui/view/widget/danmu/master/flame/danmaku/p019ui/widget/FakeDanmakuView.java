package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHelper;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDanmakuSync;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AlphaValue;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.Duration;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.SpecialDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView */
/* loaded from: classes2.dex */
public class FakeDanmakuView extends DanmakuView implements DrawHandler.AbstractC5847d {

    /* renamed from: B */
    public DanmakuTimer f8512B;

    /* renamed from: C */
    public long f8513C;

    /* renamed from: E */
    public long f8515E;

    /* renamed from: F */
    public Bitmap f8516F;

    /* renamed from: G */
    public Canvas f8517G;

    /* renamed from: v */
    public DanmakuTimer f8519v;

    /* renamed from: w */
    public boolean f8520w;

    /* renamed from: x */
    public AbstractC2887b f8521x;

    /* renamed from: y */
    public int f8522y = 0;

    /* renamed from: z */
    public int f8523z = 0;

    /* renamed from: A */
    public float f8511A = 1.0f;

    /* renamed from: D */
    public long f8514D = 16;

    /* renamed from: H */
    public long f8518H = 0;

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$a */
    /* loaded from: classes2.dex */
    public class C2885a extends BaseDanmakuParser {

        /* renamed from: i */
        public final BaseDanmakuParser f8524i;

        /* renamed from: j */
        public final long f8525j;

        /* renamed from: k */
        public final long f8526k;

        /* renamed from: l */
        public float f8527l;

        /* renamed from: m */
        public float f8528m;

        /* renamed from: n */
        public int f8529n;

        /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$a$a */
        /* loaded from: classes2.dex */
        public class C2886a extends IDanmakus.AbstractC5859b<BaseDanmaku, Object> {

            /* renamed from: a */
            public final /* synthetic */ IDanmakus f8530a;

            public C2886a(IDanmakus lVar) {
                this.f8530a = lVar;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo2219a(BaseDanmaku dVar) {
                long h = dVar.m2461h();
                if (h < C2885a.this.f8525j) {
                    return 0;
                }
                if (h > C2885a.this.f8526k) {
                    return 1;
                }
                BaseDanmaku a = C2885a.this.f19506h.f8466o.m2347a(dVar.mo2420k(), C2885a.this.f19506h);
                if (a != null) {
                    a.m2465c(dVar.m2461h());
                    DanmakuUtils.m2240a(a, dVar.f19324c);
                    a.f19332k = dVar.f19332k;
                    a.f19327f = dVar.f19327f;
                    a.f19330i = dVar.f19330i;
                    if (dVar instanceof SpecialDanmaku) {
                        SpecialDanmaku qVar = (SpecialDanmaku) dVar;
                        a.f19339r = dVar.f19339r;
                        a.f19338q = new Duration(qVar.m2462e());
                        a.f19328g = qVar.f19388b0;
                        a.f19329h = qVar.f19329h;
                        ((SpecialDanmaku) a).f19383W = qVar.f19383W;
                        C2885a.this.f19506h.f8466o.m2344a(a, qVar.f19371K, qVar.f19372L, qVar.f19373M, qVar.f19374N, qVar.f19377Q, qVar.f19378R, C2885a.this.f8527l, C2885a.this.f8528m);
                        C2885a.this.f19506h.f8466o.m2343a(a, qVar.f19384X, qVar.f19385Y, a.m2462e());
                        return 0;
                    }
                    a.m2472a(C2885a.this.f19500b);
                    a.f19317F = dVar.f19317F;
                    a.f19318G = dVar.f19318G;
                    a.f19319H = C2885a.this.f19506h.f8464m;
                    synchronized (this.f8530a.mo2333b()) {
                        this.f8530a.mo2327c(a);
                    }
                }
                return 0;
            }
        }

        public C2885a(FakeDanmakuView fakeDanmakuView, BaseDanmakuParser aVar, long j, long j2) {
            this.f8524i = aVar;
            this.f8525j = j;
            this.f8526k = j2;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser
        /* renamed from: a */
        public BaseDanmakuParser mo2284a(IDisplayer mVar) {
            super.mo2284a(mVar);
            BaseDanmakuParser aVar = this.f8524i;
            if (!(aVar == null || aVar.m2282b() == null)) {
                this.f8527l = this.f19501c / this.f8524i.m2282b().getWidth();
                this.f8528m = this.f19502d / this.f8524i.m2282b().getHeight();
                if (this.f8529n <= 1) {
                    this.f8529n = mVar.getWidth();
                }
            }
            return this;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser
        /* renamed from: d */
        public float mo2280d() {
            return (((float) this.f19506h.f8466o.f19462f) * 1.1f) / (((float) (this.f8529n * 3800)) / 682.0f);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser
        /* renamed from: e */
        public IDanmakus mo2279e() {
            IDanmakus lVar;
            Danmakus eVar = new Danmakus();
            try {
                lVar = this.f8524i.m2287a().mo2338a(this.f8525j, this.f8526k);
            } catch (Exception unused) {
                lVar = this.f8524i.m2287a();
            }
            if (lVar == null) {
                return eVar;
            }
            lVar.mo2336a(new C2886a(eVar));
            return eVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2887b {
        /* renamed from: a */
        void m14070a(int i, String str);

        /* renamed from: a */
        void m14069a(long j);

        /* renamed from: a */
        void m14068a(long j, Bitmap bitmap);

        /* renamed from: a */
        void m14067a(DanmakuContext danmakuContext);
    }

    public FakeDanmakuView(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r2 != null) goto L_0x0074;
     */
    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo2501a() {
        Canvas canvas;
        Bitmap bitmap;
        if (this.f8520w || (canvas = this.f8517G) == null || (bitmap = this.f8516F) == null || bitmap.isRecycled()) {
            return 0L;
        }
        bitmap.eraseColor(0);
        if (this.f8507s) {
            DrawHelper.m2523a(canvas);
            this.f8507s = false;
        } else if (this.f8492d != null) {
            this.f8492d.m2579a(canvas);
        }
        AbstractC2887b bVar = this.f8521x;
        if (bVar != null) {
            long j = this.f8512B.f19348a;
            try {
                try {
                    if (j >= this.f8518H - this.f8514D) {
                        boolean z = true;
                        if (this.f8511A == 1.0f) {
                            z = false;
                        } else {
                            bitmap = Bitmap.createScaledBitmap(bitmap, (int) (this.f8522y * this.f8511A), (int) (this.f8523z * this.f8511A), true);
                        }
                        bVar.m14068a(j, bitmap);
                        if (z) {
                            bitmap.recycle();
                        }
                    }
                } catch (Exception e) {
                    mo14082p();
                    bVar.m14070a(101, e.getMessage());
                    if (j >= this.f8515E) {
                        mo14082p();
                        DanmakuTimer fVar = this.f8519v;
                    }
                }
            } finally {
                if (j >= this.f8515E) {
                    mo14082p();
                    DanmakuTimer fVar2 = this.f8519v;
                    if (fVar2 != null) {
                        fVar2.m2448b(this.f8515E);
                    }
                    bVar.m14069a(j);
                }
            }
        }
        this.f8504p = false;
        return 2L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
    /* renamed from: a */
    public void mo2527a(BaseDanmaku dVar) {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: b */
    public boolean mo2500b() {
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
    /* renamed from: d */
    public void mo2525d() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
    /* renamed from: e */
    public void mo2524e() {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public int getViewHeight() {
        return this.f8523z;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public int getViewWidth() {
        return this.f8522y;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, android.view.View
    public boolean isShown() {
        return true;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView, android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView
    /* renamed from: p */
    public void mo14082p() {
        this.f8520w = true;
        super.mo14082p();
        this.f8516F = null;
    }

    public void setOnFrameAvailableListener(AbstractC2887b bVar) {
        this.f8521x = bVar;
    }

    public void setTimeRange(long j, long j2) {
        this.f8518H = j;
        this.f8513C = Math.max(0L, j - 30000);
        this.f8515E = j2;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView
    /* renamed from: a */
    public void mo14083a(BaseDanmakuParser aVar, DanmakuContext danmakuContext) {
        DanmakuContext danmakuContext2;
        C2885a aVar2 = new C2885a(this, aVar, this.f8513C, this.f8515E);
        try {
            danmakuContext2 = (DanmakuContext) danmakuContext.clone();
            danmakuContext2.m14114f();
            danmakuContext2.f8453b = AlphaValue.f19310a;
            danmakuContext2.m14130a(danmakuContext.f8453b / AlphaValue.f19310a);
            danmakuContext2.f8464m.f19361c = danmakuContext.f8464m.f19361c;
            danmakuContext2.m14127a((AbsDanmakuSync) null);
            danmakuContext2.m14113g();
            danmakuContext2.f8464m.m2443b();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            danmakuContext2 = danmakuContext;
        }
        danmakuContext2.f8468q = (byte) 1;
        AbstractC2887b bVar = this.f8521x;
        if (bVar != null) {
            bVar.m14067a(danmakuContext2);
        }
        super.mo14083a(aVar2, danmakuContext2);
        this.f8492d.m2558c(false);
        this.f8492d.m2568a(true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
    /* renamed from: a */
    public void mo2526a(DanmakuTimer fVar) {
        this.f8519v = fVar;
        fVar.m2448b(this.f8512B.f19348a);
        this.f8512B.m2449a(this.f8514D);
        fVar.m2449a(this.f8514D);
    }
}
