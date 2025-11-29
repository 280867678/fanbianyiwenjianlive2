package master.flame.danmaku.p522ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import master.flame.danmaku.danmaku.model.AbstractC19870a;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.C19893c;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.C19897g;
import master.flame.danmaku.danmaku.model.C19914r;
import master.flame.danmaku.danmaku.model.android.C19883d;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.danmaku.p519c.C19863a;
import master.flame.danmaku.p514a.HandlerC19818c;

/* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView */
/* loaded from: classes.dex */
public class FakeDanmakuView extends DanmakuView implements HandlerC19818c.AbstractC19822a {

    /* renamed from: j */
    private C19896f f61036j;

    /* renamed from: k */
    private boolean f61037k;

    /* renamed from: l */
    private AbstractC19922b f61038l;

    /* renamed from: m */
    private int f61039m;

    /* renamed from: n */
    private int f61040n;

    /* renamed from: o */
    private float f61041o;

    /* renamed from: p */
    private C19896f f61042p;

    /* renamed from: q */
    private long f61043q;

    /* renamed from: r */
    private long f61044r;

    /* renamed from: s */
    private long f61045s;

    /* renamed from: t */
    private Bitmap f61046t;

    /* renamed from: u */
    private Canvas f61047u;

    /* renamed from: v */
    private int f61048v;

    /* renamed from: w */
    private long f61049w;

    /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$b */
    /* loaded from: classes.dex */
    public interface AbstractC19922b {
        /* renamed from: a */
        void m8739a(int i, String str);

        /* renamed from: a */
        void m8738a(long j);

        /* renamed from: a */
        void m8737a(long j, Bitmap bitmap);

        /* renamed from: a */
        void m8736a(DanmakuContext danmakuContext);
    }

    @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
    public void danmakuShown(AbstractC19894d dVar) {
    }

    @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
    public void drawingFinished() {
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, android.view.View, master.flame.danmaku.p514a.AbstractC19833f
    public boolean isShown() {
        return true;
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, android.view.View
    protected void onDraw(Canvas canvas) {
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: p */
    public boolean mo8752p() {
        return true;
    }

    @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
    public void prepared() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$a */
    /* loaded from: classes.dex */
    public class C19920a extends AbstractC19840a {

        /* renamed from: b */
        private final AbstractC19840a f61053b;

        /* renamed from: c */
        private final long f61054c;

        /* renamed from: d */
        private final long f61055d;

        /* renamed from: e */
        private float f61056e;

        /* renamed from: f */
        private float f61057f;

        /* renamed from: g */
        private int f61058g;

        public C19920a(AbstractC19840a aVar, long j, long j2) {
            this.f61053b = aVar;
            this.f61054c = j;
            this.f61055d = j2;
        }

        @Override // master.flame.danmaku.danmaku.p515a.AbstractC19840a
        protected AbstractC19903m parse() {
            AbstractC19903m mVar;
            final C19884e eVar = new C19884e();
            try {
                mVar = this.f61053b.getDanmakus().mo8877a(this.f61054c, this.f61055d);
            } catch (Exception unused) {
                mVar = this.f61053b.getDanmakus();
            }
            if (mVar == null) {
                return eVar;
            }
            mVar.mo8870b(new AbstractC19903m.AbstractC19905b<AbstractC19894d, Object>() { // from class: master.flame.danmaku.ui.widget.FakeDanmakuView.a.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public int mo8721a(AbstractC19894d dVar) {
                    long r = dVar.m8901r();
                    if (r < C19920a.this.f61054c) {
                        return 0;
                    }
                    if (r > C19920a.this.f61055d) {
                        return 1;
                    }
                    AbstractC19894d a = C19920a.this.mContext.f60740t.m8974a(dVar.mo8812o(), C19920a.this.mContext);
                    if (a != null) {
                        a.m8909d(dVar.m8901r());
                        C19863a.m9109a(a, dVar.f60886m);
                        a.f60895v = dVar.f60895v;
                        a.f60890q = dVar.f60890q;
                        a.f60893t = dVar.f60893t;
                        if (dVar instanceof C19914r) {
                            C19914r rVar = (C19914r) dVar;
                            a.f60864C = dVar.f60864C;
                            a.f60863B = new C19897g(rVar.m8925a());
                            a.f60891r = rVar.f60953ai;
                            a.f60892s = rVar.f60892s;
                            ((C19914r) a).f60947ac = rVar.f60947ac;
                            C19920a.this.mContext.f60740t.m8970a(a, rVar.f60939U, rVar.f60940V, rVar.f60941W, rVar.f60942X, rVar.f60945aa, rVar.f60946ab, C19920a.this.f61056e, C19920a.this.f61057f);
                            C19920a.this.mContext.f60740t.m8969a(a, rVar.f60948ad, rVar.f60949ae, a.m8925a());
                            return 0;
                        }
                        a.m8920a(C19920a.this.mTimer);
                        a.f60877P = dVar.f60877P;
                        a.f60878Q = dVar.f60878Q;
                        a.f60879R = C19920a.this.mContext.f60738r;
                        synchronized (eVar.mo8864g()) {
                            eVar.mo8876a(a);
                        }
                    }
                    return 0;
                }
            });
            return eVar;
        }

        @Override // master.flame.danmaku.danmaku.p515a.AbstractC19840a
        public AbstractC19840a setDisplayer(AbstractC19910n nVar) {
            super.setDisplayer(nVar);
            AbstractC19840a aVar = this.f61053b;
            if (!(aVar == null || aVar.getDisplayer() == null)) {
                this.f61056e = this.mDispWidth / this.f61053b.getDisplayer().mo8846e();
                this.f61057f = this.mDispHeight / this.f61053b.getDisplayer().mo8845f();
                if (this.f61058g <= 1) {
                    this.f61058g = nVar.mo8846e();
                }
            }
            return this;
        }

        @Override // master.flame.danmaku.danmaku.p515a.AbstractC19840a
        protected float getViewportSizeFactor() {
            return (((float) this.mContext.f60740t.f60816l) * 1.1f) / (((float) (this.f61058g * C19883d.f60809e)) / 682.0f);
        }
    }

    public FakeDanmakuView(Context context) {
        super(context);
        this.f61039m = 0;
        this.f61040n = 0;
        this.f61041o = 1.0f;
        this.f61044r = 16L;
        this.f61048v = 0;
        this.f61049w = 0L;
    }

    public FakeDanmakuView(Context context, int i, int i2, float f) {
        super(context);
        this.f61039m = 0;
        this.f61040n = 0;
        this.f61041o = 1.0f;
        this.f61044r = 16L;
        this.f61048v = 0;
        this.f61049w = 0L;
        this.f61039m = i;
        this.f61040n = i2;
        this.f61041o = f;
        m8756a(i, i2);
    }

    /* renamed from: a */
    public void m8756a(int i, int i2) {
        this.f61046t = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.f61047u = new Canvas(this.f61046t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r2 != null) goto L34;
     */
    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo8751q() {
        /*
            r10 = this;
            boolean r0 = r10.f61037k
            r1 = 0
            if (r0 == 0) goto L7
            return r1
        L7:
            android.graphics.Canvas r0 = r10.f61047u
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.graphics.Bitmap r3 = r10.f61046t
            if (r3 == 0) goto Lb5
            boolean r4 = r3.isRecycled()
            if (r4 == 0) goto L18
            goto Lb5
        L18:
            r1 = 0
            r3.eraseColor(r1)
            boolean r2 = r10.f61019i
            if (r2 == 0) goto L26
            master.flame.danmaku.p514a.C19824d.m9204a(r0)
            r10.f61019i = r1
            goto L2f
        L26:
            master.flame.danmaku.a.c r2 = r10.f61016f
            if (r2 == 0) goto L2f
            master.flame.danmaku.a.c r2 = r10.f61016f
            r2.m9263a(r0)
        L2f:
            master.flame.danmaku.ui.widget.FakeDanmakuView$b r0 = r10.f61038l
            if (r0 == 0) goto Lb0
            master.flame.danmaku.danmaku.model.f r2 = r10.f61042p
            long r4 = r2.f60900a
            long r6 = r10.f61049w     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            long r8 = r10.f61044r     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            long r6 = r6 - r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L67
            float r2 = r10.f61041o     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L4b
            r7 = 0
            goto L5f
        L4b:
            int r2 = r10.f61039m     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r2 = (float) r2     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r6 = r10.f61041o     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r2 = r2 * r6
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            int r6 = r10.f61040n     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r8 = r10.f61041o     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            float r6 = r6 * r8
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createScaledBitmap(r3, r2, r6, r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
        L5f:
            r0.m8737a(r4, r3)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            if (r7 == 0) goto L67
            r3.recycle()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
        L67:
            long r2 = r10.f61045s
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto Lb0
            r10.mo8753i()
            master.flame.danmaku.danmaku.model.f r2 = r10.f61036j
            if (r2 == 0) goto L79
        L74:
            long r6 = r10.f61045s
            r2.m8896a(r6)
        L79:
            r0.m8738a(r4)
            goto Lb0
        L7d:
            r1 = move-exception
            goto L9a
        L7f:
            r2 = move-exception
            r10.mo8753i()     // Catch: java.lang.Throwable -> L7d
            r3 = 101(0x65, float:1.42E-43)
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L7d
            r0.m8739a(r3, r2)     // Catch: java.lang.Throwable -> L7d
            long r2 = r10.f61045s
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto Lb0
            r10.mo8753i()
            master.flame.danmaku.danmaku.model.f r2 = r10.f61036j
            if (r2 == 0) goto L79
            goto L74
        L9a:
            long r2 = r10.f61045s
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto Laf
            r10.mo8753i()
            master.flame.danmaku.danmaku.model.f r2 = r10.f61036j
            if (r2 == 0) goto Lac
            long r6 = r10.f61045s
            r2.m8896a(r6)
        Lac:
            r0.m8738a(r4)
        Laf:
            throw r1
        Lb0:
            r10.f61018h = r1
            r0 = 2
            return r0
        Lb5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: master.flame.danmaku.p522ui.widget.FakeDanmakuView.mo8751q():long");
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: i */
    public void mo8753i() {
        this.f61037k = true;
        super.mo8753i();
        this.f61046t = null;
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19835g
    public int getViewWidth() {
        return this.f61039m;
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19835g
    public int getViewHeight() {
        return this.f61040n;
    }

    @Override // master.flame.danmaku.p522ui.widget.DanmakuView, master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8755a(AbstractC19840a aVar, DanmakuContext danmakuContext) {
        DanmakuContext danmakuContext2;
        C19920a aVar2 = new C19920a(aVar, this.f61043q, this.f61045s);
        try {
            danmakuContext2 = (DanmakuContext) danmakuContext.clone();
            danmakuContext2.m9023q();
            danmakuContext2.f60722b = C19893c.f60849a;
            danmakuContext2.m9077a(danmakuContext.f60722b / C19893c.f60849a);
            danmakuContext2.f60738r.f60913c = danmakuContext.f60738r.f60913c;
            danmakuContext2.m9069a((AbstractC19870a) null);
            danmakuContext2.m9024p();
            danmakuContext2.f60738r.m8890b();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            danmakuContext2 = danmakuContext;
        }
        danmakuContext2.f60742v = (byte) 1;
        AbstractC19922b bVar = this.f61038l;
        if (bVar != null) {
            bVar.m8736a(danmakuContext2);
        }
        super.mo8755a(aVar2, danmakuContext2);
        this.f61016f.m9251a(false);
        this.f61016f.m9244b(true);
    }

    public void setTimeRange(long j, long j2) {
        this.f61049w = j;
        this.f61043q = Math.max(0L, j - 30000);
        this.f61045s = j2;
    }

    public void setOnFrameAvailableListener(AbstractC19922b bVar) {
        this.f61038l = bVar;
    }

    /* renamed from: b */
    public void m8754b(final int i) {
        int i2 = this.f61048v;
        this.f61048v = i2 + 1;
        if (i2 > 5) {
            mo8753i();
            AbstractC19922b bVar = this.f61038l;
            if (bVar != null) {
                bVar.m8739a(100, "not prepared");
            }
        } else if (!mo8791a()) {
            HandlerC19818c cVar = this.f61016f;
            if (cVar != null) {
                cVar.postDelayed(new Runnable() { // from class: master.flame.danmaku.ui.widget.FakeDanmakuView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FakeDanmakuView.this.m8754b(i);
                    }
                }, 1000L);
            }
        } else {
            this.f61044r = 1000 / i;
            setCallback(this);
            long max = Math.max(0L, this.f61049w - ((getConfig().f60740t.f60816l * 3) / 2));
            this.f61042p = new C19896f(max);
            mo8789a(max);
        }
    }

    @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
    public void updateTimer(C19896f fVar) {
        this.f61036j = fVar;
        fVar.m8896a(this.f61042p.f60900a);
        this.f61042p.m8895b(this.f61044r);
        fVar.m8895b(this.f61044r);
    }
}
