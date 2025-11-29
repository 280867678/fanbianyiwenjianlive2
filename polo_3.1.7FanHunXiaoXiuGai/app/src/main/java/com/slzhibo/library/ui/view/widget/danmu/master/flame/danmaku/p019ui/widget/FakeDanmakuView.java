package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p372a.DrawHandler;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.AbsDanmakuSync;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.AlphaValue;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.Duration;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.SpecialDanmaku;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.p375r.Danmakus;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p380d.DanmakuUtils;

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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2501a() {
        /*
            r10 = this;
            boolean r0 = r10.f8520w
            r1 = 0
            if (r0 == 0) goto L_0x0007
            return r1
        L_0x0007:
            android.graphics.Canvas r0 = r10.f8517G
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            android.graphics.Bitmap r3 = r10.f8516F
            if (r3 == 0) goto L_0x00b5
            boolean r4 = r3.isRecycled()
            if (r4 == 0) goto L_0x0018
            goto L_0x00b5
        L_0x0018:
            r1 = 0
            r3.eraseColor(r1)
            boolean r2 = r10.f8507s
            if (r2 == 0) goto L_0x0026
            p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHelper.m2523a(r0)
            r10.f8507s = r1
            goto L_0x002f
        L_0x0026:
            e.t.a.h.f.k.n.a.a.a.a.c r2 = r10.f8492d
            if (r2 == 0) goto L_0x002f
            e.t.a.h.f.k.n.a.a.a.a.c r2 = r10.f8492d
            r2.m2579a(r0)
        L_0x002f:
            com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$b r0 = r10.f8521x
            if (r0 == 0) goto L_0x00b0
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.f8512B
            long r4 = r2.f19348a
            long r6 = r10.f8518H     // Catch: all -> 0x007d, Exception -> 0x007f
            long r8 = r10.f8514D     // Catch: all -> 0x007d, Exception -> 0x007f
            long r6 = r6 - r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x0067
            float r2 = r10.f8511A     // Catch: all -> 0x007d, Exception -> 0x007f
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L_0x004b
            r7 = 0
            goto L_0x005f
        L_0x004b:
            int r2 = r10.f8522y     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = (float) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r10.f8511A     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = r2 * r6
            int r2 = (int) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            int r6 = r10.f8523z     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = (float) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            float r8 = r10.f8511A     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r6 * r8
            int r6 = (int) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createScaledBitmap(r3, r2, r6, r7)     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x005f:
            r0.m14068a(r4, r3)     // Catch: all -> 0x007d, Exception -> 0x007f
            if (r7 == 0) goto L_0x0067
            r3.recycle()     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0067:
            long r2 = r10.f8515E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.mo14082p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.f8519v
            if (r2 == 0) goto L_0x0079
        L_0x0074:
            long r6 = r10.f8515E
            r2.m2448b(r6)
        L_0x0079:
            r0.m14069a(r4)
            goto L_0x00b0
        L_0x007d:
            r1 = move-exception
            goto L_0x009a
        L_0x007f:
            r2 = move-exception
            r10.mo14082p()     // Catch: all -> 0x007d
            r3 = 101(0x65, float:1.42E-43)
            java.lang.String r2 = r2.getMessage()     // Catch: all -> 0x007d
            r0.m14070a(r3, r2)     // Catch: all -> 0x007d
            long r2 = r10.f8515E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.mo14082p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.f8519v
            if (r2 == 0) goto L_0x0079
            goto L_0x0074
        L_0x009a:
            long r2 = r10.f8515E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00af
            r10.mo14082p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.f8519v
            if (r2 == 0) goto L_0x00ac
            long r6 = r10.f8515E
            r2.m2448b(r6)
        L_0x00ac:
            r0.m14069a(r4)
        L_0x00af:
            throw r1
        L_0x00b0:
            r10.f8504p = r1
            r0 = 2
            return r0
        L_0x00b5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.FakeDanmakuView.mo2501a():long");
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
