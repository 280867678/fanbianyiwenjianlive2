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
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.C2855ab;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.d */
/* loaded from: classes.dex */
public final class VideoFrameReleaseTimeHelper {

    /* renamed from: a */
    private static final long f20620a = 500;

    /* renamed from: b */
    private static final long f20621b = 20000000;

    /* renamed from: c */
    private static final long f20622c = 80;

    /* renamed from: d */
    private static final int f20623d = 6;

    /* renamed from: e */
    private final WindowManager f20624e;

    /* renamed from: f */
    private final Choreographer$FrameCallbackC2873b f20625f;

    /* renamed from: g */
    private final C2872a f20626g;

    /* renamed from: h */
    private long f20627h;

    /* renamed from: i */
    private long f20628i;

    /* renamed from: j */
    private long f20629j;

    /* renamed from: k */
    private long f20630k;

    /* renamed from: l */
    private long f20631l;

    /* renamed from: m */
    private boolean f20632m;

    /* renamed from: n */
    private long f20633n;

    /* renamed from: o */
    private long f20634o;

    /* renamed from: p */
    private long f20635p;

    public VideoFrameReleaseTimeHelper() {
        this(null);
    }

    public VideoFrameReleaseTimeHelper(@Nullable Context context) {
        C2872a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f20624e = (WindowManager) context.getSystemService("window");
        } else {
            this.f20624e = null;
        }
        if (this.f20624e != null) {
            this.f20626g = C2855ab.f20360a >= 17 ? m22626a(context) : aVar;
            this.f20625f = Choreographer$FrameCallbackC2873b.m22619a();
        } else {
            this.f20626g = null;
            this.f20625f = null;
        }
        this.f20627h = C2423C.f15137b;
        this.f20628i = C2423C.f15137b;
    }

    /* renamed from: a */
    public void m22629a() {
        this.f20632m = false;
        if (this.f20624e != null) {
            this.f20625f.m22618b();
            C2872a aVar = this.f20626g;
            if (aVar != null) {
                aVar.m22621a();
            }
            m22622c();
        }
    }

    /* renamed from: b */
    public void m22624b() {
        if (this.f20624e != null) {
            C2872a aVar = this.f20626g;
            if (aVar != null) {
                aVar.m22620b();
            }
            this.f20625f.m22617c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m22628a(long r11, long r13) {
        /*
            r10 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r11
            boolean r2 = r10.f20632m
            if (r2 == 0) goto L_0x0044
            long r2 = r10.f20629j
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0019
            long r2 = r10.f20635p
            r4 = 1
            long r2 = r2 + r4
            r10.f20635p = r2
            long r2 = r10.f20631l
            r10.f20630k = r2
        L_0x0019:
            long r2 = r10.f20635p
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x003c
            long r4 = r10.f20634o
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.f20630k
            long r2 = r2 + r4
            boolean r4 = r10.m22623b(r2, r13)
            if (r4 == 0) goto L_0x0035
            r10.f20632m = r6
            r4 = r13
            r2 = r0
            goto L_0x0046
        L_0x0035:
            long r4 = r10.f20633n
            long r4 = r4 + r2
            long r6 = r10.f20634o
            long r4 = r4 - r6
            goto L_0x0046
        L_0x003c:
            boolean r2 = r10.m22623b(r0, r13)
            if (r2 == 0) goto L_0x0044
            r10.f20632m = r6
        L_0x0044:
            r4 = r13
            r2 = r0
        L_0x0046:
            boolean r6 = r10.f20632m
            if (r6 != 0) goto L_0x0055
            r10.f20634o = r0
            r10.f20633n = r13
            r13 = 0
            r10.f20635p = r13
            r13 = 1
            r10.f20632m = r13
        L_0x0055:
            r10.f20629j = r11
            r10.f20631l = r2
            com.google.android.exoplayer2.video.d$b r11 = r10.f20625f
            if (r11 == 0) goto L_0x007a
            long r12 = r10.f20627h
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L_0x0069
            goto L_0x007a
        L_0x0069:
            long r6 = r11.f20642a
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x0070
            return r4
        L_0x0070:
            long r8 = r10.f20627h
            long r11 = m22627a(r4, r6, r8)
            long r13 = r10.f20628i
            long r11 = r11 - r13
            return r11
        L_0x007a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper.m22628a(long, long):long");
    }

    @TargetApi(17)
    /* renamed from: a */
    private C2872a m22626a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C2872a(displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m22622c() {
        Display defaultDisplay = this.f20624e.getDefaultDisplay();
        if (defaultDisplay != null) {
            this.f20627h = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.f20628i = (this.f20627h * f20622c) / 100;
        }
    }

    /* renamed from: b */
    private boolean m22623b(long j, long j2) {
        return Math.abs((j2 - this.f20633n) - (j - this.f20634o)) > f20621b;
    }

    /* renamed from: a */
    private static long m22627a(long j, long j2, long j3) {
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
    public final class C2872a implements DisplayManager.DisplayListener {

        /* renamed from: b */
        private final DisplayManager f20637b;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public C2872a(DisplayManager displayManager) {
            this.f20637b = displayManager;
        }

        /* renamed from: a */
        public void m22621a() {
            this.f20637b.registerDisplayListener(this, null);
        }

        /* renamed from: b */
        public void m22620b() {
            this.f20637b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseTimeHelper.this.m22622c();
            }
        }
    }

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    /* renamed from: com.google.android.exoplayer2.video.d$b */
    /* loaded from: classes.dex */
    private static final class Choreographer$FrameCallbackC2873b implements Handler.Callback, Choreographer.FrameCallback {

        /* renamed from: b */
        private static final int f20638b = 0;

        /* renamed from: c */
        private static final int f20639c = 1;

        /* renamed from: d */
        private static final int f20640d = 2;

        /* renamed from: e */
        private static final Choreographer$FrameCallbackC2873b f20641e = new Choreographer$FrameCallbackC2873b();

        /* renamed from: h */
        private Choreographer f20645h;

        /* renamed from: i */
        private int f20646i;

        /* renamed from: a */
        public volatile long f20642a = C2423C.f15137b;

        /* renamed from: g */
        private final HandlerThread f20644g = new HandlerThread("ChoreographerOwner:Handler");

        /* renamed from: f */
        private final Handler f20643f = new Handler(this.f20644g.getLooper(), this);

        /* renamed from: a */
        public static Choreographer$FrameCallbackC2873b m22619a() {
            return f20641e;
        }

        private Choreographer$FrameCallbackC2873b() {
            this.f20644g.start();
            this.f20643f.sendEmptyMessage(0);
        }

        /* renamed from: b */
        public void m22618b() {
            this.f20643f.sendEmptyMessage(1);
        }

        /* renamed from: c */
        public void m22617c() {
            this.f20643f.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f20642a = j;
            this.f20645h.postFrameCallbackDelayed(this, VideoFrameReleaseTimeHelper.f20620a);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    m22616d();
                    return true;
                case 1:
                    m22615e();
                    return true;
                case 2:
                    m22614f();
                    return true;
                default:
                    return false;
            }
        }

        /* renamed from: d */
        private void m22616d() {
            this.f20645h = Choreographer.getInstance();
        }

        /* renamed from: e */
        private void m22615e() {
            this.f20646i++;
            if (this.f20646i == 1) {
                this.f20645h.postFrameCallback(this);
            }
        }

        /* renamed from: f */
        private void m22614f() {
            this.f20646i--;
            if (this.f20646i == 0) {
                this.f20645h.removeFrameCallback(this);
                this.f20642a = C2423C.f15137b;
            }
        }
    }
}
