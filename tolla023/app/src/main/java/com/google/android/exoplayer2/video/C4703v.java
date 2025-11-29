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
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: com.google.android.exoplayer2.video.v */
/* loaded from: classes.dex */
public final class C4703v {

    /* renamed from: a */
    private final C4692n f17975a = new C4692n();

    /* renamed from: b */
    private final WindowManager f17976b;

    /* renamed from: c */
    private final Choreographer$FrameCallbackC4705b f17977c;

    /* renamed from: d */
    private final C4704a f17978d;

    /* renamed from: e */
    private boolean f17979e;

    /* renamed from: f */
    private Surface f17980f;

    /* renamed from: g */
    private float f17981g;

    /* renamed from: h */
    private float f17982h;

    /* renamed from: i */
    private float f17983i;

    /* renamed from: j */
    private float f17984j;

    /* renamed from: k */
    private long f17985k;

    /* renamed from: l */
    private long f17986l;

    /* renamed from: m */
    private long f17987m;

    /* renamed from: n */
    private long f17988n;

    /* renamed from: o */
    private long f17989o;

    /* renamed from: p */
    private long f17990p;

    /* renamed from: q */
    private long f17991q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.v$a */
    /* loaded from: classes.dex */
    public final class C4704a implements DisplayManager.DisplayListener {

        /* renamed from: a */
        private final DisplayManager f17992a;

        public C4704a(DisplayManager displayManager) {
            this.f17992a = displayManager;
        }

        /* renamed from: a */
        public void m11711a() {
            this.f17992a.registerDisplayListener(this, C2500p0.m18366w());
        }

        /* renamed from: b */
        public void m11710b() {
            this.f17992a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                C4703v.this.m11714r();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.v$b */
    /* loaded from: classes.dex */
    private static final class Choreographer$FrameCallbackC4705b implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: a */
        private static final Choreographer$FrameCallbackC4705b f17994a = new Choreographer$FrameCallbackC4705b();

        /* renamed from: b */
        public volatile long f17995b = -9223372036854775807L;

        /* renamed from: c */
        private final Handler f17996c;

        /* renamed from: d */
        private final HandlerThread f17997d;

        /* renamed from: e */
        private Choreographer f17998e;

        /* renamed from: f */
        private int f17999f;

        private Choreographer$FrameCallbackC4705b() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f17997d = handlerThread;
            handlerThread.start();
            Handler m18368v = C2500p0.m18368v(handlerThread.getLooper(), this);
            this.f17996c = m18368v;
            m18368v.sendEmptyMessage(0);
        }

        /* renamed from: b */
        private void m11708b() {
            int i = this.f17999f + 1;
            this.f17999f = i;
            if (i == 1) {
                ((Choreographer) C2469f.m18567e(this.f17998e)).postFrameCallback(this);
            }
        }

        /* renamed from: c */
        private void m11707c() {
            this.f17998e = Choreographer.getInstance();
        }

        /* renamed from: d */
        public static Choreographer$FrameCallbackC4705b m11706d() {
            return f17994a;
        }

        /* renamed from: f */
        private void m11704f() {
            int i = this.f17999f - 1;
            this.f17999f = i;
            if (i == 0) {
                ((Choreographer) C2469f.m18567e(this.f17998e)).removeFrameCallback(this);
                this.f17995b = -9223372036854775807L;
            }
        }

        /* renamed from: a */
        public void m11709a() {
            this.f17996c.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f17995b = j;
            ((Choreographer) C2469f.m18567e(this.f17998e)).postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public void m11705e() {
            this.f17996c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m11707c();
                return true;
            } else if (i == 1) {
                m11708b();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m11704f();
                return true;
            }
        }
    }

    public C4703v(Context context) {
        C4704a c4704a = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f17976b = (WindowManager) context.getSystemService("window");
        } else {
            this.f17976b = null;
        }
        if (this.f17976b != null) {
            this.f17978d = C2500p0.f10500a >= 17 ? m11726f((Context) C2469f.m18567e(context)) : c4704a;
            this.f17977c = Choreographer$FrameCallbackC4705b.m11706d();
        } else {
            this.f17978d = null;
            this.f17977c = null;
        }
        this.f17985k = -9223372036854775807L;
        this.f17986l = -9223372036854775807L;
        this.f17981g = -1.0f;
        this.f17984j = 1.0f;
    }

    /* renamed from: c */
    private static boolean m11729c(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* renamed from: d */
    private void m11728d() {
        Surface surface;
        if (C2500p0.f10500a < 30 || (surface = this.f17980f) == null || this.f17983i == 0.0f) {
            return;
        }
        this.f17983i = 0.0f;
        m11715q(surface, 0.0f);
    }

    /* renamed from: e */
    private static long m11727e(long j, long j2, long j3) {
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
    private C4704a m11726f(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C4704a(displayManager);
    }

    /* renamed from: p */
    private void m11716p() {
        this.f17987m = 0L;
        this.f17990p = -1L;
        this.f17988n = -1L;
    }

    /* renamed from: q */
    private static void m11715q(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            C2509u.m18307d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m11714r() {
        long j;
        Display defaultDisplay = ((WindowManager) C2469f.m18567e(this.f17976b)).getDefaultDisplay();
        if (defaultDisplay != null) {
            long refreshRate = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.f17985k = refreshRate;
            j = (refreshRate * 80) / 100;
        } else {
            C2509u.m18303h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j = -9223372036854775807L;
            this.f17985k = -9223372036854775807L;
        }
        this.f17986l = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        if (java.lang.Math.abs(r0 - r8.f17982h) >= (r8.f17975a.m11813e() && (r8.f17975a.m11814d() > 5000000000L ? 1 : (r8.f17975a.m11814d() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
        if (r8.f17975a.m11815c() >= 30) goto L26;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11713s() {
        if (C2500p0.f10500a < 30 || this.f17980f == null) {
            return;
        }
        float m11816b = this.f17975a.m11813e() ? this.f17975a.m11816b() : this.f17981g;
        float f = this.f17982h;
        if (m11816b == f) {
            return;
        }
        boolean z = true;
        int i = (m11816b > (-1.0f) ? 1 : (m11816b == (-1.0f) ? 0 : -1));
        if (i == 0 || f == -1.0f) {
            if (i == 0) {
            }
            if (!z) {
                return;
            }
            this.f17982h = m11816b;
            m11712t(false);
        }
    }

    /* renamed from: t */
    private void m11712t(boolean z) {
        Surface surface;
        if (C2500p0.f10500a < 30 || (surface = this.f17980f) == null) {
            return;
        }
        float f = 0.0f;
        if (this.f17979e) {
            float f2 = this.f17982h;
            if (f2 != -1.0f) {
                f = this.f17984j * f2;
            }
        }
        if (!z && this.f17983i == f) {
            return;
        }
        this.f17983i = f;
        m11715q(surface, f);
    }

    /* renamed from: b */
    public long m11730b(long j) {
        long j2;
        Choreographer$FrameCallbackC4705b choreographer$FrameCallbackC4705b;
        if (this.f17990p != -1 && this.f17975a.m11813e()) {
            long m11817a = this.f17991q + (((float) (this.f17975a.m11817a() * (this.f17987m - this.f17990p))) / this.f17984j);
            if (m11729c(j, m11817a)) {
                j2 = m11817a;
                this.f17988n = this.f17987m;
                this.f17989o = j2;
                choreographer$FrameCallbackC4705b = this.f17977c;
                if (choreographer$FrameCallbackC4705b != null || this.f17985k == -9223372036854775807L) {
                    return j2;
                }
                long j3 = choreographer$FrameCallbackC4705b.f17995b;
                return j3 == -9223372036854775807L ? j2 : m11727e(j2, j3, this.f17985k) - this.f17986l;
            }
            m11716p();
        }
        j2 = j;
        this.f17988n = this.f17987m;
        this.f17989o = j2;
        choreographer$FrameCallbackC4705b = this.f17977c;
        if (choreographer$FrameCallbackC4705b != null) {
        }
        return j2;
    }

    @TargetApi(17)
    /* renamed from: g */
    public void m11725g() {
        if (this.f17976b != null) {
            C4704a c4704a = this.f17978d;
            if (c4704a != null) {
                c4704a.m11710b();
            }
            ((Choreographer$FrameCallbackC4705b) C2469f.m18567e(this.f17977c)).m11705e();
        }
    }

    @TargetApi(17)
    /* renamed from: h */
    public void m11724h() {
        if (this.f17976b != null) {
            ((Choreographer$FrameCallbackC4705b) C2469f.m18567e(this.f17977c)).m11709a();
            C4704a c4704a = this.f17978d;
            if (c4704a != null) {
                c4704a.m11711a();
            }
            m11714r();
        }
    }

    /* renamed from: i */
    public void m11723i(float f) {
        this.f17981g = f;
        this.f17975a.m11811g();
        m11713s();
    }

    /* renamed from: j */
    public void m11722j(long j) {
        long j2 = this.f17988n;
        if (j2 != -1) {
            this.f17990p = j2;
            this.f17991q = this.f17989o;
        }
        this.f17987m++;
        this.f17975a.m11812f(j * 1000);
        m11713s();
    }

    /* renamed from: k */
    public void m11721k(float f) {
        this.f17984j = f;
        m11716p();
        m11712t(false);
    }

    /* renamed from: l */
    public void m11720l() {
        m11716p();
    }

    /* renamed from: m */
    public void m11719m() {
        this.f17979e = true;
        m11716p();
        m11712t(false);
    }

    /* renamed from: n */
    public void m11718n() {
        this.f17979e = false;
        m11728d();
    }

    /* renamed from: o */
    public void m11717o(Surface surface) {
        if (surface instanceof C4689m) {
            surface = null;
        }
        if (this.f17980f == surface) {
            return;
        }
        m11728d();
        this.f17980f = surface;
        m11712t(true);
    }
}
