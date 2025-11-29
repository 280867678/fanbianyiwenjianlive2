package master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import e.a.a.c.c;
import e.a.a.d.b.d;
import e.a.a.d.b.f;
import e.a.a.d.b.g;
import e.a.a.d.b.m;
import e.a.a.d.b.n;
import e.a.a.d.b.r;
import e.a.a.d.b.s.e;

/* loaded from: classes.dex */
public class FakeDanmakuView extends DanmakuView implements c.d {
    private int A;
    private int B;
    private float C;
    private f D;
    private long E;
    private long F;
    private long G;
    private Bitmap H;
    private Canvas I;
    private int J;
    private long K;
    private f x;
    private boolean y;
    private c z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f12904a;

        a(int i2) {
            this.f12904a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            FakeDanmakuView.this.b(this.f12904a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends e.a.a.d.c.a {

        /* renamed from: k  reason: collision with root package name */
        private final e.a.a.d.c.a f12906k;
        private final long l;
        private final long m;
        private float n;
        private float o;
        private int p;

        /* loaded from: classes.dex */
        class a extends m.b<d, Object> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ m f12907a;

            a(m mVar) {
                this.f12907a = mVar;
            }

            public int a(d dVar) {
                long h2 = dVar.h();
                if (h2 < b.this.l) {
                    return 0;
                }
                if (h2 > b.this.m) {
                    return 1;
                }
                d a2 = ((e.a.a.d.c.a) b.this).f11345i.A.a(dVar.k(), ((e.a.a.d.c.a) b.this).f11345i);
                if (a2 != null) {
                    a2.c(dVar.h());
                    e.a.a.d.e.a.a(a2, dVar.f11211c);
                    a2.l = dVar.l;
                    a2.f11215g = dVar.f11215g;
                    a2.f11218j = dVar.f11218j;
                    if (dVar instanceof r) {
                        r rVar = (r) dVar;
                        a2.s = dVar.s;
                        a2.r = new g(rVar.e());
                        a2.f11216h = rVar.e0;
                        a2.f11217i = rVar.f11217i;
                        ((r) a2).Y = rVar.Y;
                        ((e.a.a.d.c.a) b.this).f11345i.A.a(a2, rVar.M, rVar.N, rVar.O, rVar.P, rVar.S, rVar.T, b.this.n, b.this.o);
                        ((e.a.a.d.c.a) b.this).f11345i.A.a(a2, rVar.Z, rVar.a0, a2.e());
                        return 0;
                    }
                    a2.a(((e.a.a.d.c.a) b.this).f11338b);
                    a2.G = dVar.G;
                    a2.H = dVar.H;
                    a2.I = ((e.a.a.d.c.a) b.this).f11345i.y;
                    synchronized (this.f12907a.b()) {
                        this.f12907a.b(a2);
                    }
                }
                return 0;
            }
        }

        public b(e.a.a.d.c.a aVar, long j2, long j3) {
            this.f12906k = aVar;
            this.l = j2;
            this.m = j3;
        }

        @Override // e.a.a.d.c.a
        public e.a.a.d.c.a a(n nVar) {
            super.a(nVar);
            e.a.a.d.c.a aVar = this.f12906k;
            if (!(aVar == null || aVar.b() == null)) {
                this.n = this.f11339c / this.f12906k.b().getWidth();
                this.o = this.f11340d / this.f12906k.b().getHeight();
                if (this.p <= 1) {
                    this.p = nVar.getWidth();
                }
            }
            return this;
        }

        @Override // e.a.a.d.c.a
        protected float d() {
            return (((float) this.f11345i.A.f11295f) * 1.1f) / (((float) (this.p * e.COMMON_DANMAKU_DURATION)) / 682.0f);
        }

        @Override // e.a.a.d.c.a
        protected m e() {
            m mVar;
            e.a.a.d.b.s.f fVar = new e.a.a.d.b.s.f();
            try {
                mVar = this.f12906k.a().a(this.l, this.m);
            } catch (Exception unused) {
                mVar = this.f12906k.a();
            }
            if (mVar == null) {
                return fVar;
            }
            mVar.a(new a(fVar));
            return fVar;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(int i2, String str);

        void a(long j2);

        void a(long j2, Bitmap bitmap);

        void a(e.a.a.d.b.s.d dVar);
    }

    public FakeDanmakuView(Context context) {
        super(context);
        this.A = 0;
        this.B = 0;
        this.C = 1.0f;
        this.F = 16L;
        this.J = 0;
        this.K = 0L;
    }

    public void a(int i2, int i3) {
        this.H = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        this.I = new Canvas(this.H);
    }

    public void b(int i2) {
        int i3 = this.J;
        this.J = i3 + 1;
        if (i3 > 5) {
            a();
            c cVar = this.z;
            if (cVar != null) {
                cVar.a(100, "not prepared");
            }
        } else if (!f()) {
            e.a.a.c.c cVar2 = this.f12894c;
            if (cVar2 != null) {
                cVar2.postDelayed(new a(i2), 1000L);
            }
        } else {
            this.F = 1000 / i2;
            setCallback(this);
            long max = Math.max(0L, this.K - ((getConfig().A.f11295f * 3) / 2));
            this.D = new f(max);
            a(max);
        }
    }

    @Override // e.a.a.c.c.d
    public void b(d dVar) {
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.g
    public int getViewHeight() {
        return this.B;
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.g
    public int getViewWidth() {
        return this.A;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r2 != null) goto L_0x0074;
     */
    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long h() {
        /*
            r10 = this;
            boolean r0 = r10.y
            r1 = 0
            if (r0 == 0) goto L_0x0007
            return r1
        L_0x0007:
            android.graphics.Canvas r0 = r10.I
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            android.graphics.Bitmap r3 = r10.H
            if (r3 == 0) goto L_0x00b5
            boolean r4 = r3.isRecycled()
            if (r4 == 0) goto L_0x0018
            goto L_0x00b5
        L_0x0018:
            r1 = 0
            r3.eraseColor(r1)
            boolean r2 = r10.s
            if (r2 == 0) goto L_0x0026
            e.a.a.c.d.a(r0)
            r10.s = r1
            goto L_0x002f
        L_0x0026:
            e.a.a.c.c r2 = r10.f12894c
            if (r2 == 0) goto L_0x002f
            e.a.a.c.c r2 = r10.f12894c
            r2.a(r0)
        L_0x002f:
            master.flame.danmaku.ui.widget.FakeDanmakuView$c r0 = r10.z
            if (r0 == 0) goto L_0x00b0
            e.a.a.d.b.f r2 = r10.D
            long r4 = r2.f11220a
            long r6 = r10.K     // Catch: all -> 0x007d, Exception -> 0x007f
            long r8 = r10.F     // Catch: all -> 0x007d, Exception -> 0x007f
            long r6 = r6 - r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x0067
            float r2 = r10.C     // Catch: all -> 0x007d, Exception -> 0x007f
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L_0x004b
            r7 = 0
            goto L_0x005f
        L_0x004b:
            int r2 = r10.A     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = (float) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r10.C     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = r2 * r6
            int r2 = (int) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            int r6 = r10.B     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = (float) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            float r8 = r10.C     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r6 * r8
            int r6 = (int) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createScaledBitmap(r3, r2, r6, r7)     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x005f:
            r0.a(r4, r3)     // Catch: all -> 0x007d, Exception -> 0x007f
            if (r7 == 0) goto L_0x0067
            r3.recycle()     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0067:
            long r2 = r10.G
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.a()
            e.a.a.d.b.f r2 = r10.x
            if (r2 == 0) goto L_0x0079
        L_0x0074:
            long r6 = r10.G
            r2.b(r6)
        L_0x0079:
            r0.a(r4)
            goto L_0x00b0
        L_0x007d:
            r1 = move-exception
            goto L_0x009a
        L_0x007f:
            r2 = move-exception
            r10.a()     // Catch: all -> 0x007d
            r3 = 101(0x65, float:1.42E-43)
            java.lang.String r2 = r2.getMessage()     // Catch: all -> 0x007d
            r0.a(r3, r2)     // Catch: all -> 0x007d
            long r2 = r10.G
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.a()
            e.a.a.d.b.f r2 = r10.x
            if (r2 == 0) goto L_0x0079
            goto L_0x0074
        L_0x009a:
            long r2 = r10.G
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00af
            r10.a()
            e.a.a.d.b.f r2 = r10.x
            if (r2 == 0) goto L_0x00ac
            long r6 = r10.G
            r2.b(r6)
        L_0x00ac:
            r0.a(r4)
        L_0x00af:
            throw r1
        L_0x00b0:
            r10.p = r1
            r0 = 2
            return r0
        L_0x00b5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: master.flame.danmaku.ui.widget.FakeDanmakuView.h():long");
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, android.view.View, e.a.a.c.f
    public boolean isShown() {
        return true;
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.g
    public boolean k() {
        return true;
    }

    @Override // e.a.a.c.c.d
    public void m() {
    }

    @Override // e.a.a.c.c.d
    public void n() {
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, android.view.View
    protected void onDraw(Canvas canvas) {
    }

    public void setOnFrameAvailableListener(c cVar) {
        this.z = cVar;
    }

    public void setTimeRange(long j2, long j3) {
        this.K = j2;
        this.E = Math.max(0L, j2 - 30000);
        this.G = j3;
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.f
    public void a() {
        this.y = true;
        super.a();
        this.H = null;
    }

    @Override // master.flame.danmaku.ui.widget.DanmakuView, e.a.a.c.f
    public void a(e.a.a.d.c.a aVar, e.a.a.d.b.s.d dVar) {
        e.a.a.d.b.s.d dVar2;
        b bVar = new b(aVar, this.E, this.G);
        try {
            dVar2 = (e.a.a.d.b.s.d) dVar.clone();
            dVar2.o();
            dVar2.f11279b = e.a.a.d.b.c.MAX;
            dVar2.a(dVar.f11279b / e.a.a.d.b.c.MAX);
            dVar2.y.f11227c = dVar.y.f11227c;
            dVar2.a((e.a.a.d.b.a) null);
            dVar2.p();
            dVar2.y.b();
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            dVar2 = dVar;
        }
        dVar2.D = (byte) 1;
        c cVar = this.z;
        if (cVar != null) {
            cVar.a(dVar2);
        }
        super.a(bVar, dVar2);
        this.f12894c.d(false);
        this.f12894c.a(true);
    }

    public FakeDanmakuView(Context context, int i2, int i3, float f2) {
        super(context);
        this.A = 0;
        this.B = 0;
        this.C = 1.0f;
        this.F = 16L;
        this.J = 0;
        this.K = 0L;
        this.A = i2;
        this.B = i3;
        this.C = f2;
        a(i2, i3);
    }

    @Override // e.a.a.c.c.d
    public void a(f fVar) {
        this.x = fVar;
        fVar.b(this.D.f11220a);
        this.D.a(this.F);
        fVar.a(this.F);
    }
}
