package master.flame.danmaku.p514a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19901k;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.AbstractC19911o;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.model.android.C19885f;
import master.flame.danmaku.danmaku.model.android.C19887h;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.model.p521a.AbstractC19872b;
import master.flame.danmaku.danmaku.model.p521a.C19875e;
import master.flame.danmaku.danmaku.p517b.AbstractC19845a;
import master.flame.danmaku.danmaku.p519c.C19863a;
import master.flame.danmaku.p514a.AbstractC19836h;
import tv.cjump.jni.NativeBitmapFactory;

/* renamed from: master.flame.danmaku.a.a */
/* loaded from: classes.dex */
public class C19792a extends C19825e {

    /* renamed from: m */
    private static final int f60420m = 3;

    /* renamed from: n */
    private int f60421n;

    /* renamed from: o */
    private C19794a f60422o;

    /* renamed from: p */
    private C19896f f60423p;

    /* renamed from: q */
    private final Object f60424q = new Object();

    /* renamed from: r */
    private int f60425r;

    public C19792a(C19896f fVar, DanmakuContext danmakuContext, AbstractC19836h.AbstractC19837a aVar) {
        super(fVar, danmakuContext, aVar);
        this.f60421n = 2;
        NativeBitmapFactory.m166b();
        this.f60421n = (int) Math.max(4194304.0f, ((float) Runtime.getRuntime().maxMemory()) * danmakuContext.f60741u.f60799i);
        this.f60422o = new C19794a(this.f60421n, 3);
        this.f60583f.mo9143a(this.f60422o);
    }

    @Override // master.flame.danmaku.p514a.C19825e
    /* renamed from: a */
    protected void mo9193a(C19896f fVar) {
        this.f60584g = fVar;
        this.f60423p = new C19896f();
        this.f60423p.m8896a(fVar.f60900a);
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9180a(AbstractC19894d dVar) {
        super.mo9180a(dVar);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.mo8883a(dVar);
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9179a(AbstractC19894d dVar, boolean z) {
        super.mo9179a(dVar, z);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.m9353a(dVar, z);
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9178a(boolean z) {
        super.mo9178a(z);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.m9337g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // master.flame.danmaku.p514a.C19825e
    /* renamed from: b */
    public void mo9190b(AbstractC19894d dVar) {
        super.mo9190b(dVar);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            int i = this.f60425r + 1;
            this.f60425r = i;
            if (i > 5) {
                aVar.m9333i();
                this.f60425r = 0;
                return;
            }
            return;
        }
        AbstractC19911o<?> d = dVar.m8910d();
        if (d != null) {
            if (d.mo8828g()) {
                d.mo8826i();
            } else {
                d.mo8832c();
            }
            dVar.f60869H = null;
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public AbstractC19845a.C19848c mo9181a(AbstractC19892b bVar) {
        AbstractC19845a.C19848c a = super.mo9181a(bVar);
        synchronized (this.f60424q) {
            this.f60424q.notify();
        }
        if (!(a == null || this.f60422o == null || a.f60640l - a.f60641m >= -20)) {
            this.f60422o.m9333i();
            this.f60422o.m9349b(-this.f60578a.f60740t.f60816l);
        }
        return a;
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9183a(long j) {
        super.mo9183a(j);
        if (this.f60422o == null) {
            mo9185a();
        }
        this.f60422o.m9361a(j);
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9185a() {
        super.mo9185a();
        NativeBitmapFactory.m166b();
        C19794a aVar = this.f60422o;
        if (aVar == null) {
            this.f60422o = new C19794a(this.f60421n, 3);
            this.f60422o.m9364a();
            this.f60583f.mo9143a(this.f60422o);
            return;
        }
        aVar.m9346c();
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: b */
    public void mo9177b() {
        super.mo9177b();
        mo9171e();
        this.f60583f.mo9143a((AbstractC19901k) null);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.m9350b();
            this.f60422o = null;
        }
        NativeBitmapFactory.m164c();
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: c */
    public void mo9174c() {
        if (this.f60581d != null) {
            m9198a(this.f60581d);
            this.f60422o.m9364a();
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9184a(int i) {
        super.mo9184a(i);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.m9363a(i);
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e, master.flame.danmaku.p514a.AbstractC19836h
    /* renamed from: a */
    public void mo9182a(long j, long j2, long j3) {
        super.mo9182a(j, j2, j3);
        C19794a aVar = this.f60422o;
        if (aVar != null) {
            aVar.m9361a(j2);
        }
    }

    /* renamed from: master.flame.danmaku.a.a$a */
    /* loaded from: classes.dex */
    public class C19794a implements AbstractC19901k {

        /* renamed from: a */
        public static final byte f60427a = 0;

        /* renamed from: b */
        public static final byte f60428b = 1;

        /* renamed from: c */
        public static final byte f60429c = 2;

        /* renamed from: i */
        private static final String f60430i = "CacheManager";

        /* renamed from: d */
        public HandlerThread f60431d;

        /* renamed from: j */
        private int f60436j;

        /* renamed from: l */
        private int f60438l;

        /* renamed from: m */
        private HandlerC19800a f60439m;

        /* renamed from: e */
        C19884e f60432e = new C19884e();

        /* renamed from: f */
        C19887h f60433f = new C19887h();

        /* renamed from: g */
        AbstractC19872b<C19885f> f60434g = C19875e.m9081a(this.f60433f, 800);

        /* renamed from: n */
        private boolean f60440n = false;

        /* renamed from: k */
        private int f60437k = 0;

        public C19794a(int i, int i2) {
            this.f60438l = 3;
            this.f60436j = i;
            this.f60438l = i2;
        }

        /* renamed from: a */
        public void m9361a(long j) {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.m9322a();
                this.f60439m.removeMessages(3);
                this.f60439m.obtainMessage(5, Long.valueOf(j)).sendToTarget();
            }
        }

        @Override // master.flame.danmaku.danmaku.model.AbstractC19901k
        /* renamed from: a */
        public void mo8883a(AbstractC19894d dVar) {
            if (this.f60439m == null) {
                return;
            }
            if (!dVar.f60870I || !dVar.f60871J) {
                this.f60439m.obtainMessage(2, dVar).sendToTarget();
            } else if (!dVar.m8908f()) {
                this.f60439m.m9318a(dVar);
            }
        }

        /* renamed from: a */
        public void m9353a(AbstractC19894d dVar, boolean z) {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.m9322a();
                this.f60439m.obtainMessage(17, dVar).sendToTarget();
                this.f60439m.sendEmptyMessage(18);
                m9349b(0L);
            }
        }

        /* renamed from: a */
        public void m9364a() {
            this.f60440n = false;
            if (this.f60431d == null) {
                this.f60431d = new HandlerThread("DFM Cache-Building Thread");
                this.f60431d.start();
            }
            if (this.f60439m == null) {
                this.f60439m = new HandlerC19800a(this.f60431d.getLooper());
            }
            this.f60439m.m9314b();
        }

        /* renamed from: b */
        public void m9350b() {
            this.f60440n = true;
            synchronized (C19792a.this.f60424q) {
                C19792a.this.f60424q.notifyAll();
            }
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
                this.f60439m.m9310c();
                this.f60439m = null;
            }
            HandlerThread handlerThread = this.f60431d;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.f60431d.quit();
                this.f60431d = null;
            }
        }

        /* renamed from: c */
        public void m9346c() {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.m9308d();
            } else {
                m9364a();
            }
        }

        /* renamed from: a */
        public void m9363a(int i) {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                aVar.m9315a(z);
            }
        }

        /* renamed from: d */
        public float m9343d() {
            int i = this.f60436j;
            if (i == 0) {
                return 0.0f;
            }
            return this.f60437k / i;
        }

        /* renamed from: e */
        public boolean m9341e() {
            return this.f60437k + 5120 >= this.f60436j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m9332j() {
            C19884e eVar = this.f60432e;
            if (eVar != null) {
                eVar.mo8870b(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.1
                    /* renamed from: a */
                    public int mo8721a(AbstractC19894d dVar) {
                        C19794a.this.m9351a(true, dVar, (AbstractC19894d) null);
                        return 0;
                    }
                });
                this.f60432e.mo8873b();
            }
            this.f60437k = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m9331k() {
            C19884e eVar = this.f60432e;
            if (eVar != null) {
                eVar.mo8870b(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.2
                    /* renamed from: a */
                    public int mo8721a(AbstractC19894d dVar) {
                        if (!dVar.m8907g()) {
                            return 0;
                        }
                        C19794a.this.m9351a(true, dVar, (AbstractC19894d) null);
                        return 2;
                    }
                });
            }
        }

        /* renamed from: a */
        protected void m9351a(boolean z, AbstractC19894d dVar, AbstractC19894d dVar2) {
            AbstractC19911o<?> d = dVar.m8910d();
            if (d != null) {
                long c = m9344c(dVar);
                if (dVar.m8908f()) {
                    C19792a.this.f60578a.m9050c().mo8926d().releaseResource(dVar);
                }
                if (c > 0) {
                    this.f60437k = (int) (this.f60437k - c);
                    this.f60434g.mo9079a((C19885f) d);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public long m9344c(AbstractC19894d dVar) {
            AbstractC19911o<?> oVar = dVar.f60869H;
            if (oVar == null) {
                return 0L;
            }
            if (oVar.mo8828g()) {
                oVar.mo8826i();
                dVar.f60869H = null;
                return 0L;
            }
            long b = m9347b(dVar);
            oVar.mo8832c();
            dVar.f60869H = null;
            return b;
        }

        /* renamed from: b */
        protected int m9347b(AbstractC19894d dVar) {
            if (dVar.f60869H == null || dVar.f60869H.mo8828g()) {
                return 0;
            }
            return dVar.f60869H.mo8831d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public void m9330l() {
            while (true) {
                C19885f a = this.f60434g.mo9080a();
                if (a != null) {
                    a.mo8832c();
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m9354a(AbstractC19894d dVar, int i, boolean z) {
            if (i > 0) {
                m9362a(i, z);
            }
            this.f60432e.mo8876a(dVar);
            this.f60437k += i;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public void m9329m() {
            this.f60432e.mo8870b(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.3
                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    if (!dVar.m8908f()) {
                        return 1;
                    }
                    AbstractC19911o<?> oVar = dVar.f60869H;
                    if (C19792a.this.f60578a.f60741u.f60800j == -1 && oVar != null && !oVar.mo8828g() && oVar.mo8831d() / C19792a.this.f60421n < C19792a.this.f60578a.f60741u.f60801k) {
                        return 0;
                    }
                    if (!C19794a.this.f60440n) {
                        synchronized (C19792a.this.f60424q) {
                            try {
                                try {
                                    C19792a.this.f60424q.wait(30L);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                    return 1;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    C19794a.this.m9351a(false, dVar, (AbstractC19894d) null);
                    return 2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public AbstractC19894d m9352a(final AbstractC19894d dVar, final boolean z, final int i) {
            final int j = (!z ? C19792a.this.f60579b.mo8841j() * 2 : 0) + C19792a.this.f60578a.f60741u.f60802l;
            AbstractC19903m.AbstractC19905b<AbstractC19894d, AbstractC19894d> bVar = new AbstractC19903m.AbstractC19905b<AbstractC19894d, AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.4

                /* renamed from: a */
                int f60444a = 0;

                /* renamed from: b */
                AbstractC19894d f60445b;

                /* renamed from: a */
                public AbstractC19894d mo8862b() {
                    return this.f60445b;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public int mo8721a(AbstractC19894d dVar2) {
                    int i2 = this.f60444a;
                    this.f60444a = i2 + 1;
                    if (i2 >= i) {
                        return 1;
                    }
                    AbstractC19911o<?> d = dVar2.m8910d();
                    if (!(d == null || d.mo8833b() == null)) {
                        if (dVar2.f60899z == dVar.f60899z && dVar2.f60862A == dVar.f60862A && dVar2.f60894u == dVar.f60894u && dVar2.f60896w == dVar.f60896w && dVar2.f60890q == dVar.f60890q && dVar2.f60886m.equals(dVar.f60886m) && dVar2.f60889p == dVar.f60889p) {
                            this.f60445b = dVar2;
                            return 1;
                        } else if (z) {
                            return 0;
                        } else {
                            if (!dVar2.m8908f()) {
                                return 1;
                            }
                            if (d.mo8828g()) {
                                return 0;
                            }
                            float e = d.mo8830e() - dVar.f60899z;
                            float f = d.mo8829f() - dVar.f60862A;
                            if (e >= 0.0f) {
                                int i3 = j;
                                if (e <= i3 && f >= 0.0f && f <= i3) {
                                    this.f60445b = dVar2;
                                    return 1;
                                }
                            }
                        }
                    }
                    return 0;
                }
            };
            this.f60432e.mo8870b(bVar);
            return bVar.mo8862b();
        }

        /* renamed from: master.flame.danmaku.a.a$a$a */
        /* loaded from: classes.dex */
        public class HandlerC19800a extends Handler {

            /* renamed from: a */
            public static final int f60454a = 2;

            /* renamed from: b */
            public static final int f60455b = 3;

            /* renamed from: c */
            public static final int f60456c = 4;

            /* renamed from: d */
            public static final int f60457d = 5;

            /* renamed from: e */
            public static final int f60458e = 6;

            /* renamed from: f */
            public static final int f60459f = 7;

            /* renamed from: g */
            public static final int f60460g = 8;

            /* renamed from: h */
            public static final int f60461h = 9;

            /* renamed from: i */
            public static final int f60462i = 16;

            /* renamed from: j */
            public static final int f60463j = 17;

            /* renamed from: k */
            public static final int f60464k = 18;

            /* renamed from: m */
            private static final int f60465m = 1;

            /* renamed from: n */
            private boolean f60467n;

            /* renamed from: o */
            private boolean f60468o;

            /* renamed from: p */
            private boolean f60469p;

            /* renamed from: q */
            private boolean f60470q;

            public HandlerC19800a(Looper looper) {
                super(looper);
            }

            /* renamed from: a */
            public void m9322a() {
                this.f60470q = true;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                switch (i) {
                    case 1:
                        C19794a.this.m9331k();
                        for (int i2 = 0; i2 < 300; i2++) {
                            C19794a.this.f60434g.mo9079a(new C19885f());
                        }
                        break;
                    case 2:
                        m9312b((AbstractC19894d) message.obj);
                        return;
                    case 3:
                        removeMessages(3);
                        boolean z = (C19792a.this.f60582e != null && !C19792a.this.f60586i) || this.f60469p;
                        m9311b(z);
                        if (z) {
                            this.f60469p = false;
                        }
                        if (!(C19792a.this.f60582e == null || C19792a.this.f60586i)) {
                            C19792a.this.f60582e.mo9166a();
                            C19792a.this.f60586i = true;
                            return;
                        }
                        return;
                    case 4:
                        C19794a.this.m9329m();
                        return;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            long longValue = l.longValue();
                            long j = C19792a.this.f60423p.f60900a;
                            C19792a.this.f60423p.m8896a(longValue);
                            this.f60469p = true;
                            long f = C19794a.this.m9339f();
                            if (longValue > j || f - longValue > C19792a.this.f60578a.f60740t.f60816l) {
                                C19794a.this.m9331k();
                            } else {
                                C19794a.this.m9329m();
                            }
                            m9311b(true);
                            m9308d();
                            return;
                        }
                        return;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.f60467n = true;
                        C19794a.this.m9332j();
                        C19794a.this.m9330l();
                        getLooper().quit();
                        return;
                    case 7:
                        C19794a.this.m9332j();
                        C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a - C19792a.this.f60578a.f60740t.f60816l);
                        this.f60469p = true;
                        return;
                    case 8:
                        C19794a.this.m9331k();
                        C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a);
                        return;
                    case 9:
                        C19794a.this.m9331k();
                        C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a);
                        C19792a.this.mo9170f();
                        return;
                    default:
                        switch (i) {
                            case 16:
                                break;
                            case 17:
                                AbstractC19894d dVar = (AbstractC19894d) message.obj;
                                if (dVar != null) {
                                    AbstractC19911o<?> d = dVar.m8910d();
                                    if (!((dVar.f60880S & 1) != 0) && d != null && d.mo8833b() != null && !d.mo8828g()) {
                                        dVar.f60869H = C19863a.m9107a(dVar, C19792a.this.f60579b, (C19885f) dVar.f60869H, C19792a.this.f60578a.f60741u.f60798h);
                                        C19794a.this.m9354a(dVar, 0, true);
                                        return;
                                    } else if (dVar.f60870I) {
                                        C19794a.this.m9344c(dVar);
                                        m9318a(dVar);
                                        return;
                                    } else {
                                        if (d != null && d.mo8828g()) {
                                            d.mo8832c();
                                        }
                                        C19794a.this.m9351a(true, dVar, (AbstractC19894d) null);
                                        m9312b(dVar);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            case 18:
                                this.f60470q = false;
                                return;
                            default:
                                return;
                        }
                }
                long f2 = m9306f();
                if (f2 <= 0) {
                    f2 = C19792a.this.f60578a.f60740t.f60816l / 2;
                }
                sendEmptyMessageDelayed(16, f2);
            }

            /* renamed from: f */
            private long m9306f() {
                if (C19792a.this.f60423p.f60900a <= C19792a.this.f60584g.f60900a - C19792a.this.f60578a.f60740t.f60816l) {
                    if (C19792a.this.f60578a.f60741u.f60800j != -1) {
                        C19794a.this.m9331k();
                    }
                    C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float d = C19794a.this.m9343d();
                AbstractC19894d c = C19794a.this.f60432e.mo8869c();
                long s = c != null ? c.m8900s() - C19792a.this.f60584g.f60900a : 0L;
                long j = C19792a.this.f60578a.f60740t.f60816l * 2;
                if (d < 0.6f && s > C19792a.this.f60578a.f60740t.f60816l) {
                    C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                } else if (d > 0.4f && s < (-j)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                } else if (d >= 0.9f) {
                    return 0L;
                } else {
                    long j2 = C19792a.this.f60423p.f60900a - C19792a.this.f60584g.f60900a;
                    if (c != null && c.m8908f() && j2 < (-C19792a.this.f60578a.f60740t.f60816l)) {
                        C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a);
                        sendEmptyMessage(8);
                        sendEmptyMessage(3);
                        return 0L;
                    } else if (j2 > j) {
                        return 0L;
                    } else {
                        removeMessages(3);
                        sendEmptyMessage(3);
                        return 0L;
                    }
                }
            }

            /* renamed from: a */
            private void m9317a(AbstractC19894d dVar, C19885f fVar) {
                if (fVar == null) {
                    fVar = (C19885f) dVar.f60869H;
                }
                dVar.f60869H = null;
                if (fVar != null) {
                    fVar.mo8832c();
                    C19794a.this.f60434g.mo9079a(fVar);
                }
            }

            /* renamed from: g */
            private void m9305g() {
                AbstractC19903m mVar;
                try {
                    long j = C19792a.this.f60584g.f60900a;
                    mVar = C19792a.this.f60580c.mo8877a(j - C19792a.this.f60578a.f60740t.f60816l, (C19792a.this.f60578a.f60740t.f60816l * 2) + j);
                } catch (Exception unused) {
                    mVar = null;
                }
                if (mVar != null && !mVar.mo8866e()) {
                    mVar.mo8870b(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.a.1
                        /* renamed from: a */
                        public int mo8721a(AbstractC19894d dVar) {
                            if (HandlerC19800a.this.f60467n || HandlerC19800a.this.f60470q) {
                                return 1;
                            }
                            if (!dVar.m8905i()) {
                                C19792a.this.f60578a.f60739s.m9298a(dVar, 0, 0, null, true, C19792a.this.f60578a);
                            }
                            if (dVar.m8904j()) {
                                return 0;
                            }
                            if (!dVar.m8916b()) {
                                dVar.mo8819a((AbstractC19910n) C19792a.this.f60579b, true);
                            }
                            if (!dVar.m8912c()) {
                                dVar.m8913b(C19792a.this.f60579b, true);
                            }
                            return 0;
                        }
                    });
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
                r19.f60466l.f60435h.f60423p.m8896a(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
                return 0;
             */
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private long m9311b(final boolean r20) {
                /*
                    Method dump skipped, instructions count: 235
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: master.flame.danmaku.p514a.C19792a.C19794a.HandlerC19800a.m9311b(boolean):long");
            }

            /* renamed from: a */
            public boolean m9318a(AbstractC19894d dVar) {
                C19885f fVar;
                if (!dVar.m8916b()) {
                    dVar.mo8819a((AbstractC19910n) C19792a.this.f60579b, true);
                }
                try {
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    fVar = C19863a.m9107a(dVar, C19792a.this.f60579b, C19794a.this.f60434g.mo9080a(), C19792a.this.f60578a.f60741u.f60798h);
                    dVar.f60869H = fVar;
                    return true;
                } catch (Exception unused3) {
                    if (fVar != null) {
                        C19794a.this.f60434g.mo9079a(fVar);
                    }
                    dVar.f60869H = null;
                    return false;
                } catch (OutOfMemoryError unused4) {
                    if (fVar != null) {
                        C19794a.this.f60434g.mo9079a(fVar);
                    }
                    dVar.f60869H = null;
                    return false;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public byte m9316a(AbstractC19894d dVar, boolean z) {
                C19885f fVar;
                if (!dVar.m8916b()) {
                    dVar.mo8819a((AbstractC19910n) C19792a.this.f60579b, true);
                }
                try {
                    AbstractC19894d a = C19794a.this.m9352a(dVar, true, C19792a.this.f60578a.f60741u.f60803m);
                    fVar = a != null ? (C19885f) a.f60869H : null;
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    if (fVar != null) {
                        fVar.mo8827h();
                        dVar.f60869H = fVar;
                        C19792a.this.f60422o.m9354a(dVar, 0, z);
                        return (byte) 0;
                    }
                    AbstractC19894d a2 = C19794a.this.m9352a(dVar, false, C19792a.this.f60578a.f60741u.f60804n);
                    if (a2 != null) {
                        fVar = (C19885f) a2.f60869H;
                    }
                    if (fVar != null) {
                        a2.f60869H = null;
                        dVar.f60869H = C19863a.m9107a(dVar, C19792a.this.f60579b, fVar, C19792a.this.f60578a.f60741u.f60798h);
                        C19792a.this.f60422o.m9354a(dVar, 0, z);
                        return (byte) 0;
                    }
                    int a3 = C19863a.m9111a((int) dVar.f60899z, (int) dVar.f60862A, C19792a.this.f60578a.f60741u.f60798h / 8);
                    if (a3 * 2 > C19792a.this.f60421n) {
                        return (byte) 1;
                    }
                    if (z || C19794a.this.f60437k + a3 <= C19794a.this.f60436j) {
                        C19885f a4 = C19863a.m9107a(dVar, C19792a.this.f60579b, C19794a.this.f60434g.mo9080a(), C19792a.this.f60578a.f60741u.f60798h);
                        dVar.f60869H = a4;
                        boolean a5 = C19792a.this.f60422o.m9354a(dVar, C19794a.this.m9347b(dVar), z);
                        if (!a5) {
                            m9317a(dVar, a4);
                        }
                        return !a5 ? 1 : 0 ? (byte) 1 : (byte) 0;
                    }
                    C19792a.this.f60422o.m9362a(a3, false);
                    return (byte) 1;
                } catch (Exception unused3) {
                    m9317a(dVar, fVar);
                    return (byte) 1;
                } catch (OutOfMemoryError unused4) {
                    m9317a(dVar, fVar);
                    return (byte) 1;
                }
            }

            /* renamed from: b */
            private final void m9312b(AbstractC19894d dVar) {
                if (dVar.m8908f()) {
                    return;
                }
                if (dVar.m8900s() > C19792a.this.f60423p.f60900a + C19792a.this.f60578a.f60740t.f60816l && !dVar.f60870I) {
                    return;
                }
                if (dVar.f60898y != 0 || !dVar.m8904j()) {
                    AbstractC19911o<?> d = dVar.m8910d();
                    if (d == null || d.mo8833b() == null) {
                        m9316a(dVar, true);
                    }
                }
            }

            /* renamed from: b */
            public void m9314b() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, C19792a.this.f60578a.f60740t.f60816l);
            }

            /* renamed from: c */
            public void m9310c() {
                this.f60467n = true;
                sendEmptyMessage(6);
            }

            /* renamed from: d */
            public void m9308d() {
                sendEmptyMessage(18);
                this.f60467n = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, C19792a.this.f60578a.f60740t.f60816l);
            }

            /* renamed from: e */
            public boolean m9307e() {
                return this.f60467n;
            }

            /* renamed from: a */
            public void m9321a(long j) {
                removeMessages(3);
                this.f60469p = true;
                sendEmptyMessage(18);
                C19792a.this.f60423p.m8896a(C19792a.this.f60584g.f60900a + j);
                sendEmptyMessage(3);
            }

            /* renamed from: a */
            public void m9315a(boolean z) {
                this.f60468o = !z;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m9362a(final int i, final boolean z) {
            this.f60432e.mo8870b(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.a.a.5
                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    if (C19794a.this.f60440n || C19794a.this.f60437k + i <= C19794a.this.f60436j) {
                        return 1;
                    }
                    if (!dVar.m8908f() && !dVar.m8904j()) {
                        return z ? 1 : 0;
                    }
                    C19794a.this.m9351a(false, dVar, (AbstractC19894d) null);
                    return 2;
                }
            });
        }

        /* renamed from: f */
        public long m9339f() {
            AbstractC19894d c;
            C19884e eVar = this.f60432e;
            if (eVar == null || eVar.mo8878a() <= 0 || (c = this.f60432e.mo8869c()) == null) {
                return 0L;
            }
            return c.m8900s();
        }

        /* renamed from: b */
        public void m9349b(long j) {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.m9321a(j);
            }
        }

        /* renamed from: g */
        public void m9337g() {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.removeMessages(3);
                this.f60439m.removeMessages(18);
                this.f60439m.m9322a();
                this.f60439m.removeMessages(7);
                this.f60439m.sendEmptyMessage(7);
            }
        }

        /* renamed from: h */
        public void m9335h() {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.removeMessages(9);
                this.f60439m.sendEmptyMessage(9);
            }
        }

        /* renamed from: i */
        public void m9333i() {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.removeMessages(4);
                this.f60439m.sendEmptyMessage(4);
            }
        }

        /* renamed from: a */
        public void m9360a(Runnable runnable) {
            HandlerC19800a aVar = this.f60439m;
            if (aVar != null) {
                aVar.post(runnable);
            }
        }
    }

    @Override // master.flame.danmaku.p514a.C19825e
    /* renamed from: a */
    public boolean mo9195a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        C19794a aVar;
        C19794a aVar2;
        if (!super.m9191b(danmakuContext, danmakuConfigTag, objArr)) {
            if (DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag)) {
                this.f60579b.mo8852b(this.f60578a.f60723c);
                mo9170f();
            } else if (danmakuConfigTag.isVisibilityRelatedTag()) {
                if (objArr != null && objArr.length > 0 && objArr[0] != null && ((!(objArr[0] instanceof Boolean) || ((Boolean) objArr[0]).booleanValue()) && (aVar2 = this.f60422o) != null)) {
                    aVar2.m9349b(0L);
                }
                mo9170f();
            } else if (DanmakuContext.DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag)) {
                if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag)) {
                    this.f60579b.mo8852b(this.f60578a.f60723c);
                }
                C19794a aVar3 = this.f60422o;
                if (aVar3 != null) {
                    aVar3.m9337g();
                    this.f60422o.m9349b(-this.f60578a.f60740t.f60816l);
                }
            } else {
                C19794a aVar4 = this.f60422o;
                if (aVar4 != null) {
                    aVar4.m9335h();
                    this.f60422o.m9349b(0L);
                }
            }
        }
        if (this.f60582e == null || (aVar = this.f60422o) == null) {
            return true;
        }
        aVar.m9360a(new Runnable() { // from class: master.flame.danmaku.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                C19792a.this.f60582e.mo9162c();
            }
        });
        return true;
    }
}
