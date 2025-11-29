package e.t.a.h.f.k.n.a.a.a.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.DeviceUtils;
import e.t.a.h.f.k.n.a.a.a.a.h;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.c.a;
import java.util.LinkedList;

/* compiled from: DrawHandler.java */
/* loaded from: classes2.dex */
public class c extends Handler {
    public boolean B;

    /* renamed from: a  reason: collision with root package name */
    public DanmakuContext f13313a;

    /* renamed from: b  reason: collision with root package name */
    public e f13314b;

    /* renamed from: e  reason: collision with root package name */
    public long f13317e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13318f;

    /* renamed from: g  reason: collision with root package name */
    public d f13319g;

    /* renamed from: i  reason: collision with root package name */
    public e.t.a.h.f.k.n.a.a.a.b.b.a f13321i;
    public h j;
    public g k;
    public boolean l;
    public e.t.a.h.f.k.n.a.a.a.b.a.b m;
    public i p;
    public boolean q;
    public long u;
    public boolean v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    /* renamed from: c  reason: collision with root package name */
    public long f13315c = 0;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13316d = true;

    /* renamed from: h  reason: collision with root package name */
    public f f13320h = new f();
    public final a.b n = new a.b();
    public LinkedList<Long> o = new LinkedList<>();
    public long r = 30;
    public long s = 60;
    public long t = 16;
    public boolean A = true ^ DeviceUtils.f();

    /* compiled from: DrawHandler.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f13315c = 0L;
            c.this.f13318f = true;
            if (c.this.f13319g != null) {
                c.this.f13319g.e();
            }
        }
    }

    /* compiled from: DrawHandler.java */
    /* loaded from: classes2.dex */
    public class b extends i {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long a2 = e.t.a.h.f.k.n.a.a.a.b.d.b.a();
            while (!a() && !c.this.f13316d) {
                long a3 = e.t.a.h.f.k.n.a.a.a.b.d.b.a();
                if (c.this.t - (e.t.a.h.f.k.n.a.a.a.b.d.b.a() - a2) <= 1 || c.this.B) {
                    long a4 = c.this.a(a3);
                    if (a4 >= 0 || c.this.B) {
                        long a5 = c.this.k.a();
                        if (a5 > c.this.s) {
                            c.this.f13320h.a(a5);
                            c.this.o.clear();
                        }
                        if (!c.this.l) {
                            c.this.b(10000000L);
                        } else if (c.this.n.p && c.this.A) {
                            long j = c.this.n.o - c.this.f13320h.f13360a;
                            if (j > 500) {
                                c.this.i();
                                c.this.b(j - 10);
                            }
                        }
                    } else {
                        e.t.a.h.f.k.n.a.a.a.b.d.b.a(60 - a4);
                    }
                    a2 = a3;
                } else {
                    e.t.a.h.f.k.n.a.a.a.b.d.b.a(1L);
                }
            }
        }
    }

    /* compiled from: DrawHandler.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar);

        void a(f fVar);

        void d();

        void e();
    }

    /* compiled from: DrawHandler.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    public class e implements Choreographer.FrameCallback {
        public e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            c.this.sendEmptyMessage(2);
        }

        public /* synthetic */ e(c cVar, a aVar) {
            this();
        }
    }

    public c(Looper looper, g gVar, boolean z) {
        super(looper);
        this.l = true;
        a(gVar);
        if (z) {
            a((Long) null);
        } else {
            b(false);
        }
        this.l = z;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r12) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.n.a.a.a.a.c.handleMessage(android.os.Message):void");
    }

    public final void q() {
        if (this.z) {
            a(e.t.a.h.f.k.n.a.a.a.b.d.b.a());
        }
    }

    @TargetApi(16)
    public final void r() {
        if (!this.f13316d) {
            Choreographer.getInstance().postFrameCallback(this.f13314b);
            if (a(e.t.a.h.f.k.n.a.a.a.b.d.b.a()) < 0) {
                removeMessages(2);
                return;
            }
            long a2 = this.k.a();
            removeMessages(2);
            if (a2 > this.s) {
                this.f13320h.a(a2);
                this.o.clear();
            }
            if (!this.l) {
                b(10000000L);
                return;
            }
            a.b bVar = this.n;
            if (bVar.p && this.A) {
                long j = bVar.o - this.f13320h.f13360a;
                if (j > 500) {
                    b(j - 10);
                }
            }
        }
    }

    public final void s() {
        if (!this.f13316d) {
            long a2 = a(e.t.a.h.f.k.n.a.a.a.b.d.b.a());
            if (a2 >= 0 || this.B) {
                long a3 = this.k.a();
                removeMessages(2);
                if (a3 > this.s) {
                    this.f13320h.a(a3);
                    this.o.clear();
                }
                if (!this.l) {
                    b(10000000L);
                    return;
                }
                a.b bVar = this.n;
                if (bVar.p && this.A) {
                    long j = bVar.o - this.f13320h.f13360a;
                    if (j > 500) {
                        b(j - 10);
                        return;
                    }
                }
                long j2 = this.t;
                if (a3 < j2) {
                    sendEmptyMessageDelayed(2, j2 - a3);
                } else {
                    sendEmptyMessage(2);
                }
            } else {
                removeMessages(2);
                sendEmptyMessageDelayed(2, 60 - a2);
            }
        }
    }

    public final void t() {
        if (this.p == null) {
            this.p = new b("DFM Update");
            this.p.start();
        }
    }

    /* compiled from: DrawHandler.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0146c implements h.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Runnable f13324a;

        public C0146c(Runnable runnable) {
            this.f13324a = runnable;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.h.a
        public void a() {
            c.this.f();
            this.f13324a.run();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.h.a
        public void b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (!dVar.t()) {
                long a2 = dVar.a() - c.this.d();
                if (a2 < c.this.f13313a.o.f13419f && (c.this.z || c.this.n.p)) {
                    c.this.i();
                } else if (a2 > 0 && a2 <= c.this.f13313a.o.f13419f) {
                    c.this.sendEmptyMessageDelayed(11, a2);
                }
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.h.a
        public void c() {
            c.this.o();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.h.a
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (c.this.f13319g != null) {
                c.this.f13319g.a(dVar);
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.h.a
        public void b() {
            if (c.this.f13319g != null) {
                c.this.f13319g.d();
            }
        }
    }

    public long d() {
        long j;
        long j2;
        if (!this.f13318f) {
            return 0L;
        }
        if (this.v) {
            return this.w;
        }
        if (this.f13316d || !this.z) {
            j = this.f13320h.f13360a;
            j2 = this.x;
        } else {
            j = e.t.a.h.f.k.n.a.a.a.b.d.b.a();
            j2 = this.f13317e;
        }
        return j - j2;
    }

    public l e() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar.c(d());
        }
        return null;
    }

    public final void f() {
        this.r = Math.max(33L, ((float) 16) * 2.5f);
        this.s = ((float) this.r) * 2.5f;
        this.t = Math.max(16L, 15L);
    }

    public boolean g() {
        return this.f13318f;
    }

    public boolean h() {
        return this.f13316d;
    }

    public final void i() {
        if (this.z) {
            h hVar = this.j;
            if (hVar != null) {
                hVar.e();
            }
            if (this.q) {
                synchronized (this) {
                    this.o.clear();
                }
                synchronized (this.j) {
                    this.j.notifyAll();
                }
            } else {
                this.o.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.z = false;
        }
    }

    public void j() {
        removeMessages(3);
        q();
        sendEmptyMessage(7);
    }

    public void k() {
        boolean z = false;
        this.f13318f = false;
        if (Build.VERSION.SDK_INT < 16) {
            DanmakuContext danmakuContext = this.f13313a;
            if (danmakuContext.q == 0) {
                danmakuContext.q = (byte) 2;
            }
        }
        if (this.f13313a.q == 0) {
            this.f13314b = new e(this, null);
        }
        if (this.f13313a.q == 1) {
            z = true;
        }
        this.q = z;
        sendEmptyMessage(5);
    }

    public void l() {
        this.f13316d = true;
        sendEmptyMessage(6);
    }

    public final synchronized void m() {
        i iVar = this.p;
        this.p = null;
        if (iVar != null) {
            synchronized (this.j) {
                this.j.notifyAll();
            }
            iVar.b();
            try {
                iVar.join(2000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final synchronized void n() {
        this.o.addLast(Long.valueOf(e.t.a.h.f.k.n.a.a.a.b.d.b.a()));
        if (this.o.size() > 500) {
            this.o.removeFirst();
        }
    }

    public final void o() {
        if (this.f13316d && this.l) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    public void p() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    public long b(boolean z) {
        if (!this.l) {
            return this.f13320h.f13360a;
        }
        this.l = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.f13320h.f13360a;
    }

    public void c(boolean z) {
        this.A = z;
    }

    public final void a(g gVar) {
        this.k = gVar;
    }

    public DanmakuContext c() {
        return this.f13313a;
    }

    public void a(boolean z) {
        this.B = z;
    }

    public void a(DanmakuContext danmakuContext) {
        this.f13313a = danmakuContext;
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.b.a aVar) {
        this.f13321i = aVar;
        f c2 = aVar.c();
        if (c2 != null) {
            this.f13320h = c2;
        }
    }

    public void a(d dVar) {
        this.f13319g = dVar;
    }

    public final void b(long j) {
        if (!h() && g() && !this.v) {
            this.n.q = e.t.a.h.f.k.n.a.a.a.b.d.b.a();
            this.z = true;
            if (this.q) {
                if (this.p != null) {
                    try {
                        synchronized (this.j) {
                            if (j == 10000000) {
                                this.j.wait();
                            } else {
                                this.j.wait(j);
                            }
                            sendEmptyMessage(11);
                        }
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long a(long r12) {
        /*
            r11 = this;
            boolean r0 = r11.v
            r1 = 0
            if (r0 != 0) goto L_0x00b3
            boolean r0 = r11.y
            if (r0 == 0) goto L_0x000c
            goto L_0x00b3
        L_0x000c:
            r0 = 1
            r11.y = r0
            long r3 = r11.f13317e
            long r12 = r12 - r3
            boolean r0 = r11.B
            if (r0 == 0) goto L_0x0027
            e.t.a.h.f.k.n.a.a.a.a.c$d r12 = r11.f13319g
            if (r12 == 0) goto L_0x00b0
            e.t.a.h.f.k.n.a.a.a.b.a.f r13 = r11.f13320h
            r12.a(r13)
            e.t.a.h.f.k.n.a.a.a.b.a.f r12 = r11.f13320h
            long r1 = r12.a()
            goto L_0x00b0
        L_0x0027:
            boolean r0 = r11.l
            if (r0 == 0) goto L_0x00a0
            e.t.a.h.f.k.n.a.a.a.b.c.a$b r0 = r11.n
            boolean r0 = r0.p
            if (r0 != 0) goto L_0x00a0
            boolean r0 = r11.z
            if (r0 == 0) goto L_0x0037
            goto L_0x00a0
        L_0x0037:
            e.t.a.h.f.k.n.a.a.a.b.a.f r0 = r11.f13320h
            long r3 = r0.f13360a
            long r12 = r12 - r3
            long r3 = r11.t
            long r5 = r11.b()
            long r3 = java.lang.Math.max(r3, r5)
            r5 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x008c
            e.t.a.h.f.k.n.a.a.a.b.c.a$b r0 = r11.n
            long r5 = r0.m
            long r7 = r11.r
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 > 0) goto L_0x008c
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x005b
            goto L_0x008c
        L_0x005b:
            long r0 = r11.t
            long r5 = r12 / r0
            long r3 = r3 + r5
            long r0 = java.lang.Math.max(r0, r3)
            long r2 = r11.r
            long r0 = java.lang.Math.min(r2, r0)
            long r2 = r11.u
            long r4 = r0 - r2
            r6 = 3
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x0087
            r6 = 8
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0087
            long r4 = r11.t
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0087
            long r4 = r11.r
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0087
            r0 = r2
        L_0x0087:
            long r12 = r12 - r0
            r11.u = r0
            r1 = r0
            goto L_0x008f
        L_0x008c:
            r9 = r12
            r12 = r1
            r1 = r9
        L_0x008f:
            r11.x = r12
            e.t.a.h.f.k.n.a.a.a.b.a.f r12 = r11.f13320h
            r12.a(r1)
            e.t.a.h.f.k.n.a.a.a.a.c$d r12 = r11.f13319g
            if (r12 == 0) goto L_0x00b0
            e.t.a.h.f.k.n.a.a.a.b.a.f r13 = r11.f13320h
            r12.a(r13)
            goto L_0x00b0
        L_0x00a0:
            e.t.a.h.f.k.n.a.a.a.b.a.f r0 = r11.f13320h
            r0.b(r12)
            r11.x = r1
            e.t.a.h.f.k.n.a.a.a.a.c$d r12 = r11.f13319g
            if (r12 == 0) goto L_0x00b0
            e.t.a.h.f.k.n.a.a.a.b.a.f r13 = r11.f13320h
            r12.a(r13)
        L_0x00b0:
            r12 = 0
            r11.y = r12
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.n.a.a.a.a.c.a(long):long");
    }

    public final synchronized long b() {
        int size = this.o.size();
        if (size <= 0) {
            return 0L;
        }
        Long peekFirst = this.o.peekFirst();
        Long peekLast = this.o.peekLast();
        if (!(peekFirst == null || peekLast == null)) {
            return (peekLast.longValue() - peekFirst.longValue()) / size;
        }
        return 0L;
    }

    public final void a(Runnable runnable) {
        if (this.j == null) {
            this.j = a(this.k.c(), this.f13320h, this.k.getContext(), this.k.getViewWidth(), this.k.getViewHeight(), this.k.isHardwareAccelerated(), new C0146c(runnable));
        } else {
            runnable.run();
        }
    }

    public final h a(boolean z, f fVar, Context context, int i2, int i3, boolean z2, h.a aVar) {
        this.m = this.f13313a.a();
        this.m.a(i2, i3);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.m.a(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.m.a(this.f13313a.f5084c);
        this.m.a(z2);
        h aVar2 = z ? new e.t.a.h.f.k.n.a.a.a.a.a(fVar, this.f13313a, aVar) : new e.t.a.h.f.k.n.a.a.a.a.e(fVar, this.f13313a, aVar);
        aVar2.a(this.f13321i);
        aVar2.prepare();
        obtainMessage(10, false).sendToTarget();
        return aVar2;
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
        if (this.j != null) {
            dVar.H = this.f13313a.m;
            dVar.a(this.f13320h);
            this.j.a(dVar);
            obtainMessage(11).sendToTarget();
        }
    }

    public void a(Long l) {
        if (!this.l) {
            this.l = true;
            removeMessages(8);
            removeMessages(9);
            obtainMessage(8, l).sendToTarget();
        }
    }

    public a.b a(Canvas canvas) {
        e.t.a.h.f.k.n.a.a.a.b.a.a aVar;
        boolean d2;
        if (this.j == null) {
            return this.n;
        }
        if (!this.z && (aVar = this.f13313a.f5086e) != null && ((d2 = aVar.d()) || !this.f13316d)) {
            int a2 = aVar.a();
            if (a2 == 2) {
                long j = this.f13320h.f13360a;
                long c2 = aVar.c();
                long j2 = c2 - j;
                if (Math.abs(j2) > aVar.b()) {
                    if (d2 && this.f13316d) {
                        p();
                    }
                    this.j.a(j, c2, j2);
                    this.f13320h.b(c2);
                    this.f13317e -= j2;
                    this.x = 0L;
                }
            } else if (a2 == 1 && d2 && !this.f13316d) {
                j();
            }
        }
        this.m.a((e.t.a.h.f.k.n.a.a.a.b.a.b) canvas);
        this.n.a(this.j.a(this.m));
        n();
        return this.n;
    }

    public void a(int i2, int i3) {
        e.t.a.h.f.k.n.a.a.a.b.a.b bVar = this.m;
        if (bVar != null) {
            if (bVar.getWidth() != i2 || this.m.getHeight() != i3) {
                this.m.a(i2, i3);
                obtainMessage(10, true).sendToTarget();
            }
        }
    }

    public void a() {
        obtainMessage(13).sendToTarget();
    }
}
