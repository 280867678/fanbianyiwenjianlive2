package e.a.a.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import e.a.a.c.h;
import e.a.a.d.b.f;
import e.a.a.d.b.m;
import e.a.a.d.b.n;
import e.a.a.d.d.a;
import java.util.LinkedList;

/* compiled from: DrawHandler.java */
/* loaded from: classes.dex */
public class c extends Handler {
    private static final int D = 6;
    private static final int E = 7;
    private static final int F = 8;
    private static final int G = 9;
    private static final int H = 10;
    private static final int I = 11;
    private static final int J = 12;
    private static final int K = 13;
    private static final int L = 14;
    private static final long M = 10000000;
    private static final int N = 500;
    public static final int PREPARE = 5;
    public static final int RESUME = 3;
    public static final int SEEK_POS = 4;
    public static final int START = 1;
    public static final int UPDATE = 2;
    private boolean A;
    private boolean C;

    /* renamed from: a  reason: collision with root package name */
    private e.a.a.d.b.s.d f11163a;

    /* renamed from: b  reason: collision with root package name */
    private e f11164b;

    /* renamed from: e  reason: collision with root package name */
    private long f11167e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11168f;

    /* renamed from: g  reason: collision with root package name */
    private d f11169g;

    /* renamed from: i  reason: collision with root package name */
    private e.a.a.d.c.a f11171i;

    /* renamed from: j  reason: collision with root package name */
    public h f11172j;

    /* renamed from: k  reason: collision with root package name */
    private g f11173k;
    private boolean l;
    private e.a.a.d.b.b m;
    private i p;
    private boolean q;
    private long u;
    private long v;
    private boolean w;
    private long x;
    private long y;
    private boolean z;

    /* renamed from: c  reason: collision with root package name */
    private long f11165c = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11166d = true;

    /* renamed from: h  reason: collision with root package name */
    private f f11170h = new f();
    private final a.c n = new a.c();
    private LinkedList<Long> o = new LinkedList<>();
    private long r = 30;
    private long s = 60;
    private long t = 16;
    private boolean B = true ^ tv.cjump.jni.a.g();

    /* compiled from: DrawHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f11165c = 0L;
            c.this.f11168f = true;
            if (c.this.f11169g != null) {
                c.this.f11169g.n();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawHandler.java */
    /* loaded from: classes.dex */
    public class b extends i {
        b(String str) {
            super(str);
        }

        @Override // e.a.a.c.i, java.lang.Thread, java.lang.Runnable
        public void run() {
            long a2 = e.a.a.d.e.c.a();
            while (!a() && !c.this.f11166d) {
                long a3 = e.a.a.d.e.c.a();
                if (c.this.t - (e.a.a.d.e.c.a() - a2) <= 1 || c.this.C) {
                    long a4 = c.this.a(a3);
                    if (a4 >= 0 || c.this.C) {
                        long h2 = c.this.f11173k.h();
                        if (h2 > c.this.s) {
                            c.this.f11170h.a(h2);
                            c.this.o.clear();
                        }
                        if (!c.this.l) {
                            c.this.b((long) c.M);
                        } else if (c.this.n.p && c.this.B) {
                            long j2 = c.this.n.o - c.this.f11170h.f11220a;
                            if (j2 > 500) {
                                c.this.q();
                                c.this.b(j2 - 10);
                            }
                        }
                    } else {
                        e.a.a.d.e.c.a(60 - a4);
                    }
                    a2 = a3;
                } else {
                    e.a.a.d.e.c.a(1L);
                }
            }
        }
    }

    /* compiled from: DrawHandler.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(f fVar);

        void b(e.a.a.d.b.d dVar);

        void m();

        void n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DrawHandler.java */
    @TargetApi(16)
    /* loaded from: classes.dex */
    public class e implements Choreographer.FrameCallback {
        private e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j2) {
            c.this.sendEmptyMessage(2);
        }

        /* synthetic */ e(c cVar, a aVar) {
            this();
        }
    }

    public c(Looper looper, g gVar, boolean z) {
        super(looper);
        this.l = true;
        a(gVar);
        if (z) {
            b((Long) null);
        } else {
            b(false);
        }
        this.l = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.A) {
            h hVar = this.f11172j;
            if (hVar != null) {
                hVar.f();
            }
            if (this.q) {
                synchronized (this) {
                    this.o.clear();
                }
                synchronized (this.f11172j) {
                    this.f11172j.notifyAll();
                }
            } else {
                this.o.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.A = false;
        }
    }

    private synchronized void r() {
        i iVar = this.p;
        this.p = null;
        if (iVar != null) {
            synchronized (this.f11172j) {
                this.f11172j.notifyAll();
            }
            iVar.b();
            try {
                iVar.join(2000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    private synchronized void s() {
        this.o.addLast(Long.valueOf(e.a.a.d.e.c.a()));
        if (this.o.size() > 500) {
            this.o.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.f11166d && this.l) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    private void u() {
        if (this.A) {
            a(e.a.a.d.e.c.a());
        }
    }

    @TargetApi(16)
    private void v() {
        if (!this.f11166d) {
            Choreographer.getInstance().postFrameCallback(this.f11164b);
            if (a(e.a.a.d.e.c.a()) < 0) {
                removeMessages(2);
                return;
            }
            long h2 = this.f11173k.h();
            removeMessages(2);
            if (h2 > this.s) {
                this.f11170h.a(h2);
                this.o.clear();
            }
            if (!this.l) {
                b(M);
                return;
            }
            a.c cVar = this.n;
            if (cVar.p && this.B) {
                long j2 = cVar.o - this.f11170h.f11220a;
                if (j2 > 500) {
                    b(j2 - 10);
                }
            }
        }
    }

    private void w() {
        if (!this.f11166d) {
            long a2 = a(e.a.a.d.e.c.a());
            if (a2 >= 0 || this.C) {
                long h2 = this.f11173k.h();
                removeMessages(2);
                if (h2 > this.s) {
                    this.f11170h.a(h2);
                    this.o.clear();
                }
                if (!this.l) {
                    b(M);
                    return;
                }
                a.c cVar = this.n;
                if (cVar.p && this.B) {
                    long j2 = cVar.o - this.f11170h.f11220a;
                    if (j2 > 500) {
                        b(j2 - 10);
                        return;
                    }
                }
                long j3 = this.t;
                if (h2 < j3) {
                    sendEmptyMessageDelayed(2, j3 - h2);
                } else {
                    sendEmptyMessage(2);
                }
            } else {
                removeMessages(2);
                sendEmptyMessageDelayed(2, 60 - a2);
            }
        }
    }

    private void x() {
        if (this.p == null) {
            this.p = new b("DFM Update");
            this.p.start();
        }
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
        throw new UnsupportedOperationException("Method not decompiled: e.a.a.c.c.handleMessage(android.os.Message):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawHandler.java */
    /* renamed from: e.a.a.c.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0316c implements h.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f11176a;

        C0316c(Runnable runnable) {
            this.f11176a = runnable;
        }

        @Override // e.a.a.c.h.a
        public void a() {
            c.this.p();
            this.f11176a.run();
        }

        @Override // e.a.a.c.h.a
        public void b(e.a.a.d.b.d dVar) {
            if (!dVar.t()) {
                long a2 = dVar.a() - c.this.d();
                if (a2 < c.this.f11163a.A.f11295f && (c.this.A || c.this.n.p)) {
                    c.this.q();
                } else if (a2 > 0 && a2 <= c.this.f11163a.A.f11295f) {
                    c.this.sendEmptyMessageDelayed(11, a2);
                }
            }
        }

        @Override // e.a.a.c.h.a
        public void c() {
            c.this.t();
        }

        @Override // e.a.a.c.h.a
        public void a(e.a.a.d.b.d dVar) {
            if (c.this.f11169g != null) {
                c.this.f11169g.b(dVar);
            }
        }

        @Override // e.a.a.c.h.a
        public void b() {
            if (c.this.f11169g != null) {
                c.this.f11169g.m();
            }
        }
    }

    private synchronized long o() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.r = Math.max(33L, ((float) 16) * 2.5f);
        this.s = ((float) this.r) * 2.5f;
        this.t = Math.max(16L, 15L);
        this.u = this.t + 3;
    }

    public void d(boolean z) {
        this.B = z;
    }

    public m e() {
        h hVar = this.f11172j;
        if (hVar != null) {
            return hVar.c(d());
        }
        return null;
    }

    public n f() {
        return this.m;
    }

    public boolean g() {
        return this.l;
    }

    public boolean h() {
        return this.f11168f;
    }

    public boolean i() {
        return this.f11166d;
    }

    public void j() {
        removeMessages(3);
        u();
        sendEmptyMessage(7);
    }

    public void k() {
        boolean z = false;
        this.f11168f = false;
        if (Build.VERSION.SDK_INT < 16) {
            e.a.a.d.b.s.d dVar = this.f11163a;
            if (dVar.D == 0) {
                dVar.D = (byte) 2;
            }
        }
        if (this.f11163a.D == 0) {
            this.f11164b = new e(this, null);
        }
        if (this.f11163a.D == 1) {
            z = true;
        }
        this.q = z;
        sendEmptyMessage(5);
    }

    public void l() {
        this.f11166d = true;
        sendEmptyMessage(6);
    }

    public void m() {
        h hVar = this.f11172j;
        if (hVar != null) {
            hVar.d();
        }
    }

    public void n() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    public void b(Long l) {
        if (!this.l) {
            this.l = true;
            removeMessages(8);
            removeMessages(9);
            obtainMessage(8, l).sendToTarget();
        }
    }

    public void c(boolean z) {
        h hVar = this.f11172j;
        if (hVar != null) {
            hVar.a(z);
        }
    }

    public long d() {
        long j2;
        long j3;
        if (!this.f11168f) {
            return 0L;
        }
        if (this.w) {
            return this.x;
        }
        if (this.f11166d || !this.A) {
            j2 = this.f11170h.f11220a;
            j3 = this.y;
        } else {
            j2 = e.a.a.d.e.c.a();
            j3 = this.f11167e;
        }
        return j2 - j3;
    }

    private void a(g gVar) {
        this.f11173k = gVar;
    }

    public void a(boolean z) {
        this.C = z;
    }

    public e.a.a.d.b.s.d c() {
        return this.f11163a;
    }

    public void a(e.a.a.d.b.s.d dVar) {
        this.f11163a = dVar;
    }

    public void a(e.a.a.d.c.a aVar) {
        this.f11171i = aVar;
        f c2 = aVar.c();
        if (c2 != null) {
            this.f11170h = c2;
        }
    }

    public long b(boolean z) {
        if (!this.l) {
            return this.f11170h.f11220a;
        }
        this.l = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.f11170h.f11220a;
    }

    public void a(d dVar) {
        this.f11169g = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long a(long r12) {
        /*
            r11 = this;
            boolean r0 = r11.w
            r1 = 0
            if (r0 != 0) goto L_0x00b3
            boolean r0 = r11.z
            if (r0 == 0) goto L_0x000c
            goto L_0x00b3
        L_0x000c:
            r0 = 1
            r11.z = r0
            long r3 = r11.f11167e
            long r12 = r12 - r3
            boolean r0 = r11.C
            if (r0 == 0) goto L_0x0027
            e.a.a.c.c$d r12 = r11.f11169g
            if (r12 == 0) goto L_0x00b0
            e.a.a.d.b.f r13 = r11.f11170h
            r12.a(r13)
            e.a.a.d.b.f r12 = r11.f11170h
            long r1 = r12.a()
            goto L_0x00b0
        L_0x0027:
            boolean r0 = r11.l
            if (r0 == 0) goto L_0x00a0
            e.a.a.d.d.a$c r0 = r11.n
            boolean r0 = r0.p
            if (r0 != 0) goto L_0x00a0
            boolean r0 = r11.A
            if (r0 == 0) goto L_0x0037
            goto L_0x00a0
        L_0x0037:
            e.a.a.d.b.f r0 = r11.f11170h
            long r3 = r0.f11220a
            long r12 = r12 - r3
            long r3 = r11.t
            long r5 = r11.o()
            long r3 = java.lang.Math.max(r3, r5)
            r5 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x008c
            e.a.a.d.d.a$c r0 = r11.n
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
            long r2 = r11.v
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
            r11.v = r0
            r1 = r0
            goto L_0x008f
        L_0x008c:
            r9 = r12
            r12 = r1
            r1 = r9
        L_0x008f:
            r11.y = r12
            e.a.a.d.b.f r12 = r11.f11170h
            r12.a(r1)
            e.a.a.c.c$d r12 = r11.f11169g
            if (r12 == 0) goto L_0x00b0
            e.a.a.d.b.f r13 = r11.f11170h
            r12.a(r13)
            goto L_0x00b0
        L_0x00a0:
            e.a.a.d.b.f r0 = r11.f11170h
            r0.b(r12)
            r11.y = r1
            e.a.a.c.c$d r12 = r11.f11169g
            if (r12 == 0) goto L_0x00b0
            e.a.a.d.b.f r13 = r11.f11170h
            r12.a(r13)
        L_0x00b0:
            r12 = 0
            r11.z = r12
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a.a.c.c.a(long):long");
    }

    public void b() {
        removeMessages(14);
        obtainMessage(14).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        if (!i() && h() && !this.w) {
            this.n.q = e.a.a.d.e.c.a();
            this.A = true;
            if (this.q) {
                if (this.p != null) {
                    try {
                        synchronized (this.f11172j) {
                            if (j2 == M) {
                                this.f11172j.wait();
                            } else {
                                this.f11172j.wait(j2);
                            }
                            sendEmptyMessage(11);
                        }
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            } else if (j2 == M) {
                removeMessages(11);
                removeMessages(2);
            } else {
                removeMessages(11);
                removeMessages(2);
                sendEmptyMessageDelayed(11, j2);
            }
        }
    }

    private void a(Runnable runnable) {
        if (this.f11172j == null) {
            this.f11172j = a(this.f11173k.e(), this.f11170h, this.f11173k.getContext(), this.f11173k.getViewWidth(), this.f11173k.getViewHeight(), this.f11173k.isHardwareAccelerated(), new C0316c(runnable));
        } else {
            runnable.run();
        }
    }

    private h a(boolean z, f fVar, Context context, int i2, int i3, boolean z2, h.a aVar) {
        this.m = this.f11163a.c();
        this.m.a(i2, i3);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.m.a(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.m.a(this.f11163a.f11280c);
        this.m.a(z2);
        h aVar2 = z ? new e.a.a.c.a(fVar, this.f11163a, aVar) : new e.a.a.c.e(fVar, this.f11163a, aVar);
        aVar2.a(this.f11171i);
        aVar2.w();
        obtainMessage(10, false).sendToTarget();
        return aVar2;
    }

    public void a(Long l) {
        this.w = true;
        this.x = l.longValue();
        removeMessages(2);
        removeMessages(3);
        removeMessages(4);
        obtainMessage(4, l).sendToTarget();
    }

    public void a(e.a.a.d.b.d dVar) {
        if (this.f11172j != null) {
            dVar.I = this.f11163a.y;
            dVar.a(this.f11170h);
            this.f11172j.a(dVar);
            obtainMessage(11).sendToTarget();
        }
    }

    public void a(e.a.a.d.b.d dVar, boolean z) {
        h hVar = this.f11172j;
        if (!(hVar == null || dVar == null)) {
            hVar.a(dVar, z);
        }
        t();
    }

    public a.c a(Canvas canvas) {
        e.a.a.d.b.a aVar;
        boolean d2;
        if (this.f11172j == null) {
            return this.n;
        }
        if (!this.A && (aVar = this.f11163a.m) != null && ((d2 = aVar.d()) || !this.f11166d)) {
            int a2 = aVar.a();
            if (a2 == 2) {
                long j2 = this.f11170h.f11220a;
                long c2 = aVar.c();
                long j3 = c2 - j2;
                if (Math.abs(j3) > aVar.b()) {
                    if (d2 && this.f11166d) {
                        n();
                    }
                    this.f11172j.a(j2, c2, j3);
                    this.f11170h.b(c2);
                    this.f11167e -= j3;
                    this.y = 0L;
                }
            } else if (a2 == 1 && d2 && !this.f11166d) {
                j();
            }
        }
        this.m.a((e.a.a.d.b.b) canvas);
        this.n.a(this.f11172j.a(this.m));
        s();
        return this.n;
    }

    public void a(int i2, int i3) {
        e.a.a.d.b.b bVar = this.m;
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
