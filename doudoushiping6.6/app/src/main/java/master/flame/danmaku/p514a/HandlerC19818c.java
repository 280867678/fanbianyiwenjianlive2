package master.flame.danmaku.p514a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.LinkedList;
import master.flame.danmaku.danmaku.model.AbstractC19870a;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.danmaku.p517b.AbstractC19845a;
import master.flame.danmaku.danmaku.p519c.C19865c;
import master.flame.danmaku.p514a.AbstractC19836h;
import tv.cjump.jni.DeviceUtils;

/* renamed from: master.flame.danmaku.a.c */
/* loaded from: classes.dex */
public class HandlerC19818c extends Handler {

    /* renamed from: D */
    private static final int f60523D = 500;

    /* renamed from: a */
    public static final int f60524a = 1;

    /* renamed from: b */
    public static final int f60525b = 2;

    /* renamed from: c */
    public static final int f60526c = 3;

    /* renamed from: d */
    public static final int f60527d = 4;

    /* renamed from: e */
    public static final int f60528e = 5;

    /* renamed from: i */
    private static final int f60529i = 6;

    /* renamed from: j */
    private static final int f60530j = 7;

    /* renamed from: k */
    private static final int f60531k = 8;

    /* renamed from: l */
    private static final int f60532l = 9;

    /* renamed from: m */
    private static final int f60533m = 10;

    /* renamed from: n */
    private static final int f60534n = 11;

    /* renamed from: o */
    private static final int f60535o = 12;

    /* renamed from: p */
    private static final int f60536p = 13;

    /* renamed from: q */
    private static final int f60537q = 14;

    /* renamed from: r */
    private static final long f60538r = 10000000;

    /* renamed from: A */
    private boolean f60539A;

    /* renamed from: B */
    private AbstractC19892b f60540B;

    /* renamed from: F */
    private C19838i f60543F;

    /* renamed from: G */
    private boolean f60544G;

    /* renamed from: K */
    private long f60548K;

    /* renamed from: L */
    private long f60549L;

    /* renamed from: M */
    private boolean f60550M;

    /* renamed from: N */
    private long f60551N;

    /* renamed from: O */
    private long f60552O;

    /* renamed from: P */
    private boolean f60553P;

    /* renamed from: Q */
    private boolean f60554Q;

    /* renamed from: S */
    private boolean f60556S;

    /* renamed from: f */
    public AbstractC19836h f60557f;

    /* renamed from: g */
    private DanmakuContext f60558g;

    /* renamed from: h */
    private Choreographer$FrameCallbackC19823b f60559h;

    /* renamed from: u */
    private long f60562u;

    /* renamed from: v */
    private boolean f60563v;

    /* renamed from: w */
    private AbstractC19822a f60564w;

    /* renamed from: y */
    private AbstractC19840a f60566y;

    /* renamed from: z */
    private AbstractC19835g f60567z;

    /* renamed from: s */
    private long f60560s = 0;

    /* renamed from: t */
    private boolean f60561t = true;

    /* renamed from: x */
    private C19896f f60565x = new C19896f();

    /* renamed from: C */
    private final AbstractC19845a.C19848c f60541C = new AbstractC19845a.C19848c();

    /* renamed from: E */
    private LinkedList<Long> f60542E = new LinkedList<>();

    /* renamed from: H */
    private long f60545H = 30;

    /* renamed from: I */
    private long f60546I = 60;

    /* renamed from: J */
    private long f60547J = 16;

    /* renamed from: R */
    private boolean f60555R = true ^ DeviceUtils.m174i();

    /* renamed from: master.flame.danmaku.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC19822a {
        void danmakuShown(AbstractC19894d dVar);

        void drawingFinished();

        void prepared();

        void updateTimer(C19896f fVar);
    }

    public HandlerC19818c(Looper looper, AbstractC19835g gVar, boolean z) {
        super(looper);
        this.f60539A = true;
        m9256a(gVar);
        if (z) {
            m9247b((Long) null);
        } else {
            m9240c(false);
        }
        this.f60539A = z;
    }

    /* renamed from: a */
    private void m9256a(AbstractC19835g gVar) {
        this.f60567z = gVar;
    }

    /* renamed from: a */
    public void m9251a(boolean z) {
        this.f60555R = z;
    }

    /* renamed from: b */
    public void m9244b(boolean z) {
        this.f60556S = z;
    }

    /* renamed from: a */
    public void m9254a(DanmakuContext danmakuContext) {
        this.f60558g = danmakuContext;
    }

    /* renamed from: a */
    public void m9255a(AbstractC19840a aVar) {
        this.f60566y = aVar;
        C19896f timer = aVar.getTimer();
        if (timer != null) {
            this.f60565x = timer;
        }
    }

    /* renamed from: a */
    public void m9260a(AbstractC19822a aVar) {
        this.f60564w = aVar;
    }

    /* renamed from: a */
    public void m9266a() {
        this.f60561t = true;
        sendEmptyMessage(6);
    }

    /* renamed from: b */
    public boolean m9249b() {
        return this.f60561t;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d1  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r12) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: master.flame.danmaku.p514a.HandlerC19818c.handleMessage(android.os.Message):void");
    }

    /* renamed from: o */
    private synchronized void m9216o() {
        C19838i iVar = this.f60543F;
        this.f60543F = null;
        if (iVar != null) {
            synchronized (this.f60557f) {
                this.f60557f.notifyAll();
            }
            iVar.m9161a();
            try {
                iVar.join(C6676a.f21793f);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: p */
    private void m9214p() {
        if (!this.f60561t) {
            long a = m9264a(C19865c.m9098a());
            if (a >= 0 || this.f60556S) {
                long q = this.f60567z.mo8751q();
                removeMessages(2);
                if (q > this.f60546I) {
                    this.f60565x.m8895b(q);
                    this.f60542E.clear();
                }
                if (!this.f60539A) {
                    m9248b(f60538r);
                    return;
                }
                if (this.f60541C.f60645q && this.f60555R) {
                    long j = this.f60541C.f60644p - this.f60565x.f60900a;
                    if (j > 500) {
                        m9248b(j - 10);
                        return;
                    }
                }
                long j2 = this.f60547J;
                if (q < j2) {
                    sendEmptyMessageDelayed(2, j2 - q);
                } else {
                    sendEmptyMessage(2);
                }
            } else {
                removeMessages(2);
                sendEmptyMessageDelayed(2, 60 - a);
            }
        }
    }

    /* renamed from: q */
    private void m9212q() {
        if (this.f60543F == null) {
            this.f60543F = new C19838i("DFM Update") { // from class: master.flame.danmaku.a.c.2
                @Override // master.flame.danmaku.p514a.C19838i, java.lang.Thread, java.lang.Runnable
                public void run() {
                    long a = C19865c.m9098a();
                    while (!m9160b() && !HandlerC19818c.this.f60561t) {
                        long a2 = C19865c.m9098a();
                        if (HandlerC19818c.this.f60547J - (C19865c.m9098a() - a) <= 1 || HandlerC19818c.this.f60556S) {
                            long a3 = HandlerC19818c.this.m9264a(a2);
                            if (a3 >= 0 || HandlerC19818c.this.f60556S) {
                                long q = HandlerC19818c.this.f60567z.mo8751q();
                                if (q > HandlerC19818c.this.f60546I) {
                                    HandlerC19818c.this.f60565x.m8895b(q);
                                    HandlerC19818c.this.f60542E.clear();
                                }
                                if (!HandlerC19818c.this.f60539A) {
                                    HandlerC19818c.this.m9248b((long) HandlerC19818c.f60538r);
                                } else if (HandlerC19818c.this.f60541C.f60645q && HandlerC19818c.this.f60555R) {
                                    long j = HandlerC19818c.this.f60541C.f60644p - HandlerC19818c.this.f60565x.f60900a;
                                    if (j > 500) {
                                        HandlerC19818c.this.m9207v();
                                        HandlerC19818c.this.m9248b(j - 10);
                                    }
                                }
                            } else {
                                C19865c.m9097a(60 - a3);
                            }
                            a = a2;
                        } else {
                            C19865c.m9097a(1L);
                        }
                    }
                }
            };
            this.f60543F.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(16)
    /* renamed from: master.flame.danmaku.a.c$b */
    /* loaded from: classes.dex */
    public class Choreographer$FrameCallbackC19823b implements Choreographer.FrameCallback {
        private Choreographer$FrameCallbackC19823b() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            HandlerC19818c.this.sendEmptyMessage(2);
        }
    }

    @TargetApi(16)
    /* renamed from: r */
    private void m9211r() {
        if (!this.f60561t) {
            Choreographer.getInstance().postFrameCallback(this.f60559h);
            if (m9264a(C19865c.m9098a()) < 0) {
                removeMessages(2);
                return;
            }
            long q = this.f60567z.mo8751q();
            removeMessages(2);
            if (q > this.f60546I) {
                this.f60565x.m8895b(q);
                this.f60542E.clear();
            }
            if (!this.f60539A) {
                m9248b(f60538r);
            } else if (this.f60541C.f60645q && this.f60555R) {
                long j = this.f60541C.f60644p - this.f60565x.f60900a;
                if (j > 500) {
                    m9248b(j - 10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m9264a(long r12) {
        /*
            r11 = this;
            boolean r0 = r11.f60550M
            r1 = 0
            if (r0 != 0) goto Lb3
            boolean r0 = r11.f60553P
            if (r0 == 0) goto Lc
            goto Lb3
        Lc:
            r0 = 1
            r11.f60553P = r0
            long r3 = r11.f60562u
            long r12 = r12 - r3
            boolean r0 = r11.f60556S
            if (r0 == 0) goto L27
            master.flame.danmaku.a.c$a r12 = r11.f60564w
            if (r12 == 0) goto Lb0
            master.flame.danmaku.danmaku.model.f r13 = r11.f60565x
            r12.updateTimer(r13)
            master.flame.danmaku.danmaku.model.f r12 = r11.f60565x
            long r1 = r12.m8897a()
            goto Lb0
        L27:
            boolean r0 = r11.f60539A
            if (r0 == 0) goto La0
            master.flame.danmaku.danmaku.b.a$c r0 = r11.f60541C
            boolean r0 = r0.f60645q
            if (r0 != 0) goto La0
            boolean r0 = r11.f60554Q
            if (r0 == 0) goto L37
            goto La0
        L37:
            master.flame.danmaku.danmaku.model.f r0 = r11.f60565x
            long r3 = r0.f60900a
            long r12 = r12 - r3
            long r3 = r11.f60547J
            long r5 = r11.m9206w()
            long r3 = java.lang.Math.max(r3, r5)
            r5 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r0 > 0) goto L8c
            master.flame.danmaku.danmaku.b.a$c r0 = r11.f60541C
            long r5 = r0.f60642n
            long r7 = r11.f60545H
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 > 0) goto L8c
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 <= 0) goto L5b
            goto L8c
        L5b:
            long r0 = r11.f60547J
            long r5 = r12 / r0
            long r3 = r3 + r5
            long r0 = java.lang.Math.max(r0, r3)
            long r2 = r11.f60545H
            long r0 = java.lang.Math.min(r2, r0)
            long r2 = r11.f60549L
            long r4 = r0 - r2
            r6 = 3
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L87
            r6 = 8
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L87
            long r4 = r11.f60547J
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L87
            long r4 = r11.f60545H
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L87
            r0 = r2
        L87:
            long r12 = r12 - r0
            r11.f60549L = r0
            r1 = r0
            goto L8f
        L8c:
            r9 = r12
            r12 = r1
            r1 = r9
        L8f:
            r11.f60552O = r12
            master.flame.danmaku.danmaku.model.f r12 = r11.f60565x
            r12.m8895b(r1)
            master.flame.danmaku.a.c$a r12 = r11.f60564w
            if (r12 == 0) goto Lb0
            master.flame.danmaku.danmaku.model.f r13 = r11.f60565x
            r12.updateTimer(r13)
            goto Lb0
        La0:
            master.flame.danmaku.danmaku.model.f r0 = r11.f60565x
            r0.m8896a(r12)
            r11.f60552O = r1
            master.flame.danmaku.a.c$a r12 = r11.f60564w
            if (r12 == 0) goto Lb0
            master.flame.danmaku.danmaku.model.f r13 = r11.f60565x
            r12.updateTimer(r13)
        Lb0:
            r12 = 0
            r11.f60553P = r12
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: master.flame.danmaku.p514a.HandlerC19818c.m9264a(long):long");
    }

    /* renamed from: s */
    private void m9210s() {
        if (this.f60554Q) {
            m9264a(C19865c.m9098a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m9209t() {
        this.f60545H = Math.max(33L, ((float) 16) * 2.5f);
        this.f60546I = ((float) this.f60545H) * 2.5f;
        this.f60547J = Math.max(16L, 15L);
        this.f60548K = this.f60547J + 3;
    }

    /* renamed from: a */
    private void m9261a(final Runnable runnable) {
        if (this.f60557f == null) {
            this.f60557f = m9250a(this.f60567z.mo8779c(), this.f60565x, this.f60567z.getContext(), this.f60567z.getViewWidth(), this.f60567z.getViewHeight(), this.f60567z.isHardwareAccelerated(), new AbstractC19836h.AbstractC19837a() { // from class: master.flame.danmaku.a.c.3
                @Override // master.flame.danmaku.p514a.AbstractC19836h.AbstractC19837a
                /* renamed from: a */
                public void mo9166a() {
                    HandlerC19818c.this.m9209t();
                    runnable.run();
                }

                @Override // master.flame.danmaku.p514a.AbstractC19836h.AbstractC19837a
                /* renamed from: a */
                public void mo9165a(AbstractC19894d dVar) {
                    if (!dVar.m8908f()) {
                        long s = dVar.m8900s() - HandlerC19818c.this.m9222l();
                        if (s < HandlerC19818c.this.f60558g.f60740t.f60816l && (HandlerC19818c.this.f60554Q || HandlerC19818c.this.f60541C.f60645q)) {
                            HandlerC19818c.this.m9207v();
                        } else if (s > 0 && s <= HandlerC19818c.this.f60558g.f60740t.f60816l) {
                            HandlerC19818c.this.sendEmptyMessageDelayed(11, s);
                        }
                    }
                }

                @Override // master.flame.danmaku.p514a.AbstractC19836h.AbstractC19837a
                /* renamed from: b */
                public void mo9163b(AbstractC19894d dVar) {
                    if (HandlerC19818c.this.f60564w != null) {
                        HandlerC19818c.this.f60564w.danmakuShown(dVar);
                    }
                }

                @Override // master.flame.danmaku.p514a.AbstractC19836h.AbstractC19837a
                /* renamed from: b */
                public void mo9164b() {
                    if (HandlerC19818c.this.f60564w != null) {
                        HandlerC19818c.this.f60564w.drawingFinished();
                    }
                }

                @Override // master.flame.danmaku.p514a.AbstractC19836h.AbstractC19837a
                /* renamed from: c */
                public void mo9162c() {
                    HandlerC19818c.this.m9208u();
                }
            });
        } else {
            runnable.run();
        }
    }

    /* renamed from: c */
    public boolean m9243c() {
        return this.f60563v;
    }

    /* renamed from: a */
    private AbstractC19836h m9250a(boolean z, C19896f fVar, Context context, int i, int i2, boolean z2, AbstractC19836h.AbstractC19837a aVar) {
        this.f60540B = this.f60558g.m9050c();
        this.f60540B.mo8857a(i, i2);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f60540B.mo8858a(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.f60540B.mo8852b(this.f60558g.f60723c);
        this.f60540B.mo8848b(z2);
        AbstractC19836h aVar2 = z ? new C19792a(fVar, this.f60558g, aVar) : new C19825e(fVar, this.f60558g, aVar);
        aVar2.mo9175b(this.f60566y);
        aVar2.mo9174c();
        obtainMessage(10, false).sendToTarget();
        return aVar2;
    }

    /* renamed from: a */
    public void m9262a(Long l) {
        this.f60550M = true;
        this.f60551N = l.longValue();
        removeMessages(2);
        removeMessages(3);
        removeMessages(4);
        obtainMessage(4, l).sendToTarget();
    }

    /* renamed from: a */
    public void m9253a(AbstractC19894d dVar) {
        if (this.f60557f != null) {
            dVar.f60879R = this.f60558g.f60738r;
            dVar.m8920a(this.f60565x);
            this.f60557f.mo9180a(dVar);
            obtainMessage(11).sendToTarget();
        }
    }

    /* renamed from: a */
    public void m9252a(AbstractC19894d dVar, boolean z) {
        AbstractC19836h hVar = this.f60557f;
        if (!(hVar == null || dVar == null)) {
            hVar.mo9179a(dVar, z);
        }
        m9208u();
    }

    /* renamed from: d */
    public void m9239d() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    /* renamed from: e */
    public void m9236e() {
        boolean z = false;
        this.f60563v = false;
        if (Build.VERSION.SDK_INT < 16 && this.f60558g.f60742v == 0) {
            this.f60558g.f60742v = (byte) 2;
        }
        if (this.f60558g.f60742v == 0) {
            this.f60559h = new Choreographer$FrameCallbackC19823b();
        }
        if (this.f60558g.f60742v == 1) {
            z = true;
        }
        this.f60544G = z;
        sendEmptyMessage(5);
    }

    /* renamed from: f */
    public void m9234f() {
        removeMessages(3);
        m9210s();
        sendEmptyMessage(7);
    }

    /* renamed from: b */
    public void m9247b(Long l) {
        if (!this.f60539A) {
            this.f60539A = true;
            removeMessages(8);
            removeMessages(9);
            obtainMessage(8, l).sendToTarget();
        }
    }

    /* renamed from: c */
    public long m9240c(boolean z) {
        if (!this.f60539A) {
            return this.f60565x.f60900a;
        }
        this.f60539A = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.f60565x.f60900a;
    }

    /* renamed from: g */
    public void m9232g() {
        removeMessages(14);
        obtainMessage(14).sendToTarget();
    }

    /* renamed from: h */
    public boolean m9230h() {
        return this.f60539A;
    }

    /* renamed from: a */
    public AbstractC19845a.C19848c m9263a(Canvas canvas) {
        AbstractC19870a aVar;
        boolean d;
        if (this.f60557f == null) {
            return this.f60541C;
        }
        if (!this.f60554Q && (aVar = this.f60558g.f60733m) != null && ((d = aVar.m9085d()) || !this.f60561t)) {
            int b = aVar.m9087b();
            if (b == 2) {
                long j = this.f60565x.f60900a;
                long a = aVar.m9088a();
                long j2 = a - j;
                if (Math.abs(j2) > aVar.m9086c()) {
                    if (d && this.f60561t) {
                        m9239d();
                    }
                    this.f60557f.mo9182a(j, a, j2);
                    this.f60565x.m8896a(a);
                    this.f60562u -= j2;
                    this.f60552O = 0L;
                }
            } else if (b == 1 && d && !this.f60561t) {
                m9234f();
            }
        }
        this.f60540B.mo8932a((AbstractC19892b) canvas);
        this.f60541C.m9114a(this.f60557f.mo9181a(this.f60540B));
        m9205x();
        return this.f60541C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m9208u() {
        if (this.f60561t && this.f60539A) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m9207v() {
        if (this.f60554Q) {
            AbstractC19836h hVar = this.f60557f;
            if (hVar != null) {
                hVar.mo9170f();
            }
            if (this.f60544G) {
                synchronized (this) {
                    this.f60542E.clear();
                }
                synchronized (this.f60557f) {
                    this.f60557f.notifyAll();
                }
            } else {
                this.f60542E.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.f60554Q = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9248b(long j) {
        if (!m9249b() && m9243c() && !this.f60550M) {
            this.f60541C.f60646r = C19865c.m9098a();
            this.f60554Q = true;
            if (this.f60544G) {
                if (this.f60543F != null) {
                    try {
                        synchronized (this.f60557f) {
                            if (j == f60538r) {
                                this.f60557f.wait();
                            } else {
                                this.f60557f.wait(j);
                            }
                            sendEmptyMessage(11);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            } else if (j == f60538r) {
                removeMessages(11);
                removeMessages(2);
            } else {
                removeMessages(11);
                removeMessages(2);
                sendEmptyMessageDelayed(11, j);
            }
        }
    }

    /* renamed from: w */
    private synchronized long m9206w() {
        int size = this.f60542E.size();
        if (size <= 0) {
            return 0L;
        }
        Long peekFirst = this.f60542E.peekFirst();
        Long peekLast = this.f60542E.peekLast();
        if (!(peekFirst == null || peekLast == null)) {
            return (peekLast.longValue() - peekFirst.longValue()) / size;
        }
        return 0L;
    }

    /* renamed from: x */
    private synchronized void m9205x() {
        this.f60542E.addLast(Long.valueOf(C19865c.m9098a()));
        if (this.f60542E.size() > 500) {
            this.f60542E.removeFirst();
        }
    }

    /* renamed from: i */
    public AbstractC19910n m9228i() {
        return this.f60540B;
    }

    /* renamed from: a */
    public void m9265a(int i, int i2) {
        AbstractC19892b bVar = this.f60540B;
        if (bVar != null) {
            if (bVar.mo8846e() != i || this.f60540B.mo8845f() != i2) {
                this.f60540B.mo8857a(i, i2);
                obtainMessage(10, true).sendToTarget();
            }
        }
    }

    /* renamed from: d */
    public void m9237d(boolean z) {
        AbstractC19836h hVar = this.f60557f;
        if (hVar != null) {
            hVar.mo9178a(z);
        }
    }

    /* renamed from: j */
    public void m9226j() {
        AbstractC19836h hVar = this.f60557f;
        if (hVar != null) {
            hVar.mo9172d();
        }
    }

    /* renamed from: k */
    public AbstractC19903m m9224k() {
        AbstractC19836h hVar = this.f60557f;
        if (hVar != null) {
            return hVar.mo9176b(m9222l());
        }
        return null;
    }

    /* renamed from: l */
    public long m9222l() {
        long j;
        long j2;
        if (!this.f60563v) {
            return 0L;
        }
        if (this.f60550M) {
            return this.f60551N;
        }
        if (this.f60561t || !this.f60554Q) {
            j = this.f60565x.f60900a;
            j2 = this.f60552O;
        } else {
            j = C19865c.m9098a();
            j2 = this.f60562u;
        }
        return j - j2;
    }

    /* renamed from: m */
    public void m9220m() {
        obtainMessage(13).sendToTarget();
    }

    /* renamed from: n */
    public DanmakuContext m9218n() {
        return this.f60558g;
    }
}
