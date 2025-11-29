package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: com.google.android.exoplayer2.video.v */
/* loaded from: classes.dex */
public final class C4630v {

    /* renamed from: a */
    private final C4619n f17802a = new C4619n();

    /* renamed from: b */
    private final WindowManager f17803b;

    /* renamed from: c */
    private final Choreographer$FrameCallbackC4632b f17804c;

    /* renamed from: d */
    private final C4631a f17805d;

    /* renamed from: e */
    private boolean f17806e;

    /* renamed from: f */
    private Surface f17807f;

    /* renamed from: g */
    private float f17808g;

    /* renamed from: h */
    private float f17809h;

    /* renamed from: i */
    private float f17810i;

    /* renamed from: j */
    private float f17811j;

    /* renamed from: k */
    private long f17812k;

    /* renamed from: l */
    private long f17813l;

    /* renamed from: m */
    private long f17814m;

    /* renamed from: n */
    private long f17815n;

    /* renamed from: o */
    private long f17816o;

    /* renamed from: p */
    private long f17817p;

    /* renamed from: q */
    private long f17818q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.v$a */
    /* loaded from: classes.dex */
    public final class C4631a implements DisplayManager.DisplayListener {

        /* renamed from: a */
        private final DisplayManager f17819a;

        public C4631a(DisplayManager displayManager) {
            this.f17819a = displayManager;
        }

        /* renamed from: a */
        public void m10801a() {
            this.f17819a.registerDisplayListener(this, C2476p0.m17359w());
        }

        /* renamed from: b */
        public void m10800b() {
            this.f17819a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                C4630v.this.m10804r();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.v$b */
    /* loaded from: classes.dex */
    private static final class Choreographer$FrameCallbackC4632b implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: a */
        private static final Choreographer$FrameCallbackC4632b f17821a = new Choreographer$FrameCallbackC4632b();

        /* renamed from: b */
        public volatile long f17822b = -9223372036854775807L;

        /* renamed from: c */
        private final Handler f17823c;

        /* renamed from: d */
        private final HandlerThread f17824d;

        /* renamed from: e */
        private Choreographer f17825e;

        /* renamed from: f */
        private int f17826f;

        private Choreographer$FrameCallbackC4632b() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f17824d = handlerThread;
            handlerThread.start();
            Handler m17361v = C2476p0.m17361v(handlerThread.getLooper(), this);
            this.f17823c = m17361v;
            m17361v.sendEmptyMessage(0);
        }

        /* renamed from: b */
        private void m10798b() {
            int i = this.f17826f + 1;
            this.f17826f = i;
            if (i == 1) {
                ((Choreographer) C2445f.m17560e(this.f17825e)).postFrameCallback(this);
            }
        }

        /* renamed from: c */
        private void m10797c() {
            this.f17825e = Choreographer.getInstance();
        }

        /* renamed from: d */
        public static Choreographer$FrameCallbackC4632b m10796d() {
            return f17821a;
        }

        /* renamed from: f */
        private void m10794f() {
            int i = this.f17826f - 1;
            this.f17826f = i;
            if (i == 0) {
                ((Choreographer) C2445f.m17560e(this.f17825e)).removeFrameCallback(this);
                this.f17822b = -9223372036854775807L;
            }
        }

        /* renamed from: a */
        public void m10799a() {
            this.f17823c.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f17822b = j;
            ((Choreographer) C2445f.m17560e(this.f17825e)).postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public void m10795e() {
            this.f17823c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m10797c();
                return true;
            } else if (i == 1) {
                m10798b();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m10794f();
                return true;
            }
        }
    }

    public C4630v(Context context) {
        C4631a c4631a = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f17803b = (WindowManager) context.getSystemService("window");
        } else {
            this.f17803b = null;
        }
        if (this.f17803b != null) {
            this.f17805d = C2476p0.f10472a >= 17 ? m10816f((Context) C2445f.m17560e(context)) : c4631a;
            this.f17804c = Choreographer$FrameCallbackC4632b.m10796d();
        } else {
            this.f17805d = null;
            this.f17804c = null;
        }
        this.f17812k = -9223372036854775807L;
        this.f17813l = -9223372036854775807L;
        this.f17808g = -1.0f;
        this.f17811j = 1.0f;
    }

    /* renamed from: c */
    private static boolean m10819c(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* renamed from: d */
    private void m10818d() {
        Surface surface;
        if (C2476p0.f10472a < 30 || (surface = this.f17807f) == null || this.f17810i == 0.0f) {
            return;
        }
        this.f17810i = 0.0f;
        m10805q(surface, 0.0f);
    }

    /* renamed from: e */
    private static long m10817e(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j5 = j3 + j5;
            j4 = j5;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    /* renamed from: f */
    private C4631a m10816f(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C4631a(displayManager);
    }

    /* renamed from: p */
    private void m10806p() {
        this.f17814m = 0L;
        this.f17817p = -1L;
        this.f17815n = -1L;
    }

    /* renamed from: q */
    private static void m10805q(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            C2485u.m17300d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m10804r() {
        long j;
        Display defaultDisplay = ((WindowManager) C2445f.m17560e(this.f17803b)).getDefaultDisplay();
        if (defaultDisplay != null) {
            long refreshRate = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.f17812k = refreshRate;
            j = (refreshRate * 80) / 100;
        } else {
            C2485u.m17296h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j = -9223372036854775807L;
            this.f17812k = -9223372036854775807L;
        }
        this.f17813l = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        if (java.lang.Math.abs(r0 - r8.f17809h) >= (r8.f17802a.m10903e() && (r8.f17802a.m10904d() > 5000000000L ? 1 : (r8.f17802a.m10904d() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
        if (r8.f17802a.m10905c() >= 30) goto L26;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10803s() {
        if (C2476p0.f10472a < 30 || this.f17807f == null) {
            return;
        }
        float m10906b = this.f17802a.m10903e() ? this.f17802a.m10906b() : this.f17808g;
        float f = this.f17809h;
        if (m10906b == f) {
            return;
        }
        boolean z = true;
        int i = (m10906b > (-1.0f) ? 1 : (m10906b == (-1.0f) ? 0 : -1));
        if (i == 0 || f == -1.0f) {
            if (i == 0) {
            }
            if (!z) {
                return;
            }
            this.f17809h = m10906b;
            m10802t(false);
        }
    }

    /* renamed from: t */
    private void m10802t(boolean z) {
        Surface surface;
        if (C2476p0.f10472a < 30 || (surface = this.f17807f) == null) {
            return;
        }
        float f = 0.0f;
        if (this.f17806e) {
            float f2 = this.f17809h;
            if (f2 != -1.0f) {
                f = this.f17811j * f2;
            }
        }
        if (!z && this.f17810i == f) {
            return;
        }
        this.f17810i = f;
        m10805q(surface, f);
    }

    /* renamed from: b */
    public long m10820b(long j) {
        long j2;
        Choreographer$FrameCallbackC4632b choreographer$FrameCallbackC4632b;
        if (this.f17817p != -1 && this.f17802a.m10903e()) {
            long m10907a = this.f17818q + (((float) (this.f17802a.m10907a() * (this.f17814m - this.f17817p))) / this.f17811j);
            if (m10819c(j, m10907a)) {
                j2 = m10907a;
                this.f17815n = this.f17814m;
                this.f17816o = j2;
                choreographer$FrameCallbackC4632b = this.f17804c;
                if (choreographer$FrameCallbackC4632b != null || this.f17812k == -9223372036854775807L) {
                    return j2;
                }
                long j3 = choreographer$FrameCallbackC4632b.f17822b;
                return j3 == -9223372036854775807L ? j2 : m10817e(j2, j3, this.f17812k) - this.f17813l;
            }
            m10806p();
        }
        j2 = j;
        this.f17815n = this.f17814m;
        this.f17816o = j2;
        choreographer$FrameCallbackC4632b = this.f17804c;
        if (choreographer$FrameCallbackC4632b != null) {
        }
        return j2;
    }

    @TargetApi(17)
    /* renamed from: g */
    public void m10815g() {
        if (this.f17803b != null) {
            C4631a c4631a = this.f17805d;
            if (c4631a != null) {
                c4631a.m10800b();
            }
            ((Choreographer$FrameCallbackC4632b) C2445f.m17560e(this.f17804c)).m10795e();
        }
    }

    @TargetApi(17)
    /* renamed from: h */
    public void m10814h() {
        if (this.f17803b != null) {
            ((Choreographer$FrameCallbackC4632b) C2445f.m17560e(this.f17804c)).m10799a();
            C4631a c4631a = this.f17805d;
            if (c4631a != null) {
                c4631a.m10801a();
            }
            m10804r();
        }
    }

    /* renamed from: i */
    public void m10813i(float f) {
        this.f17808g = f;
        this.f17802a.m10901g();
        m10803s();
    }

    /* renamed from: j */
    public void m10812j(long j) {
        long j2 = this.f17815n;
        if (j2 != -1) {
            this.f17817p = j2;
            this.f17818q = this.f17816o;
        }
        this.f17814m++;
        this.f17802a.m10902f(j * 1000);
        m10803s();
    }

    /* renamed from: k */
    public void m10811k(float f) {
        this.f17811j = f;
        m10806p();
        m10802t(false);
    }

    /* renamed from: l */
    public void m10810l() {
        m10806p();
    }

    /* renamed from: m */
    public void m10809m() {
        this.f17806e = true;
        m10806p();
        m10802t(false);
    }

    /* renamed from: n */
    public void m10808n() {
        this.f17806e = false;
        m10818d();
    }

    /* renamed from: o */
    public void m10807o(Surface surface) {
        if (surface instanceof C4616m) {
            surface = null;
        }
        if (this.f17807f == surface) {
            return;
        }
        m10818d();
        this.f17807f = surface;
        m10802t(true);
    }
}
