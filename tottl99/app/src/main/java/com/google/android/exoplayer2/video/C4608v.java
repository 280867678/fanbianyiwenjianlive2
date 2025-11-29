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
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: com.google.android.exoplayer2.video.v */
/* loaded from: classes.dex */
public final class C4608v {

    /* renamed from: a */
    private final C4597n f17789a = new C4597n();

    /* renamed from: b */
    private final WindowManager f17790b;

    /* renamed from: c */
    private final Choreographer$FrameCallbackC4610b f17791c;

    /* renamed from: d */
    private final C4609a f17792d;

    /* renamed from: e */
    private boolean f17793e;

    /* renamed from: f */
    private Surface f17794f;

    /* renamed from: g */
    private float f17795g;

    /* renamed from: h */
    private float f17796h;

    /* renamed from: i */
    private float f17797i;

    /* renamed from: j */
    private float f17798j;

    /* renamed from: k */
    private long f17799k;

    /* renamed from: l */
    private long f17800l;

    /* renamed from: m */
    private long f17801m;

    /* renamed from: n */
    private long f17802n;

    /* renamed from: o */
    private long f17803o;

    /* renamed from: p */
    private long f17804p;

    /* renamed from: q */
    private long f17805q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.v$a */
    /* loaded from: classes.dex */
    public final class C4609a implements DisplayManager.DisplayListener {

        /* renamed from: a */
        private final DisplayManager f17806a;

        public C4609a(DisplayManager displayManager) {
            this.f17806a = displayManager;
        }

        /* renamed from: a */
        public void mo15962a() {
            this.f17806a.registerDisplayListener(this, C2458p0.m11990w());
        }

        /* renamed from: b */
        public void mo15963b() {
            this.f17806a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                C4608v.this.m19968r();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.v$b */
    /* loaded from: classes.dex */
    private static final class Choreographer$FrameCallbackC4610b implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: a */
        private static final Choreographer$FrameCallbackC4610b f17808a = new Choreographer$FrameCallbackC4610b();

        /* renamed from: b */
        public volatile long f17809b = -9223372036854775807L;

        /* renamed from: c */
        private final Handler f17810c;

        /* renamed from: d */
        private final HandlerThread f17811d;

        /* renamed from: e */
        private Choreographer f17812e;

        /* renamed from: f */
        private int f17813f;

        private Choreographer$FrameCallbackC4610b() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f17811d = handlerThread;
            handlerThread.start();
            Handler m11988v = C2458p0.m11988v(handlerThread.getLooper(), this);
            this.f17810c = m11988v;
            m11988v.sendEmptyMessage(0);
        }

        /* renamed from: b */
        private void m19983b() {
            int i = this.f17813f + 1;
            this.f17813f = i;
            if (i == 1) {
                ((Choreographer) C2427f.m11766e(this.f17812e)).postFrameCallback(this);
            }
        }

        /* renamed from: c */
        private void m19984c() {
            this.f17812e = Choreographer.getInstance();
        }

        /* renamed from: d */
        public static Choreographer$FrameCallbackC4610b m19985d() {
            return f17808a;
        }

        /* renamed from: f */
        private void m19986f() {
            int i = this.f17813f - 1;
            this.f17813f = i;
            if (i == 0) {
                ((Choreographer) C2427f.m11766e(this.f17812e)).removeFrameCallback(this);
                this.f17809b = -9223372036854775807L;
            }
        }

        /* renamed from: a */
        public void mo15967a() {
            this.f17810c.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f17809b = j;
            ((Choreographer) C2427f.m11766e(this.f17812e)).postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public void mo15969e() {
            this.f17810c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m19984c();
                return true;
            } else if (i == 1) {
                m19983b();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m19986f();
                return true;
            }
        }
    }

    public C4608v(Context context) {
        C4609a c4609a = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f17790b = (WindowManager) context.getSystemService("window");
        } else {
            this.f17790b = null;
        }
        if (this.f17790b != null) {
            this.f17792d = C2458p0.f10466a >= 17 ? m19965f((Context) C2427f.m11766e(context)) : c4609a;
            this.f17791c = Choreographer$FrameCallbackC4610b.m19985d();
        } else {
            this.f17792d = null;
            this.f17791c = null;
        }
        this.f17799k = -9223372036854775807L;
        this.f17800l = -9223372036854775807L;
        this.f17795g = -1.0f;
        this.f17798j = 1.0f;
    }

    /* renamed from: c */
    private static boolean m19962c(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* renamed from: d */
    private void m19963d() {
        Surface surface;
        if (C2458p0.f10466a < 30 || (surface = this.f17794f) == null || this.f17797i == 0.0f) {
            return;
        }
        this.f17797i = 0.0f;
        m19967q(surface, 0.0f);
    }

    /* renamed from: e */
    private static long m19964e(long j, long j2, long j3) {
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
    private C4609a m19965f(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C4609a(displayManager);
    }

    /* renamed from: p */
    private void m19966p() {
        this.f17801m = 0L;
        this.f17804p = -1L;
        this.f17802n = -1L;
    }

    /* renamed from: q */
    private static void m19967q(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            C2467u.m12050d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m19968r() {
        long j;
        Display defaultDisplay = ((WindowManager) C2427f.m11766e(this.f17790b)).getDefaultDisplay();
        if (defaultDisplay != null) {
            long refreshRate = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.f17799k = refreshRate;
            j = (refreshRate * 80) / 100;
        } else {
            C2467u.m12054h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j = -9223372036854775807L;
            this.f17799k = -9223372036854775807L;
        }
        this.f17800l = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        if (java.lang.Math.abs(r0 - r8.f17796h) >= (r8.f17789a.mo15923e() && (r8.f17789a.mo15922d() > 5000000000L ? 1 : (r8.f17789a.mo15922d() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
        if (r8.f17789a.mo15921c() >= 30) goto L26;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19969s() {
        if (C2458p0.f10466a < 30 || this.f17794f == null) {
            return;
        }
        float mo15920b = this.f17789a.mo15923e() ? this.f17789a.mo15920b() : this.f17795g;
        float f = this.f17796h;
        if (mo15920b == f) {
            return;
        }
        boolean z = true;
        int i = (mo15920b > (-1.0f) ? 1 : (mo15920b == (-1.0f) ? 0 : -1));
        if (i == 0 || f == -1.0f) {
            if (i == 0) {
            }
            if (!z) {
                return;
            }
            this.f17796h = mo15920b;
            m19970t(false);
        }
    }

    /* renamed from: t */
    private void m19970t(boolean z) {
        Surface surface;
        if (C2458p0.f10466a < 30 || (surface = this.f17794f) == null) {
            return;
        }
        float f = 0.0f;
        if (this.f17793e) {
            float f2 = this.f17796h;
            if (f2 != -1.0f) {
                f = this.f17798j * f2;
            }
        }
        if (!z && this.f17797i == f) {
            return;
        }
        this.f17797i = f;
        m19967q(surface, f);
    }

    /* renamed from: b */
    public long mo15952b(long j) {
        long j2;
        Choreographer$FrameCallbackC4610b choreographer$FrameCallbackC4610b;
        if (this.f17804p != -1 && this.f17789a.mo15923e()) {
            long mo15919a = this.f17805q + (((float) (this.f17789a.mo15919a() * (this.f17801m - this.f17804p))) / this.f17798j);
            if (m19962c(j, mo15919a)) {
                j2 = mo15919a;
                this.f17802n = this.f17801m;
                this.f17803o = j2;
                choreographer$FrameCallbackC4610b = this.f17791c;
                if (choreographer$FrameCallbackC4610b != null || this.f17799k == -9223372036854775807L) {
                    return j2;
                }
                long j3 = choreographer$FrameCallbackC4610b.f17809b;
                return j3 == -9223372036854775807L ? j2 : m19964e(j2, j3, this.f17799k) - this.f17800l;
            }
            m19966p();
        }
        j2 = j;
        this.f17802n = this.f17801m;
        this.f17803o = j2;
        choreographer$FrameCallbackC4610b = this.f17791c;
        if (choreographer$FrameCallbackC4610b != null) {
        }
        return j2;
    }

    @TargetApi(17)
    /* renamed from: g */
    public void mo15953g() {
        if (this.f17790b != null) {
            C4609a c4609a = this.f17792d;
            if (c4609a != null) {
                c4609a.mo15963b();
            }
            ((Choreographer$FrameCallbackC4610b) C2427f.m11766e(this.f17791c)).mo15969e();
        }
    }

    @TargetApi(17)
    /* renamed from: h */
    public void mo15954h() {
        if (this.f17790b != null) {
            ((Choreographer$FrameCallbackC4610b) C2427f.m11766e(this.f17791c)).mo15967a();
            C4609a c4609a = this.f17792d;
            if (c4609a != null) {
                c4609a.mo15962a();
            }
            m19968r();
        }
    }

    /* renamed from: i */
    public void mo15955i(float f) {
        this.f17795g = f;
        this.f17789a.mo15925g();
        m19969s();
    }

    /* renamed from: j */
    public void mo15956j(long j) {
        long j2 = this.f17802n;
        if (j2 != -1) {
            this.f17804p = j2;
            this.f17805q = this.f17803o;
        }
        this.f17801m++;
        this.f17789a.mo15924f(j * 1000);
        m19969s();
    }

    /* renamed from: k */
    public void mo15957k(float f) {
        this.f17798j = f;
        m19966p();
        m19970t(false);
    }

    /* renamed from: l */
    public void mo15958l() {
        m19966p();
    }

    /* renamed from: m */
    public void mo15959m() {
        this.f17793e = true;
        m19966p();
        m19970t(false);
    }

    /* renamed from: n */
    public void mo15960n() {
        this.f17793e = false;
        m19963d();
    }

    /* renamed from: o */
    public void mo15961o(Surface surface) {
        if (surface instanceof C4594m) {
            surface = null;
        }
        if (this.f17794f == surface) {
            return;
        }
        m19963d();
        this.f17794f = surface;
        m19970t(true);
    }
}
