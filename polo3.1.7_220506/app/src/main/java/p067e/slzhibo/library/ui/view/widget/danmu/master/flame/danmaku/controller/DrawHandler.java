package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.p020tv.cjump.jni.DeviceUtils;
import java.util.LinkedList;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDanmakuSync;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.C5885b;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.c */
/* loaded from: classes2.dex */
public class DrawHandler extends Handler {

    /* renamed from: B */
    public boolean f19245B;

    /* renamed from: a */
    public DanmakuContext f19246a;

    /* renamed from: b */
    public Choreographer$FrameCallbackC5848e f19247b;

    /* renamed from: e */
    public long f19250e;

    /* renamed from: f */
    public boolean f19251f;

    /* renamed from: g */
    public AbstractC5847d f19252g;

    /* renamed from: i */
    public BaseDanmakuParser f19254i;

    /* renamed from: j */
    public IDrawTask f19255j;

    /* renamed from: k */
    public IDanmakuViewController f19256k;

    /* renamed from: l */
    public boolean f19257l;

    /* renamed from: m */
    public AbsDisplayer f19258m;

    /* renamed from: p */
    public UpdateThread f19261p;

    /* renamed from: q */
    public boolean f19262q;

    /* renamed from: u */
    public long f19266u;

    /* renamed from: v */
    public boolean f19267v;

    /* renamed from: w */
    public long f19268w;

    /* renamed from: x */
    public long f19269x;

    /* renamed from: y */
    public boolean f19270y;

    /* renamed from: z */
    public boolean f19271z;

    /* renamed from: c */
    public long f19248c = 0;

    /* renamed from: d */
    public boolean f19249d = true;

    /* renamed from: h */
    public DanmakuTimer f19253h = new DanmakuTimer();

    /* renamed from: n */
    public final IRenderer.C5872b f19259n = new IRenderer.C5872b();

    /* renamed from: o */
    public LinkedList<Long> f19260o = new LinkedList<>();

    /* renamed from: r */
    public long f19263r = 30;

    /* renamed from: s */
    public long f19264s = 60;

    /* renamed from: t */
    public long f19265t = 16;

    /* renamed from: A */
    public boolean f19244A = true ^ DeviceUtils.m14060f();

    /* compiled from: DrawHandler.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC5844a implements Runnable {
        public RunnableC5844a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DrawHandler.this.f19248c = 0L;
            DrawHandler.this.f19251f = true;
            if (DrawHandler.this.f19252g != null) {
                DrawHandler.this.f19252g.mo2524e();
            }
        }
    }

    /* compiled from: DrawHandler.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$b */
    /* loaded from: classes2.dex */
    public class C5845b extends UpdateThread {
        public C5845b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long a = C5885b.m2236a();
            while (!m2480a() && !DrawHandler.this.f19249d) {
                long a2 = C5885b.m2236a();
                if (DrawHandler.this.f19265t - (C5885b.m2236a() - a) <= 1 || DrawHandler.this.f19245B) {
                    long a3 = DrawHandler.this.m2580a(a2);
                    if (a3 >= 0 || DrawHandler.this.f19245B) {
                        long a4 = DrawHandler.this.f19256k.mo2501a();
                        if (a4 > DrawHandler.this.f19264s) {
                            DrawHandler.this.f19253h.m2449a(a4);
                            DrawHandler.this.f19260o.clear();
                        }
                        if (!DrawHandler.this.f19257l) {
                            DrawHandler.this.m2565b(10000000L);
                        } else if (DrawHandler.this.f19259n.f19522p && DrawHandler.this.f19244A) {
                            long j = DrawHandler.this.f19259n.f19521o - DrawHandler.this.f19253h.f19348a;
                            if (j > 500) {
                                DrawHandler.this.m2547i();
                                DrawHandler.this.m2565b(j - 10);
                            }
                        }
                    } else {
                        C5885b.m2235a(60 - a3);
                    }
                    a = a2;
                } else {
                    C5885b.m2235a(1L);
                }
            }
        }
    }

    /* compiled from: DrawHandler.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5847d {
        /* renamed from: a */
        void mo2527a(BaseDanmaku dVar);

        /* renamed from: a */
        void mo2526a(DanmakuTimer fVar);

        /* renamed from: d */
        void mo2525d();

        /* renamed from: e */
        void mo2524e();
    }

    /* compiled from: DrawHandler.java */
    @TargetApi(16)
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$e */
    /* loaded from: classes2.dex */
    public class Choreographer$FrameCallbackC5848e implements Choreographer.FrameCallback {
        public Choreographer$FrameCallbackC5848e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            DrawHandler.this.sendEmptyMessage(2);
        }

        public /* synthetic */ Choreographer$FrameCallbackC5848e(DrawHandler cVar, RunnableC5844a aVar) {
            this();
        }
    }

    public DrawHandler(Looper looper, IDanmakuViewController gVar, boolean z) {
        super(looper);
        this.f19257l = true;
        m2573a(gVar);
        if (z) {
            m2570a((Long) null);
        } else {
            m2562b(false);
        }
        this.f19257l = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f5  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        Long l;
        IDrawTask hVar;
        boolean z;
        IDanmakuViewController gVar;
        IDrawTask hVar2;
        int i = message.what;
        switch (i) {
            case 1:
                l = (Long) message.obj;
                if (l != null) {
                    this.f19248c = l.longValue();
                } else {
                    this.f19248c = 0L;
                }
                if (i == 4) {
                    this.f19249d = true;
                    m2539m();
                    Long l2 = (Long) message.obj;
                    long longValue = l2.longValue();
                    DanmakuTimer fVar = this.f19253h;
                    this.f19250e -= longValue - fVar.f19348a;
                    fVar.m2448b(l2.longValue());
                    this.f19246a.f8464m.m2440e();
                    IDrawTask hVar3 = this.f19255j;
                    if (hVar3 != null) {
                        hVar3.mo2496a(l2.longValue());
                    }
                    this.f19248c = l2.longValue();
                }
                removeMessages(7);
                this.f19249d = false;
                if (this.f19251f) {
                    this.f19259n.m2270b();
                    this.f19260o.clear();
                    long a = C5885b.m2236a();
                    long j = this.f19248c;
                    this.f19250e = a - j;
                    this.f19253h.m2448b(j);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.f19255j.start();
                    m2547i();
                    this.f19267v = false;
                    IDrawTask hVar4 = this.f19255j;
                    if (hVar4 != null) {
                        hVar4.mo2497a(1);
                        return;
                    }
                    return;
                }
                sendEmptyMessageDelayed(3, 100L);
                return;
            case 2:
                byte b = this.f19246a.f8468q;
                if (b == 0) {
                    m2530r();
                    return;
                } else if (b == 1) {
                    m2528t();
                    return;
                } else if (b == 2) {
                    m2529s();
                    return;
                } else {
                    return;
                }
            case 3:
                removeMessages(7);
                this.f19249d = false;
                if (this.f19251f) {
                }
                break;
            case 4:
                if (i == 4) {
                }
                removeMessages(7);
                this.f19249d = false;
                if (this.f19251f) {
                }
                break;
            case 5:
                this.f19250e = C5885b.m2236a();
                if (this.f19254i == null || !this.f19256k.mo2500b()) {
                    sendEmptyMessageDelayed(5, 100L);
                    return;
                } else {
                    m2569a(new RunnableC5844a());
                    return;
                }
            case 6:
                if (i == 6) {
                    removeCallbacksAndMessages(null);
                }
                this.f19249d = true;
                m2531q();
                this.f19248c = this.f19253h.f19348a;
                if (this.f19262q) {
                    m2547i();
                    m2539m();
                }
                if (this.f19247b != null && Build.VERSION.SDK_INT >= 16) {
                    Choreographer.getInstance().removeFrameCallback(this.f19247b);
                }
                if (i == 6) {
                    IDrawTask hVar5 = this.f19255j;
                    if (hVar5 != null) {
                        hVar5.mo2489c();
                    }
                    BaseDanmakuParser aVar = this.f19254i;
                    if (aVar != null) {
                        aVar.m2278f();
                    }
                    if (getLooper() != Looper.getMainLooper()) {
                        getLooper().quit();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                removeMessages(3);
                removeMessages(2);
                hVar = this.f19255j;
                if (hVar != null) {
                    hVar.mo2497a(2);
                }
                if (i == 6) {
                }
                this.f19249d = true;
                m2531q();
                this.f19248c = this.f19253h.f19348a;
                if (this.f19262q) {
                }
                if (this.f19247b != null) {
                    Choreographer.getInstance().removeFrameCallback(this.f19247b);
                    break;
                }
                if (i == 6) {
                }
                break;
            case 8:
                this.f19257l = true;
                Long l3 = (Long) message.obj;
                IDrawTask hVar6 = this.f19255j;
                if (hVar6 != null) {
                    if (l3 == null) {
                        this.f19253h.m2448b(m2557d());
                        this.f19255j.mo2486e();
                    } else {
                        hVar6.start();
                        this.f19255j.mo2496a(l3.longValue());
                        this.f19255j.mo2486e();
                        z = true;
                        if (this.f19249d && (gVar = this.f19256k) != null) {
                            gVar.mo2501a();
                        }
                        m2547i();
                        if (!z) {
                            return;
                        }
                        l = (Long) message.obj;
                        if (l != null) {
                        }
                        if (i == 4) {
                        }
                        removeMessages(7);
                        this.f19249d = false;
                        if (this.f19251f) {
                        }
                    }
                }
                z = false;
                if (this.f19249d) {
                    gVar.mo2501a();
                }
                m2547i();
                if (!z) {
                }
                l = (Long) message.obj;
                if (l != null) {
                }
                if (i == 4) {
                }
                removeMessages(7);
                this.f19249d = false;
                if (this.f19251f) {
                }
                break;
            case 9:
                this.f19257l = false;
                IDanmakuViewController gVar2 = this.f19256k;
                if (gVar2 != null) {
                    gVar2.clear();
                }
                IDrawTask hVar7 = this.f19255j;
                if (hVar7 != null) {
                    hVar7.mo2486e();
                    this.f19255j.mo2487d();
                }
                Boolean bool = (Boolean) message.obj;
                if (bool.booleanValue() && (hVar2 = this.f19255j) != null) {
                    hVar2.mo2489c();
                }
                if (!bool.booleanValue()) {
                    return;
                }
                removeMessages(3);
                removeMessages(2);
                hVar = this.f19255j;
                if (hVar != null) {
                }
                if (i == 6) {
                }
                this.f19249d = true;
                m2531q();
                this.f19248c = this.f19253h.f19348a;
                if (this.f19262q) {
                }
                if (this.f19247b != null) {
                }
                if (i == 6) {
                }
                break;
            case 10:
                DanmakuContext danmakuContext = this.f19246a;
                danmakuContext.f8466o.m2346a(danmakuContext);
                Boolean bool2 = (Boolean) message.obj;
                if (bool2 != null && bool2.booleanValue()) {
                    this.f19246a.f8464m.m2440e();
                    this.f19246a.f8464m.m2437h();
                    this.f19255j.mo2491b();
                    return;
                }
                return;
            case 11:
                m2547i();
                return;
            case 12:
                if (this.f19249d && this.f19256k != null) {
                    this.f19255j.mo2486e();
                    this.f19256k.mo2501a();
                    m2547i();
                    return;
                }
                return;
            case 13:
                IDrawTask hVar8 = this.f19255j;
                if (hVar8 != null) {
                    hVar8.mo2490b(m2557d());
                    return;
                }
                return;
            case 14:
                IDrawTask hVar9 = this.f19255j;
                if (hVar9 != null) {
                    hVar9.mo2498a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: q */
    public final void m2531q() {
        if (this.f19271z) {
            m2580a(C5885b.m2236a());
        }
    }

    @TargetApi(16)
    /* renamed from: r */
    public final void m2530r() {
        if (!this.f19249d) {
            Choreographer.getInstance().postFrameCallback(this.f19247b);
            if (m2580a(C5885b.m2236a()) < 0) {
                removeMessages(2);
                return;
            }
            long a = this.f19256k.mo2501a();
            removeMessages(2);
            if (a > this.f19264s) {
                this.f19253h.m2449a(a);
                this.f19260o.clear();
            }
            if (!this.f19257l) {
                m2565b(10000000L);
                return;
            }
            IRenderer.C5872b bVar = this.f19259n;
            if (bVar.f19522p && this.f19244A) {
                long j = bVar.f19521o - this.f19253h.f19348a;
                if (j > 500) {
                    m2565b(j - 10);
                }
            }
        }
    }

    /* renamed from: s */
    public final void m2529s() {
        if (!this.f19249d) {
            long a = m2580a(C5885b.m2236a());
            if (a >= 0 || this.f19245B) {
                long a2 = this.f19256k.mo2501a();
                removeMessages(2);
                if (a2 > this.f19264s) {
                    this.f19253h.m2449a(a2);
                    this.f19260o.clear();
                }
                if (!this.f19257l) {
                    m2565b(10000000L);
                    return;
                }
                IRenderer.C5872b bVar = this.f19259n;
                if (bVar.f19522p && this.f19244A) {
                    long j = bVar.f19521o - this.f19253h.f19348a;
                    if (j > 500) {
                        m2565b(j - 10);
                        return;
                    }
                }
                long j2 = this.f19265t;
                if (a2 < j2) {
                    sendEmptyMessageDelayed(2, j2 - a2);
                } else {
                    sendEmptyMessage(2);
                }
            } else {
                removeMessages(2);
                sendEmptyMessageDelayed(2, 60 - a);
            }
        }
    }

    /* renamed from: t */
    public final void m2528t() {
        if (this.f19261p == null) {
            this.f19261p = new C5845b("DFM Update");
            this.f19261p.start();
        }
    }

    /* compiled from: DrawHandler.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$c */
    /* loaded from: classes2.dex */
    public class C5846c implements IDrawTask.AbstractC5856a {

        /* renamed from: a */
        public final /* synthetic */ Runnable f19274a;

        public C5846c(Runnable runnable) {
            this.f19274a = runnable;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask.AbstractC5856a
        /* renamed from: a */
        public void mo2485a() {
            DrawHandler.this.m2553f();
            this.f19274a.run();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask.AbstractC5856a
        /* renamed from: b */
        public void mo2482b(BaseDanmaku dVar) {
            if (!dVar.m2452t()) {
                long a = dVar.m2474a() - DrawHandler.this.m2557d();
                if (a < DrawHandler.this.f19246a.f8466o.f19462f && (DrawHandler.this.f19271z || DrawHandler.this.f19259n.f19522p)) {
                    DrawHandler.this.m2547i();
                } else if (a > 0 && a <= DrawHandler.this.f19246a.f8466o.f19462f) {
                    DrawHandler.this.sendEmptyMessageDelayed(11, a);
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask.AbstractC5856a
        /* renamed from: c */
        public void mo2481c() {
            DrawHandler.this.m2535o();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask.AbstractC5856a
        /* renamed from: a */
        public void mo2484a(BaseDanmaku dVar) {
            if (DrawHandler.this.f19252g != null) {
                DrawHandler.this.f19252g.mo2527a(dVar);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDrawTask.AbstractC5856a
        /* renamed from: b */
        public void mo2483b() {
            if (DrawHandler.this.f19252g != null) {
                DrawHandler.this.f19252g.mo2525d();
            }
        }
    }

    /* renamed from: d */
    public long m2557d() {
        long j;
        long j2;
        if (!this.f19251f) {
            return 0L;
        }
        if (this.f19267v) {
            return this.f19268w;
        }
        if (this.f19249d || !this.f19271z) {
            j = this.f19253h.f19348a;
            j2 = this.f19269x;
        } else {
            j = C5885b.m2236a();
            j2 = this.f19250e;
        }
        return j - j2;
    }

    /* renamed from: e */
    public IDanmakus m2555e() {
        IDrawTask hVar = this.f19255j;
        if (hVar != null) {
            return hVar.mo2488c(m2557d());
        }
        return null;
    }

    /* renamed from: f */
    public final void m2553f() {
        this.f19263r = Math.max(33L, ((float) 16) * 2.5f);
        this.f19264s = ((float) this.f19263r) * 2.5f;
        this.f19265t = Math.max(16L, 15L);
    }

    /* renamed from: g */
    public boolean m2551g() {
        return this.f19251f;
    }

    /* renamed from: h */
    public boolean m2549h() {
        return this.f19249d;
    }

    /* renamed from: i */
    public final void m2547i() {
        if (this.f19271z) {
            IDrawTask hVar = this.f19255j;
            if (hVar != null) {
                hVar.mo2486e();
            }
            if (this.f19262q) {
                synchronized (this) {
                    this.f19260o.clear();
                }
                synchronized (this.f19255j) {
                    this.f19255j.notifyAll();
                }
            } else {
                this.f19260o.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.f19271z = false;
        }
    }

    /* renamed from: j */
    public void m2545j() {
        removeMessages(3);
        m2531q();
        sendEmptyMessage(7);
    }

    /* renamed from: k */
    public void m2543k() {
        boolean z = false;
        this.f19251f = false;
        if (Build.VERSION.SDK_INT < 16) {
            DanmakuContext danmakuContext = this.f19246a;
            if (danmakuContext.f8468q == 0) {
                danmakuContext.f8468q = (byte) 2;
            }
        }
        if (this.f19246a.f8468q == 0) {
            this.f19247b = new Choreographer$FrameCallbackC5848e(this, null);
        }
        if (this.f19246a.f8468q == 1) {
            z = true;
        }
        this.f19262q = z;
        sendEmptyMessage(5);
    }

    /* renamed from: l */
    public void m2541l() {
        this.f19249d = true;
        sendEmptyMessage(6);
    }

    /* renamed from: m */
    public final synchronized void m2539m() {
        UpdateThread iVar = this.f19261p;
        this.f19261p = null;
        if (iVar != null) {
            synchronized (this.f19255j) {
                this.f19255j.notifyAll();
            }
            iVar.m2479b();
            try {
                iVar.join(2000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: n */
    public final synchronized void m2537n() {
        this.f19260o.addLast(Long.valueOf(C5885b.m2236a()));
        if (this.f19260o.size() > 500) {
            this.f19260o.removeFirst();
        }
    }

    /* renamed from: o */
    public final void m2535o() {
        if (this.f19249d && this.f19257l) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    /* renamed from: p */
    public void m2533p() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    /* renamed from: b */
    public long m2562b(boolean z) {
        if (!this.f19257l) {
            return this.f19253h.f19348a;
        }
        this.f19257l = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.f19253h.f19348a;
    }

    /* renamed from: c */
    public void m2558c(boolean z) {
        this.f19244A = z;
    }

    /* renamed from: a */
    public final void m2573a(IDanmakuViewController gVar) {
        this.f19256k = gVar;
    }

    /* renamed from: c */
    public DanmakuContext m2561c() {
        return this.f19246a;
    }

    /* renamed from: a */
    public void m2568a(boolean z) {
        this.f19245B = z;
    }

    /* renamed from: a */
    public void m2578a(DanmakuContext danmakuContext) {
        this.f19246a = danmakuContext;
    }

    /* renamed from: a */
    public void m2571a(BaseDanmakuParser aVar) {
        this.f19254i = aVar;
        DanmakuTimer c = aVar.m2281c();
        if (c != null) {
            this.f19253h = c;
        }
    }

    /* renamed from: a */
    public void m2577a(AbstractC5847d dVar) {
        this.f19252g = dVar;
    }

    /* renamed from: b */
    public final void m2565b(long j) {
        if (!m2549h() && m2551g() && !this.f19267v) {
            this.f19259n.f19523q = C5885b.m2236a();
            this.f19271z = true;
            if (this.f19262q) {
                if (this.f19261p != null) {
                    try {
                        synchronized (this.f19255j) {
                            if (j == 10000000) {
                                this.f19255j.wait();
                            } else {
                                this.f19255j.wait(j);
                            }
                            sendEmptyMessage(11);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            } else if (j == 10000000) {
                removeMessages(11);
                removeMessages(2);
            } else {
                removeMessages(11);
                removeMessages(2);
                sendEmptyMessageDelayed(11, j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m2580a(long j) {
        long j2;
        AbstractC5847d dVar;
        long j3 = 0;
        if (!this.f19267v && !this.f19270y) {
            this.f19270y = true;
            long j4 = j - this.f19250e;
            if (this.f19245B) {
                AbstractC5847d dVar2 = this.f19252g;
                if (dVar2 != null) {
                    dVar2.mo2526a(this.f19253h);
                    j3 = this.f19253h.m2450a();
                }
            } else if (!this.f19257l || this.f19259n.f19522p || this.f19271z) {
                this.f19253h.m2448b(j4);
                this.f19269x = 0L;
                AbstractC5847d dVar3 = this.f19252g;
                if (dVar3 != null) {
                    dVar3.mo2526a(this.f19253h);
                }
            } else {
                long j5 = j4 - this.f19253h.f19348a;
                long max = Math.max(this.f19265t, m2566b());
                if (j5 <= 2000) {
                    long j6 = this.f19259n.f19519m;
                    long j7 = this.f19263r;
                    if (j6 <= j7 && max <= j7) {
                        long j8 = this.f19265t;
                        long min = Math.min(this.f19263r, Math.max(j8, max + (j5 / j8)));
                        long j9 = this.f19266u;
                        long j10 = min - j9;
                        if (j10 > 3 && j10 < 8 && j9 >= this.f19265t && j9 <= this.f19263r) {
                            min = j9;
                        }
                        j2 = j5 - min;
                        this.f19266u = min;
                        j3 = min;
                        this.f19269x = j2;
                        this.f19253h.m2449a(j3);
                        dVar = this.f19252g;
                        if (dVar != null) {
                            dVar.mo2526a(this.f19253h);
                        }
                    }
                }
                j2 = 0;
                j3 = j5;
                this.f19269x = j2;
                this.f19253h.m2449a(j3);
                dVar = this.f19252g;
                if (dVar != null) {
                }
            }
            this.f19270y = false;
        }
        return j3;
    }

    /* renamed from: b */
    public final synchronized long m2566b() {
        int size = this.f19260o.size();
        if (size <= 0) {
            return 0L;
        }
        Long peekFirst = this.f19260o.peekFirst();
        Long peekLast = this.f19260o.peekLast();
        if (!(peekFirst == null || peekLast == null)) {
            return (peekLast.longValue() - peekFirst.longValue()) / size;
        }
        return 0L;
    }

    /* renamed from: a */
    public final void m2569a(Runnable runnable) {
        if (this.f19255j == null) {
            this.f19255j = m2567a(this.f19256k.mo2499c(), this.f19253h, this.f19256k.getContext(), this.f19256k.getViewWidth(), this.f19256k.getViewHeight(), this.f19256k.isHardwareAccelerated(), new C5846c(runnable));
        } else {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final IDrawTask m2567a(boolean z, DanmakuTimer fVar, Context context, int i, int i2, boolean z2, IDrawTask.AbstractC5856a aVar) {
        this.f19258m = this.f19246a.m14131a();
        this.f19258m.mo2408a(i, i2);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f19258m.mo2410a(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.f19258m.mo2411a(this.f19246a.f8454c);
        this.f19258m.mo2396a(z2);
        IDrawTask aVar2 = z ? new CacheManagingDrawTask(fVar, this.f19246a, aVar) : new DrawTask(fVar, this.f19246a, aVar);
        aVar2.mo2492a(this.f19254i);
        aVar2.prepare();
        obtainMessage(10, false).sendToTarget();
        return aVar2;
    }

    /* renamed from: a */
    public void m2572a(BaseDanmaku dVar) {
        if (this.f19255j != null) {
            dVar.f19319H = this.f19246a.f8464m;
            dVar.m2472a(this.f19253h);
            this.f19255j.mo2493a(dVar);
            obtainMessage(11).sendToTarget();
        }
    }

    /* renamed from: a */
    public void m2570a(Long l) {
        if (!this.f19257l) {
            this.f19257l = true;
            removeMessages(8);
            removeMessages(9);
            obtainMessage(8, l).sendToTarget();
        }
    }

    /* renamed from: a */
    public IRenderer.C5872b m2579a(Canvas canvas) {
        AbsDanmakuSync aVar;
        boolean d;
        if (this.f19255j == null) {
            return this.f19259n;
        }
        if (!this.f19271z && (aVar = this.f19246a.f8456e) != null && ((d = aVar.m2475d()) || !this.f19249d)) {
            int a = aVar.m2478a();
            if (a == 2) {
                long j = this.f19253h.f19348a;
                long c = aVar.m2476c();
                long j2 = c - j;
                if (Math.abs(j2) > aVar.m2477b()) {
                    if (d && this.f19249d) {
                        m2533p();
                    }
                    this.f19255j.mo2495a(j, c, j2);
                    this.f19253h.m2448b(c);
                    this.f19250e -= j2;
                    this.f19269x = 0L;
                }
            } else if (a == 1 && d && !this.f19249d) {
                m2545j();
            }
        }
        this.f19258m.mo2397a((AbsDisplayer) canvas);
        this.f19259n.m2271a(this.f19255j.mo2494a(this.f19258m));
        m2537n();
        return this.f19259n;
    }

    /* renamed from: a */
    public void m2581a(int i, int i2) {
        AbsDisplayer bVar = this.f19258m;
        if (bVar != null) {
            if (bVar.getWidth() != i || this.f19258m.getHeight() != i2) {
                this.f19258m.mo2408a(i, i2);
                obtainMessage(10, true).sendToTarget();
            }
        }
    }

    /* renamed from: a */
    public void m2582a() {
        obtainMessage(13).sendToTarget();
    }
}
