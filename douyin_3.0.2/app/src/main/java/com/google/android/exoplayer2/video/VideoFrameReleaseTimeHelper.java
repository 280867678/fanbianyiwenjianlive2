package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.C2493ab;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.d */
/* loaded from: classes.dex */
public final class VideoFrameReleaseTimeHelper {

    /* renamed from: a */
    private static final long f18594a = 500;

    /* renamed from: b */
    private static final long f18595b = 20000000;

    /* renamed from: c */
    private static final long f18596c = 80;

    /* renamed from: d */
    private static final int f18597d = 6;

    /* renamed from: e */
    private final WindowManager f18598e;

    /* renamed from: f */
    private final Choreographer$FrameCallbackC2510b f18599f;

    /* renamed from: g */
    private final C2509a f18600g;

    /* renamed from: h */
    private long f18601h;

    /* renamed from: i */
    private long f18602i;

    /* renamed from: j */
    private long f18603j;

    /* renamed from: k */
    private long f18604k;

    /* renamed from: l */
    private long f18605l;

    /* renamed from: m */
    private boolean f18606m;

    /* renamed from: n */
    private long f18607n;

    /* renamed from: o */
    private long f18608o;

    /* renamed from: p */
    private long f18609p;

    public VideoFrameReleaseTimeHelper() {
        this(null);
    }

    public VideoFrameReleaseTimeHelper(@Nullable Context context) {
        C2509a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f18598e = (WindowManager) context.getSystemService("window");
        } else {
            this.f18598e = null;
        }
        if (this.f18598e != null) {
            this.f18600g = C2493ab.f18334a >= 17 ? m20041a(context) : aVar;
            this.f18599f = Choreographer$FrameCallbackC2510b.m20034a();
        } else {
            this.f18600g = null;
            this.f18599f = null;
        }
        this.f18601h = C2061C.f13111b;
        this.f18602i = C2061C.f13111b;
    }

    /* renamed from: a */
    public void m20044a() {
        this.f18606m = false;
        if (this.f18598e != null) {
            this.f18599f.m20033b();
            C2509a aVar = this.f18600g;
            if (aVar != null) {
                aVar.m20036a();
            }
            m20037c();
        }
    }

    /* renamed from: b */
    public void m20039b() {
        if (this.f18598e != null) {
            C2509a aVar = this.f18600g;
            if (aVar != null) {
                aVar.m20035b();
            }
            this.f18599f.m20032c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m20043a(long r11, long r13) {
        /*
            r10 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r11
            boolean r2 = r10.f18606m
            if (r2 == 0) goto L_0x0044
            long r2 = r10.f18603j
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0019
            long r2 = r10.f18609p
            r4 = 1
            long r2 = r2 + r4
            r10.f18609p = r2
            long r2 = r10.f18605l
            r10.f18604k = r2
        L_0x0019:
            long r2 = r10.f18609p
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x003c
            long r4 = r10.f18608o
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.f18604k
            long r2 = r2 + r4
            boolean r4 = r10.m20038b(r2, r13)
            if (r4 == 0) goto L_0x0035
            r10.f18606m = r6
            r4 = r13
            r2 = r0
            goto L_0x0046
        L_0x0035:
            long r4 = r10.f18607n
            long r4 = r4 + r2
            long r6 = r10.f18608o
            long r4 = r4 - r6
            goto L_0x0046
        L_0x003c:
            boolean r2 = r10.m20038b(r0, r13)
            if (r2 == 0) goto L_0x0044
            r10.f18606m = r6
        L_0x0044:
            r4 = r13
            r2 = r0
        L_0x0046:
            boolean r6 = r10.f18606m
            if (r6 != 0) goto L_0x0055
            r10.f18608o = r0
            r10.f18607n = r13
            r13 = 0
            r10.f18609p = r13
            r13 = 1
            r10.f18606m = r13
        L_0x0055:
            r10.f18603j = r11
            r10.f18605l = r2
            com.google.android.exoplayer2.video.d$b r11 = r10.f18599f
            if (r11 == 0) goto L_0x007a
            long r12 = r10.f18601h
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L_0x0069
            goto L_0x007a
        L_0x0069:
            long r6 = r11.f18616a
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x0070
            return r4
        L_0x0070:
            long r8 = r10.f18601h
            long r11 = m20042a(r4, r6, r8)
            long r13 = r10.f18602i
            long r11 = r11 - r13
            return r11
        L_0x007a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper.m20043a(long, long):long");
    }

    @TargetApi(17)
    /* renamed from: a */
    private C2509a m20041a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C2509a(displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20037c() {
        Display defaultDisplay = this.f18598e.getDefaultDisplay();
        if (defaultDisplay != null) {
            this.f18601h = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.f18602i = (this.f18601h * f18596c) / 100;
        }
    }

    /* renamed from: b */
    private boolean m20038b(long j, long j2) {
        return Math.abs((j2 - this.f18607n) - (j - this.f18608o)) > f18595b;
    }

    /* renamed from: a */
    private static long m20042a(long j, long j2, long j3) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoFrameReleaseTimeHelper.java */
    @TargetApi(17)
    /* renamed from: com.google.android.exoplayer2.video.d$a */
    /* loaded from: classes.dex */
    public final class C2509a implements DisplayManager.DisplayListener {

        /* renamed from: b */
        private final DisplayManager f18611b;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public C2509a(DisplayManager displayManager) {
            this.f18611b = displayManager;
        }

        /* renamed from: a */
        public void m20036a() {
            this.f18611b.registerDisplayListener(this, null);
        }

        /* renamed from: b */
        public void m20035b() {
            this.f18611b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseTimeHelper.this.m20037c();
            }
        }
    }

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    /* renamed from: com.google.android.exoplayer2.video.d$b */
    /* loaded from: classes.dex */
    private static final class Choreographer$FrameCallbackC2510b implements Handler.Callback, Choreographer.FrameCallback {

        /* renamed from: b */
        private static final int f18612b = 0;

        /* renamed from: c */
        private static final int f18613c = 1;

        /* renamed from: d */
        private static final int f18614d = 2;

        /* renamed from: e */
        private static final Choreographer$FrameCallbackC2510b f18615e = new Choreographer$FrameCallbackC2510b();

        /* renamed from: h */
        private Choreographer f18619h;

        /* renamed from: i */
        private int f18620i;

        /* renamed from: a */
        public volatile long f18616a = C2061C.f13111b;

        /* renamed from: g */
        private final HandlerThread f18618g = new HandlerThread("ChoreographerOwner:Handler");

        /* renamed from: f */
        private final Handler f18617f = new Handler(this.f18618g.getLooper(), this);

        /* renamed from: a */
        public static Choreographer$FrameCallbackC2510b m20034a() {
            return f18615e;
        }

        private Choreographer$FrameCallbackC2510b() {
            this.f18618g.start();
            this.f18617f.sendEmptyMessage(0);
        }

        /* renamed from: b */
        public void m20033b() {
            this.f18617f.sendEmptyMessage(1);
        }

        /* renamed from: c */
        public void m20032c() {
            this.f18617f.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f18616a = j;
            this.f18619h.postFrameCallbackDelayed(this, VideoFrameReleaseTimeHelper.f18594a);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    m20031d();
                    return true;
                case 1:
                    m20030e();
                    return true;
                case 2:
                    m20029f();
                    return true;
                default:
                    return false;
            }
        }

        /* renamed from: d */
        private void m20031d() {
            this.f18619h = Choreographer.getInstance();
        }

        /* renamed from: e */
        private void m20030e() {
            this.f18620i++;
            if (this.f18620i == 1) {
                this.f18619h.postFrameCallback(this);
            }
        }

        /* renamed from: f */
        private void m20029f() {
            this.f18620i--;
            if (this.f18620i == 0) {
                this.f18619h.removeFrameCallback(this);
                this.f18616a = C2061C.f13111b;
            }
        }
    }
}
