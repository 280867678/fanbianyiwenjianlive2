package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.p020tv.cjump.jni.NativeBitmapFactory;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbstractC5857k;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDrawingCache;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCachePoolManager;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Pool;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Pools;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.C5885b;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.a */
/* loaded from: classes2.dex */
public class CacheManagingDrawTask extends DrawTask {

    /* renamed from: u */
    public int f19181u;

    /* renamed from: v */
    public C5821b f19182v;

    /* renamed from: w */
    public DanmakuTimer f19183w;

    /* renamed from: x */
    public final Object f19184x = new Object();

    /* renamed from: y */
    public int f19185y;

    /* compiled from: CacheManagingDrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$a */
    /* loaded from: classes2.dex */
    public class RunnableC5820a implements Runnable {
        public RunnableC5820a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CacheManagingDrawTask.this.f19286e.mo2481c();
        }
    }

    /* compiled from: CacheManagingDrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b */
    /* loaded from: classes2.dex */
    public class C5821b implements AbstractC5857k {

        /* renamed from: a */
        public HandlerThread f19187a;

        /* renamed from: e */
        public int f19191e;

        /* renamed from: g */
        public int f19193g;

        /* renamed from: h */
        public HandlerC5827f f19194h;

        /* renamed from: b */
        public Danmakus f19188b = new Danmakus();

        /* renamed from: c */
        public DrawingCachePoolManager f19189c = new DrawingCachePoolManager();

        /* renamed from: d */
        public Pool<DrawingCache> f19190d = Pools.m2288a(this.f19189c, 800);

        /* renamed from: i */
        public boolean f19195i = false;

        /* renamed from: f */
        public int f19192f = 0;

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$a */
        /* loaded from: classes2.dex */
        public class C5822a extends IDanmakus.AbstractC5860c<BaseDanmaku> {
            public C5822a() {
            }

            /* renamed from: a */
            public int mo2219a(BaseDanmaku dVar) {
                C5821b.this.m2664a(true, dVar, (BaseDanmaku) null);
                return 0;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$b */
        /* loaded from: classes2.dex */
        public class C5823b extends IDanmakus.AbstractC5860c<BaseDanmaku> {
            public C5823b() {
            }

            /* renamed from: a */
            public int mo2219a(BaseDanmaku dVar) {
                if (!dVar.m2454q()) {
                    return 0;
                }
                C5821b.this.m2664a(true, dVar, (BaseDanmaku) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$c */
        /* loaded from: classes2.dex */
        public class C5824c extends IDanmakus.AbstractC5860c<BaseDanmaku> {
            public C5824c() {
            }

            /* renamed from: a */
            public int mo2219a(BaseDanmaku dVar) {
                if (!dVar.m2452t()) {
                    return 1;
                }
                IDrawingCache<?> nVar = dVar.f19345x;
                if (CacheManagingDrawTask.this.f19282a.f8467p.f19452c == -1 && nVar != null && !nVar.mo2322d() && nVar.size() / CacheManagingDrawTask.this.f19181u < CacheManagingDrawTask.this.f19282a.f8467p.f19453d) {
                    return 0;
                }
                if (!C5821b.this.f19195i) {
                    synchronized (CacheManagingDrawTask.this.f19184x) {
                        try {
                            try {
                                CacheManagingDrawTask.this.f19184x.wait(30L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                                return 1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                C5821b.this.m2664a(false, dVar, (BaseDanmaku) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$d */
        /* loaded from: classes2.dex */
        public class C5825d extends IDanmakus.AbstractC5859b<BaseDanmaku, BaseDanmaku> {

            /* renamed from: a */
            public int f19200a = 0;

            /* renamed from: b */
            public BaseDanmaku f19201b;

            /* renamed from: c */
            public final /* synthetic */ int f19202c;

            /* renamed from: d */
            public final /* synthetic */ BaseDanmaku f19203d;

            /* renamed from: e */
            public final /* synthetic */ boolean f19204e;

            /* renamed from: f */
            public final /* synthetic */ int f19205f;

            public C5825d(C5821b bVar, int i, BaseDanmaku dVar, boolean z, int i2) {
                this.f19202c = i;
                this.f19203d = dVar;
                this.f19204e = z;
                this.f19205f = i2;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo2219a(BaseDanmaku dVar) {
                int i = this.f19200a;
                this.f19200a = i + 1;
                if (i >= this.f19202c) {
                    return 1;
                }
                IDrawingCache<?> d = dVar.m2464d();
                if (!(d == null || d.get() == null)) {
                    float f = dVar.f19336o;
                    BaseDanmaku dVar2 = this.f19203d;
                    if (f == dVar2.f19336o && dVar.f19337p == dVar2.f19337p && dVar.f19331j == dVar2.f19331j && dVar.f19333l == dVar2.f19333l && dVar.f19327f == dVar2.f19327f && dVar.f19324c.equals(dVar2.f19324c) && dVar.f19326e == this.f19203d.f19326e) {
                        this.f19201b = dVar;
                        return 1;
                    } else if (this.f19204e) {
                        return 0;
                    } else {
                        if (!dVar.m2452t()) {
                            return 1;
                        }
                        if (d.mo2322d()) {
                            return 0;
                        }
                        float e = d.mo2321e() - this.f19203d.f19336o;
                        float c = d.mo2323c() - this.f19203d.f19337p;
                        if (e >= 0.0f) {
                            int i2 = this.f19205f;
                            if (e <= i2 && c >= 0.0f && c <= i2) {
                                this.f19201b = dVar;
                                return 1;
                            }
                        }
                    }
                }
                return 0;
            }

            /* renamed from: c */
            public BaseDanmaku m2637c() {
                return this.f19201b;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$e */
        /* loaded from: classes2.dex */
        public class C5826e extends IDanmakus.AbstractC5860c<BaseDanmaku> {

            /* renamed from: a */
            public final /* synthetic */ int f19206a;

            /* renamed from: b */
            public final /* synthetic */ boolean f19207b;

            public C5826e(int i, boolean z) {
                this.f19206a = i;
                this.f19207b = z;
            }

            /* renamed from: a */
            public int mo2219a(BaseDanmaku dVar) {
                if (C5821b.this.f19195i || C5821b.this.f19192f + this.f19206a <= C5821b.this.f19191e) {
                    return 1;
                }
                if (!dVar.m2452t() && !dVar.m2458m()) {
                    return this.f19207b ? 1 : 0;
                }
                C5821b.this.m2664a(false, dVar, (BaseDanmaku) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$f */
        /* loaded from: classes2.dex */
        public class HandlerC5827f extends Handler {

            /* renamed from: a */
            public boolean f19209a;

            /* renamed from: b */
            public boolean f19210b;

            /* renamed from: c */
            public boolean f19211c;

            /* renamed from: d */
            public boolean f19212d;

            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$f$a */
            /* loaded from: classes2.dex */
            public class C5828a extends IDanmakus.AbstractC5860c<BaseDanmaku> {
                public C5828a() {
                }

                /* renamed from: a */
                public int mo2219a(BaseDanmaku dVar) {
                    if (HandlerC5827f.this.f19209a || HandlerC5827f.this.f19212d) {
                        return 1;
                    }
                    if (!dVar.m2459l()) {
                        DanmakuContext danmakuContext = CacheManagingDrawTask.this.f19282a;
                        danmakuContext.f8465n.m2615a(dVar, 0, 0, null, true, danmakuContext);
                    }
                    if (dVar.m2458m()) {
                        return 0;
                    }
                    if (!dVar.m2456o()) {
                        dVar.mo2427a((IDisplayer) CacheManagingDrawTask.this.f19283b, true);
                    }
                    if (!dVar.m2453r()) {
                        dVar.m2466b(CacheManagingDrawTask.this.f19283b, true);
                    }
                    return 0;
                }
            }

            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$f$b */
            /* loaded from: classes2.dex */
            public class C5829b extends IDanmakus.AbstractC5860c<BaseDanmaku> {

                /* renamed from: a */
                public int f19215a = 0;

                /* renamed from: b */
                public int f19216b = 0;

                /* renamed from: c */
                public final /* synthetic */ BaseDanmaku f19217c;

                /* renamed from: d */
                public final /* synthetic */ boolean f19218d;

                /* renamed from: e */
                public final /* synthetic */ int f19219e;

                /* renamed from: f */
                public final /* synthetic */ long f19220f;

                /* renamed from: g */
                public final /* synthetic */ long f19221g;

                /* renamed from: h */
                public final /* synthetic */ long f19222h;

                public C5829b(BaseDanmaku dVar, boolean z, int i, long j, long j2, long j3) {
                    this.f19217c = dVar;
                    this.f19218d = z;
                    this.f19219e = i;
                    this.f19220f = j;
                    this.f19221g = j2;
                    this.f19222h = j3;
                }

                /* renamed from: a */
                public int mo2219a(BaseDanmaku dVar) {
                    C5821b bVar;
                    if (HandlerC5827f.this.f19209a || HandlerC5827f.this.f19212d || this.f19217c.m2474a() < CacheManagingDrawTask.this.f19288g.f19348a) {
                        return 1;
                    }
                    IDrawingCache<?> d = dVar.m2464d();
                    if (d != null && d.get() != null) {
                        return 0;
                    }
                    if (!this.f19218d && (dVar.m2452t() || !dVar.m2454q())) {
                        return 0;
                    }
                    if (!dVar.m2459l()) {
                        DanmakuContext danmakuContext = CacheManagingDrawTask.this.f19282a;
                        danmakuContext.f8465n.m2615a(dVar, this.f19215a, this.f19219e, null, true, danmakuContext);
                    }
                    if (dVar.f19335n == 0 && dVar.m2458m()) {
                        return 0;
                    }
                    if (dVar.mo2420k() == 1) {
                        int a = (int) ((dVar.m2474a() - this.f19220f) / CacheManagingDrawTask.this.f19282a.f8466o.f19462f);
                        if (this.f19216b == a) {
                            this.f19215a++;
                        } else {
                            this.f19215a = 0;
                            this.f19216b = a;
                        }
                    }
                    if (!this.f19218d && !HandlerC5827f.this.f19210b) {
                        try {
                            synchronized (CacheManagingDrawTask.this.f19184x) {
                                CacheManagingDrawTask.this.f19184x.wait(this.f19221g);
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                            return 1;
                        }
                    }
                    HandlerC5827f.this.m2629a(dVar, false);
                    if (!this.f19218d) {
                        DanmakuFactory dVar2 = CacheManagingDrawTask.this.f19282a.f8466o;
                        if (C5885b.m2236a() - this.f19222h >= bVar.f19193g * 3800) {
                            return 1;
                        }
                    }
                    return 0;
                }
            }

            public HandlerC5827f(Looper looper) {
                super(looper);
            }

            /* renamed from: d */
            public final void m2621d() {
                IDanmakus lVar;
                try {
                    long j = CacheManagingDrawTask.this.f19288g.f19348a;
                    lVar = CacheManagingDrawTask.this.f19284c.mo2338a(j - CacheManagingDrawTask.this.f19282a.f8466o.f19462f, (CacheManagingDrawTask.this.f19282a.f8466o.f19462f * 2) + j);
                } catch (Exception unused) {
                    lVar = null;
                }
                if (lVar != null && !lVar.isEmpty()) {
                    lVar.mo2336a(new C5828a());
                }
            }

            /* renamed from: e */
            public void m2620e() {
                this.f19212d = true;
            }

            /* renamed from: f */
            public void m2619f() {
                sendEmptyMessage(18);
                this.f19209a = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, CacheManagingDrawTask.this.f19282a.f8466o.f19462f);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                switch (i) {
                    case 1:
                        C5821b.this.m2652f();
                        for (int i2 = 0; i2 < 300; i2++) {
                            C5821b.this.f19190d.mo2296a(new DrawingCache());
                        }
                        break;
                    case 2:
                        m2631a((BaseDanmaku) message.obj);
                        return;
                    case 3:
                        removeMessages(3);
                        CacheManagingDrawTask aVar = CacheManagingDrawTask.this;
                        boolean z = (aVar.f19286e != null && !aVar.f19293l) || this.f19211c;
                        m2624b(z);
                        if (z) {
                            this.f19211c = false;
                        }
                        CacheManagingDrawTask aVar2 = CacheManagingDrawTask.this;
                        IDrawTask.AbstractC5856a aVar3 = aVar2.f19286e;
                        if (!(aVar3 == null || aVar2.f19293l)) {
                            aVar3.mo2485a();
                            CacheManagingDrawTask.this.f19293l = true;
                            return;
                        }
                        return;
                    case 4:
                        C5821b.this.m2659c();
                        return;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            long longValue = l.longValue();
                            long j = CacheManagingDrawTask.this.f19183w.f19348a;
                            CacheManagingDrawTask.this.f19183w.m2448b(longValue);
                            this.f19211c = true;
                            long g = C5821b.this.m2650g();
                            if (longValue <= j) {
                                C5821b bVar = C5821b.this;
                                if (g - longValue <= CacheManagingDrawTask.this.f19282a.f8466o.f19462f) {
                                    bVar.m2659c();
                                    m2624b(true);
                                    m2619f();
                                    return;
                                }
                            }
                            C5821b.this.m2652f();
                            m2624b(true);
                            m2619f();
                            return;
                        }
                        return;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.f19209a = true;
                        C5821b.this.m2654e();
                        C5821b.this.m2663b();
                        getLooper().quit();
                        return;
                    case 7:
                        C5821b.this.m2654e();
                        DanmakuTimer fVar = CacheManagingDrawTask.this.f19183w;
                        CacheManagingDrawTask aVar4 = CacheManagingDrawTask.this;
                        fVar.m2448b(aVar4.f19288g.f19348a - aVar4.f19282a.f8466o.f19462f);
                        this.f19211c = true;
                        return;
                    case 8:
                        C5821b.this.m2652f();
                        CacheManagingDrawTask.this.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a);
                        return;
                    case 9:
                        C5821b.this.m2652f();
                        CacheManagingDrawTask.this.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a);
                        CacheManagingDrawTask.this.mo2486e();
                        return;
                    default:
                        switch (i) {
                            case 16:
                                break;
                            case 17:
                                BaseDanmaku dVar = (BaseDanmaku) message.obj;
                                if (dVar != null) {
                                    IDrawingCache<?> d = dVar.m2464d();
                                    if (!((dVar.f19320I & 1) != 0) && d != null && d.get() != null && !d.mo2322d()) {
                                        CacheManagingDrawTask aVar5 = CacheManagingDrawTask.this;
                                        dVar.f19345x = DanmakuUtils.m2241a(dVar, aVar5.f19283b, (DrawingCache) dVar.f19345x, aVar5.f19282a.f8467p.f19450a);
                                        C5821b.this.m2667a(dVar, 0, true);
                                        return;
                                    } else if (dVar.f19346y) {
                                        C5821b.this.m2660b(dVar);
                                        m2625b(dVar);
                                        return;
                                    } else {
                                        if (d != null && d.mo2322d()) {
                                            d.destroy();
                                        }
                                        C5821b.this.m2664a(true, dVar, (BaseDanmaku) null);
                                        m2631a(dVar);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            case 18:
                                this.f19212d = false;
                                return;
                            default:
                                return;
                        }
                }
                long b = m2627b();
                if (b <= 0) {
                    b = CacheManagingDrawTask.this.f19282a.f8466o.f19462f / 2;
                }
                sendEmptyMessageDelayed(16, b);
            }

            /* renamed from: b */
            public final long m2627b() {
                long j = CacheManagingDrawTask.this.f19183w.f19348a;
                C5821b bVar = C5821b.this;
                CacheManagingDrawTask aVar = CacheManagingDrawTask.this;
                long j2 = aVar.f19288g.f19348a;
                DanmakuContext danmakuContext = aVar.f19282a;
                if (j <= j2 - danmakuContext.f8466o.f19462f) {
                    if (danmakuContext.f8467p.f19452c != -1) {
                        bVar.m2652f();
                    }
                    CacheManagingDrawTask.this.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float h = bVar.m2648h();
                BaseDanmaku a = C5821b.this.f19188b.mo2339a();
                long a2 = a != null ? a.m2474a() - CacheManagingDrawTask.this.f19288g.f19348a : 0L;
                CacheManagingDrawTask aVar2 = CacheManagingDrawTask.this;
                long j3 = aVar2.f19282a.f8466o.f19462f;
                long j4 = 2 * j3;
                if (h < 0.6f && a2 > j3) {
                    aVar2.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                } else if (h > 0.4f && a2 < (-j4)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                } else if (h >= 0.9f) {
                    return 0L;
                } else {
                    long j5 = CacheManagingDrawTask.this.f19183w.f19348a - CacheManagingDrawTask.this.f19288g.f19348a;
                    if (a != null && a.m2452t()) {
                        CacheManagingDrawTask aVar3 = CacheManagingDrawTask.this;
                        if (j5 < (-aVar3.f19282a.f8466o.f19462f)) {
                            aVar3.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a);
                            sendEmptyMessage(8);
                            sendEmptyMessage(3);
                            return 0L;
                        }
                    }
                    if (j5 > j4) {
                        return 0L;
                    }
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                }
            }

            /* renamed from: c */
            public void m2623c() {
                this.f19209a = true;
                sendEmptyMessage(6);
            }

            /* renamed from: a */
            public final void m2630a(BaseDanmaku dVar, DrawingCache fVar) {
                if (fVar == null) {
                    fVar = (DrawingCache) dVar.f19345x;
                }
                dVar.f19345x = null;
                if (fVar != null) {
                    fVar.destroy();
                    C5821b.this.f19190d.mo2296a(fVar);
                }
            }

            /* renamed from: a */
            public final byte m2629a(BaseDanmaku dVar, boolean z) {
                DrawingCache fVar;
                if (!dVar.m2456o()) {
                    dVar.mo2427a((IDisplayer) CacheManagingDrawTask.this.f19283b, true);
                }
                try {
                    BaseDanmaku a = C5821b.this.m2666a(dVar, true, CacheManagingDrawTask.this.f19282a.f8467p.f19455f);
                    fVar = a != null ? (DrawingCache) a.f19345x : null;
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    if (fVar != null) {
                        fVar.m2320g();
                        dVar.f19345x = fVar;
                        CacheManagingDrawTask.this.f19182v.m2667a(dVar, 0, z);
                        return (byte) 0;
                    }
                    BaseDanmaku a2 = C5821b.this.m2666a(dVar, false, CacheManagingDrawTask.this.f19282a.f8467p.f19456g);
                    if (a2 != null) {
                        fVar = (DrawingCache) a2.f19345x;
                    }
                    if (fVar != null) {
                        a2.f19345x = null;
                        dVar.f19345x = DanmakuUtils.m2241a(dVar, CacheManagingDrawTask.this.f19283b, fVar, CacheManagingDrawTask.this.f19282a.f8467p.f19450a);
                        CacheManagingDrawTask.this.f19182v.m2667a(dVar, 0, z);
                        return (byte) 0;
                    }
                    int a3 = DanmakuUtils.m2244a((int) dVar.f19336o, (int) dVar.f19337p, CacheManagingDrawTask.this.f19282a.f8467p.f19450a / 8);
                    if (a3 * 2 > CacheManagingDrawTask.this.f19181u) {
                        return (byte) 1;
                    }
                    if (z || C5821b.this.f19192f + a3 <= C5821b.this.f19191e) {
                        DrawingCache a4 = DanmakuUtils.m2241a(dVar, CacheManagingDrawTask.this.f19283b, C5821b.this.f19190d.acquire(), CacheManagingDrawTask.this.f19282a.f8467p.f19450a);
                        dVar.f19345x = a4;
                        boolean a5 = CacheManagingDrawTask.this.f19182v.m2667a(dVar, C5821b.this.m2657c(dVar), z);
                        if (!a5) {
                            m2630a(dVar, a4);
                        }
                        return !a5 ? 1 : 0 ? (byte) 1 : (byte) 0;
                    }
                    CacheManagingDrawTask.this.f19182v.m2674a(a3, false);
                    return (byte) 1;
                } catch (Exception unused3) {
                    m2630a(dVar, fVar);
                    return (byte) 1;
                } catch (OutOfMemoryError unused4) {
                    m2630a(dVar, fVar);
                    return (byte) 1;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
                r19.f19213e.f19196j.f19183w.m2448b(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
                return 0;
             */
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final long m2624b(boolean z) {
                m2621d();
                long j = CacheManagingDrawTask.this.f19183w.f19348a - 30;
                C5821b bVar = C5821b.this;
                long j2 = j + (CacheManagingDrawTask.this.f19282a.f8466o.f19462f * bVar.f19193g);
                long j3 = 0;
                if (j2 < CacheManagingDrawTask.this.f19288g.f19348a) {
                    return 0L;
                }
                long a = C5885b.m2236a();
                IDanmakus lVar = null;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    try {
                        lVar = CacheManagingDrawTask.this.f19284c.mo2338a(j, j2);
                    } catch (Exception unused) {
                        C5885b.m2235a(10L);
                        z2 = true;
                    }
                    i++;
                    if (i >= 3 || lVar != null || !z2) {
                        break;
                    }
                    z2 = z2;
                    lVar = lVar;
                }
                BaseDanmaku a2 = lVar.mo2339a();
                BaseDanmaku c = lVar.mo2329c();
                if (a2 == null || c == null) {
                    CacheManagingDrawTask.this.f19183w.m2448b(j2);
                    return 0L;
                }
                long a3 = a2.m2474a();
                CacheManagingDrawTask aVar = CacheManagingDrawTask.this;
                long j4 = a3 - aVar.f19288g.f19348a;
                long min = Math.min(100L, j4 < 0 ? 30L : ((j4 * 10) / aVar.f19282a.f8466o.f19462f) + 30);
                if (!z) {
                    j3 = min;
                }
                lVar.mo2336a(new C5829b(c, z, lVar.size(), j, j3, a));
                long a4 = C5885b.m2236a() - a;
                CacheManagingDrawTask.this.f19183w.m2448b(j2);
                return a4;
            }

            /* renamed from: a */
            public final void m2631a(BaseDanmaku dVar) {
                if (dVar.m2452t()) {
                    return;
                }
                if (dVar.m2474a() > CacheManagingDrawTask.this.f19183w.f19348a + CacheManagingDrawTask.this.f19282a.f8466o.f19462f && !dVar.f19346y) {
                    return;
                }
                if (dVar.f19335n != 0 || !dVar.m2458m()) {
                    IDrawingCache<?> d = dVar.m2464d();
                    if (d == null || d.get() == null) {
                        m2629a(dVar, true);
                    }
                }
            }

            /* renamed from: a */
            public void m2635a() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, CacheManagingDrawTask.this.f19282a.f8466o.f19462f);
            }

            /* renamed from: a */
            public void m2634a(long j) {
                removeMessages(3);
                this.f19211c = true;
                sendEmptyMessage(18);
                CacheManagingDrawTask.this.f19183w.m2448b(CacheManagingDrawTask.this.f19288g.f19348a + j);
                sendEmptyMessage(3);
            }

            /* renamed from: b */
            public boolean m2625b(BaseDanmaku dVar) {
                DrawingCache fVar;
                if (!dVar.m2456o()) {
                    dVar.mo2427a((IDisplayer) CacheManagingDrawTask.this.f19283b, true);
                }
                try {
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    fVar = DanmakuUtils.m2241a(dVar, CacheManagingDrawTask.this.f19283b, C5821b.this.f19190d.acquire(), CacheManagingDrawTask.this.f19282a.f8467p.f19450a);
                    dVar.f19345x = fVar;
                    return true;
                } catch (Exception unused3) {
                    if (fVar != null) {
                        C5821b.this.f19190d.mo2296a(fVar);
                    }
                    dVar.f19345x = null;
                    return false;
                } catch (OutOfMemoryError unused4) {
                    if (fVar != null) {
                        C5821b.this.f19190d.mo2296a(fVar);
                    }
                    dVar.f19345x = null;
                    return false;
                }
            }

            /* renamed from: a */
            public void m2628a(boolean z) {
                this.f19210b = !z;
            }
        }

        public C5821b(int i, int i2) {
            this.f19193g = 3;
            this.f19191e = i;
            this.f19193g = i2;
        }

        /* renamed from: i */
        public void m2646i() {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.removeMessages(3);
                this.f19194h.removeMessages(18);
                this.f19194h.m2620e();
                this.f19194h.removeMessages(7);
                this.f19194h.sendEmptyMessage(7);
            }
        }

        /* renamed from: j */
        public void m2645j() {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.removeMessages(4);
                this.f19194h.sendEmptyMessage(4);
            }
        }

        /* renamed from: k */
        public void m2644k() {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.removeMessages(9);
                this.f19194h.sendEmptyMessage(9);
            }
        }

        /* renamed from: l */
        public void m2643l() {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.m2619f();
            } else {
                m2676a();
            }
        }

        /* renamed from: b */
        public void m2662b(long j) {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.m2620e();
                this.f19194h.removeMessages(3);
                this.f19194h.obtainMessage(5, Long.valueOf(j)).sendToTarget();
            }
        }

        /* renamed from: c */
        public int m2657c(BaseDanmaku dVar) {
            IDrawingCache<?> nVar = dVar.f19345x;
            if (nVar == null || nVar.mo2322d()) {
                return 0;
            }
            return dVar.f19345x.size();
        }

        /* renamed from: d */
        public void m2656d() {
            this.f19195i = true;
            synchronized (CacheManagingDrawTask.this.f19184x) {
                CacheManagingDrawTask.this.f19184x.notifyAll();
            }
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.removeCallbacksAndMessages(null);
                this.f19194h.m2623c();
                this.f19194h = null;
            }
            HandlerThread handlerThread = this.f19187a;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.f19187a.quit();
                this.f19187a = null;
            }
        }

        /* renamed from: e */
        public final void m2654e() {
            Danmakus eVar = this.f19188b;
            if (eVar != null) {
                eVar.mo2336a(new C5822a());
                this.f19188b.clear();
            }
            this.f19192f = 0;
        }

        /* renamed from: f */
        public final void m2652f() {
            Danmakus eVar = this.f19188b;
            if (eVar != null) {
                eVar.mo2336a(new C5823b());
            }
        }

        /* renamed from: g */
        public long m2650g() {
            BaseDanmaku a;
            Danmakus eVar = this.f19188b;
            if (eVar == null || eVar.size() <= 0 || (a = this.f19188b.mo2339a()) == null) {
                return 0L;
            }
            return a.m2474a();
        }

        /* renamed from: h */
        public float m2648h() {
            int i = this.f19191e;
            if (i == 0) {
                return 0.0f;
            }
            return this.f19192f / i;
        }

        /* renamed from: c */
        public final void m2659c() {
            this.f19188b.mo2336a(new C5824c());
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbstractC5857k
        /* renamed from: a */
        public void mo2436a(BaseDanmaku dVar) {
            if (this.f19194h == null) {
                return;
            }
            if (!dVar.f19346y || !dVar.f19347z) {
                this.f19194h.obtainMessage(2, dVar).sendToTarget();
            } else if (!dVar.m2452t()) {
                this.f19194h.m2625b(dVar);
            }
        }

        /* renamed from: b */
        public final long m2660b(BaseDanmaku dVar) {
            IDrawingCache<?> nVar = dVar.f19345x;
            if (nVar == null) {
                return 0L;
            }
            if (nVar.mo2322d()) {
                nVar.mo2324b();
                dVar.f19345x = null;
                return 0L;
            }
            long c = m2657c(dVar);
            nVar.destroy();
            dVar.f19345x = null;
            return c;
        }

        /* renamed from: a */
        public void m2676a() {
            this.f19195i = false;
            if (this.f19187a == null) {
                this.f19187a = new HandlerThread("DFM Cache-Building Thread");
                this.f19187a.start();
            }
            if (this.f19194h == null) {
                this.f19194h = new HandlerC5827f(this.f19187a.getLooper());
            }
            this.f19194h.m2635a();
        }

        /* renamed from: b */
        public final void m2663b() {
            while (true) {
                DrawingCache acquire = this.f19190d.acquire();
                if (acquire != null) {
                    acquire.destroy();
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public void m2675a(int i) {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                fVar.m2628a(z);
            }
        }

        /* renamed from: a */
        public void m2664a(boolean z, BaseDanmaku dVar, BaseDanmaku dVar2) {
            IDrawingCache<?> d = dVar.m2464d();
            if (d != null) {
                long b = m2660b(dVar);
                if (dVar.m2452t()) {
                    CacheManagingDrawTask.this.f19282a.m14131a().mo2378j().mo2304a(dVar);
                }
                if (b > 0) {
                    this.f19192f = (int) (this.f19192f - b);
                    this.f19190d.mo2296a((DrawingCache) d);
                }
            }
        }

        /* renamed from: a */
        public final boolean m2667a(BaseDanmaku dVar, int i, boolean z) {
            if (i > 0) {
                m2674a(i, z);
            }
            this.f19188b.mo2327c(dVar);
            this.f19192f += i;
            return true;
        }

        /* renamed from: a */
        public final BaseDanmaku m2666a(BaseDanmaku dVar, boolean z, int i) {
            C5825d dVar2 = new C5825d(this, i, dVar, z, (!z ? CacheManagingDrawTask.this.f19283b.mo2395b() * 2 : 0) + CacheManagingDrawTask.this.f19282a.f8467p.f19454e);
            this.f19188b.mo2336a(dVar2);
            return (BaseDanmaku) dVar2.m2637c();
        }

        /* renamed from: a */
        public final void m2674a(int i, boolean z) {
            this.f19188b.mo2336a(new C5826e(i, z));
        }

        /* renamed from: a */
        public void m2673a(long j) {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.m2634a(j);
            }
        }

        /* renamed from: a */
        public void m2665a(Runnable runnable) {
            HandlerC5827f fVar = this.f19194h;
            if (fVar != null) {
                fVar.post(runnable);
            }
        }
    }

    public CacheManagingDrawTask(DanmakuTimer fVar, DanmakuContext danmakuContext, IDrawTask.AbstractC5856a aVar) {
        super(fVar, danmakuContext, aVar);
        this.f19181u = 2;
        NativeBitmapFactory.m14053b();
        this.f19181u = (int) Math.max(4194304.0f, ((float) Runtime.getRuntime().maxMemory()) * danmakuContext.f8467p.f19451b);
        this.f19182v = new C5821b(this.f19181u, 3);
        this.f19287f.mo2268a(this.f19182v);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    public void prepare() {
        BaseDanmakuParser aVar = this.f19285d;
        if (aVar != null) {
            m2510b(aVar);
            this.f19182v.m2676a();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    public void start() {
        super.start();
        NativeBitmapFactory.m14053b();
        C5821b bVar = this.f19182v;
        if (bVar == null) {
            this.f19182v = new C5821b(this.f19181u, 3);
            this.f19182v.m2676a();
            this.f19287f.mo2268a(this.f19182v);
            return;
        }
        bVar.m2643l();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask
    /* renamed from: a */
    public void mo2516a(DanmakuTimer fVar) {
        this.f19288g = fVar;
        this.f19183w = new DanmakuTimer();
        this.f19183w.m2448b(fVar.f19348a);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask
    /* renamed from: b */
    public void mo2511b(BaseDanmaku dVar) {
        super.mo2511b(dVar);
        C5821b bVar = this.f19182v;
        if (bVar != null) {
            int i = this.f19185y + 1;
            this.f19185y = i;
            if (i > 5) {
                bVar.m2645j();
                this.f19185y = 0;
                return;
            }
            return;
        }
        IDrawingCache<?> d = dVar.m2464d();
        if (d != null) {
            if (d.mo2322d()) {
                d.mo2324b();
            } else {
                d.destroy();
            }
            dVar.f19345x = null;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: c */
    public void mo2489c() {
        super.mo2489c();
        m2509f();
        this.f19287f.mo2268a((AbstractC5857k) null);
        C5821b bVar = this.f19182v;
        if (bVar != null) {
            bVar.m2656d();
            this.f19182v = null;
        }
        NativeBitmapFactory.m14051c();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2493a(BaseDanmaku dVar) {
        super.mo2493a(dVar);
        C5821b bVar = this.f19182v;
        if (bVar != null) {
            bVar.mo2436a(dVar);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public IRenderer.C5872b mo2494a(AbsDisplayer bVar) {
        C5821b bVar2;
        IRenderer.C5872b a = super.mo2494a(bVar);
        synchronized (this.f19184x) {
            this.f19184x.notify();
        }
        if (!(a == null || (bVar2 = this.f19182v) == null || a.f19517k - a.f19518l >= -20)) {
            bVar2.m2645j();
            this.f19182v.m2673a(-this.f19282a.f8466o.f19462f);
        }
        return a;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask
    /* renamed from: b */
    public boolean mo2512b(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        C5821b bVar;
        C5821b bVar2;
        if (!super.m2518a(danmakuContext, danmakuConfigTag, objArr)) {
            if (DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag)) {
                this.f19283b.mo2411a(this.f19282a.f8454c);
                mo2486e();
            } else if (danmakuConfigTag.isVisibilityRelatedTag()) {
                if (objArr != null && objArr.length > 0 && objArr[0] != null && ((!(objArr[0] instanceof Boolean) || ((Boolean) objArr[0]).booleanValue()) && (bVar2 = this.f19182v) != null)) {
                    bVar2.m2673a(0L);
                }
                mo2486e();
            } else if (DanmakuContext.DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag)) {
                if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag)) {
                    this.f19283b.mo2411a(this.f19282a.f8454c);
                }
                C5821b bVar3 = this.f19182v;
                if (bVar3 != null) {
                    bVar3.m2646i();
                    this.f19182v.m2673a(-this.f19282a.f8466o.f19462f);
                }
            } else {
                C5821b bVar4 = this.f19182v;
                if (bVar4 != null) {
                    bVar4.m2644k();
                    this.f19182v.m2673a(0L);
                }
            }
        }
        if (this.f19286e == null || (bVar = this.f19182v) == null) {
            return true;
        }
        bVar.m2665a(new RunnableC5820a());
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2496a(long j) {
        super.mo2496a(j);
        if (this.f19182v == null) {
            start();
        }
        this.f19182v.m2662b(j);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2497a(int i) {
        super.mo2497a(i);
        C5821b bVar = this.f19182v;
        if (bVar != null) {
            bVar.m2675a(i);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawTask, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask
    /* renamed from: a */
    public void mo2495a(long j, long j2, long j3) {
        super.mo2495a(j, j2, j3);
        C5821b bVar = this.f19182v;
        if (bVar != null) {
            bVar.m2662b(j2);
        }
    }
}
