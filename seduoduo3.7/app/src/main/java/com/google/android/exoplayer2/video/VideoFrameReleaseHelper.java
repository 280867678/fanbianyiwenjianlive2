package com.google.android.exoplayer2.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameReleaseHelper;

/* loaded from: classes.dex */
public final class VideoFrameReleaseHelper {

    /* renamed from: a */
    public final FixedFrameRateEstimator f19736a = new FixedFrameRateEstimator();
    @Nullable

    /* renamed from: b */
    public final DisplayHelper f19737b;
    @Nullable

    /* renamed from: c */
    public final VSyncSampler f19738c;

    /* renamed from: d */
    public boolean f19739d;
    @Nullable

    /* renamed from: e */
    public Surface f19740e;

    /* renamed from: f */
    public float f19741f;

    /* renamed from: g */
    public float f19742g;

    /* renamed from: h */
    public float f19743h;

    /* renamed from: i */
    public float f19744i;

    /* renamed from: j */
    public long f19745j;

    /* renamed from: k */
    public long f19746k;

    /* renamed from: l */
    public long f19747l;

    /* renamed from: m */
    public long f19748m;

    /* renamed from: n */
    public long f19749n;

    /* renamed from: o */
    public long f19750o;

    /* renamed from: p */
    public long f19751p;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface DisplayHelper {

        /* loaded from: classes.dex */
        public interface Listener {
            /* renamed from: a */
            void mo25102a(@Nullable Display display);
        }

        /* renamed from: a */
        void mo25100a();

        /* renamed from: a */
        void mo25098a(Listener listener);
    }

    /* loaded from: classes.dex */
    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: a */
        public static final VSyncSampler f19755a = new VSyncSampler();

        /* renamed from: e */
        public Choreographer f19759e;

        /* renamed from: f */
        public int f19760f;

        /* renamed from: b */
        public volatile long f19756b = -9223372036854775807L;

        /* renamed from: d */
        public final HandlerThread f19758d = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");

        /* renamed from: c */
        public final Handler f19757c = Util.m25346a(this.f19758d.getLooper(), (Handler.Callback) this);

        public VSyncSampler() {
            this.f19758d.start();
            this.f19757c.sendEmptyMessage(0);
        }

        /* renamed from: d */
        public static VSyncSampler m25093d() {
            return f19755a;
        }

        /* renamed from: a */
        public void m25096a() {
            this.f19757c.sendEmptyMessage(1);
        }

        /* renamed from: b */
        public final void m25095b() {
            this.f19760f++;
            if (this.f19760f == 1) {
                Choreographer choreographer = this.f19759e;
                Assertions.m25717a(choreographer);
                choreographer.postFrameCallback(this);
            }
        }

        /* renamed from: c */
        public final void m25094c() {
            this.f19759e = Choreographer.getInstance();
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f19756b = j;
            Choreographer choreographer = this.f19759e;
            Assertions.m25717a(choreographer);
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public void m25092e() {
            this.f19757c.sendEmptyMessage(2);
        }

        /* renamed from: f */
        public final void m25091f() {
            this.f19760f--;
            if (this.f19760f == 0) {
                Choreographer choreographer = this.f19759e;
                Assertions.m25717a(choreographer);
                choreographer.removeFrameCallback(this);
                this.f19756b = -9223372036854775807L;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m25094c();
                return true;
            } else if (i == 1) {
                m25095b();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m25091f();
                return true;
            }
        }
    }

    public VideoFrameReleaseHelper(@Nullable Context context) {
        this.f19737b = m25116a(context);
        this.f19738c = this.f19737b != null ? VSyncSampler.m25093d() : null;
        this.f19745j = -9223372036854775807L;
        this.f19746k = -9223372036854775807L;
        this.f19741f = -1.0f;
        this.f19744i = 1.0f;
    }

    /* renamed from: a */
    public void m25114a(@Nullable Surface surface) {
        if (surface instanceof DummySurface) {
            surface = null;
        }
        if (this.f19740e != surface) {
            m25121a();
            this.f19740e = surface;
            m25112a(true);
        }
    }

    /* renamed from: b */
    public void m25110b(float f) {
        this.f19744i = f;
        m25104g();
        m25112a(false);
    }

    /* renamed from: c */
    public void m25108c() {
        if (this.f19737b != null) {
            VSyncSampler vSyncSampler = this.f19738c;
            Assertions.m25717a(vSyncSampler);
            vSyncSampler.m25096a();
            this.f19737b.mo25098a(new DisplayHelper.Listener() { // from class: c.b.a.a.q.a
                @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
                /* renamed from: a */
                public final void mo25102a(Display display) {
                    VideoFrameReleaseHelper.this.m25115a(display);
                }
            });
        }
    }

    /* renamed from: d */
    public void m25107d() {
        m25104g();
    }

    /* renamed from: e */
    public void m25106e() {
        this.f19739d = true;
        m25104g();
        m25112a(false);
    }

    /* renamed from: f */
    public void m25105f() {
        this.f19739d = false;
        m25121a();
    }

    /* renamed from: g */
    public final void m25104g() {
        this.f19747l = 0L;
        this.f19750o = -1L;
        this.f19748m = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
        if (java.lang.Math.abs(r0 - r8.f19742g) >= (r8.f19736a.m25200e() && (r8.f19736a.m25201d() > 5000000000L ? 1 : (r8.f19736a.m25201d() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
        if (r8.f19736a.m25202c() >= 30) goto L32;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25103h() {
        /*
            r8 = this;
            int r0 = com.google.android.exoplayer2.util.Util.f19577a
            r1 = 30
            if (r0 < r1) goto L73
            android.view.Surface r0 = r8.f19740e
            if (r0 != 0) goto Lc
            goto L73
        Lc:
            com.google.android.exoplayer2.video.FixedFrameRateEstimator r0 = r8.f19736a
            boolean r0 = r0.m25200e()
            if (r0 == 0) goto L1b
            com.google.android.exoplayer2.video.FixedFrameRateEstimator r0 = r8.f19736a
            float r0 = r0.m25203b()
            goto L1d
        L1b:
            float r0 = r8.f19741f
        L1d:
            float r2 = r8.f19742g
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            return
        L24:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 0
            r5 = 1
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L61
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L61
            com.google.android.exoplayer2.video.FixedFrameRateEstimator r1 = r8.f19736a
            boolean r1 = r1.m25200e()
            if (r1 == 0) goto L49
            com.google.android.exoplayer2.video.FixedFrameRateEstimator r1 = r8.f19736a
            long r1 = r1.m25201d()
            r6 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 < 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L50
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L52
        L50:
            r1 = 1065353216(0x3f800000, float:1.0)
        L52:
            float r2 = r8.f19742g
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L5f
            goto L6c
        L5f:
            r5 = 0
            goto L6c
        L61:
            if (r6 == 0) goto L64
            goto L6c
        L64:
            com.google.android.exoplayer2.video.FixedFrameRateEstimator r2 = r8.f19736a
            int r2 = r2.m25202c()
            if (r2 < r1) goto L5f
        L6c:
            if (r5 == 0) goto L73
            r8.f19742g = r0
            r8.m25112a(r4)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.VideoFrameReleaseHelper.m25103h():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DisplayHelperV16 implements DisplayHelper {

        /* renamed from: a */
        public final WindowManager f19752a;

        public DisplayHelperV16(WindowManager windowManager) {
            this.f19752a = windowManager;
        }

        @Nullable
        /* renamed from: a */
        public static DisplayHelper m25101a(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new DisplayHelperV16(windowManager);
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* renamed from: a */
        public void mo25100a() {
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* renamed from: a */
        public void mo25098a(DisplayHelper.Listener listener) {
            listener.mo25102a(this.f19752a.getDefaultDisplay());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DisplayHelperV17 implements DisplayHelper, DisplayManager.DisplayListener {

        /* renamed from: a */
        public final DisplayManager f19753a;
        @Nullable

        /* renamed from: b */
        public DisplayHelper.Listener f19754b;

        public DisplayHelperV17(DisplayManager displayManager) {
            this.f19753a = displayManager;
        }

        @Nullable
        /* renamed from: a */
        public static DisplayHelper m25099a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new DisplayHelperV17(displayManager);
            }
            return null;
        }

        /* renamed from: b */
        public final Display m25097b() {
            return this.f19753a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            DisplayHelper.Listener listener = this.f19754b;
            if (listener != null && i == 0) {
                listener.mo25102a(m25097b());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* renamed from: a */
        public void mo25098a(DisplayHelper.Listener listener) {
            this.f19754b = listener;
            this.f19753a.registerDisplayListener(this, Util.m25365a());
            listener.mo25102a(m25097b());
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* renamed from: a */
        public void mo25100a() {
            this.f19753a.unregisterDisplayListener(this);
            this.f19754b = null;
        }
    }

    /* renamed from: b */
    public void m25109b(long j) {
        long j2 = this.f19748m;
        if (j2 != -1) {
            this.f19750o = j2;
            this.f19751p = this.f19749n;
        }
        this.f19747l++;
        this.f19736a.m25204a(j * 1000);
        m25103h();
    }

    /* renamed from: a */
    public void m25120a(float f) {
        this.f19741f = f;
        this.f19736a.m25199f();
        m25103h();
    }

    /* renamed from: a */
    public long m25119a(long j) {
        long j2;
        VSyncSampler vSyncSampler;
        if (this.f19750o != -1 && this.f19736a.m25200e()) {
            long a = (((float) (this.f19736a.m25205a() * (this.f19747l - this.f19750o))) / this.f19744i) + this.f19751p;
            if (m25118a(j, a)) {
                j2 = a;
                this.f19748m = this.f19747l;
                this.f19749n = j2;
                vSyncSampler = this.f19738c;
                if (vSyncSampler != null || this.f19745j == -9223372036854775807L) {
                    return j2;
                }
                long j3 = vSyncSampler.f19756b;
                return j3 == -9223372036854775807L ? j2 : m25117a(j2, j3, this.f19745j) - this.f19746k;
            }
            m25104g();
        }
        j2 = j;
        this.f19748m = this.f19747l;
        this.f19749n = j2;
        vSyncSampler = this.f19738c;
        if (vSyncSampler != null) {
        }
        return j2;
    }

    /* renamed from: b */
    public void m25111b() {
        DisplayHelper displayHelper = this.f19737b;
        if (displayHelper != null) {
            displayHelper.mo25100a();
            VSyncSampler vSyncSampler = this.f19738c;
            Assertions.m25717a(vSyncSampler);
            vSyncSampler.m25092e();
        }
    }

    /* renamed from: a */
    public static boolean m25118a(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* renamed from: a */
    public final void m25112a(boolean z) {
        if (Util.f19577a >= 30 && this.f19740e != null) {
            float f = 0.0f;
            if (this.f19739d) {
                float f2 = this.f19742g;
                if (f2 != -1.0f) {
                    f = this.f19744i * f2;
                }
            }
            if (z || this.f19743h != f) {
                this.f19743h = f;
                m25113a(this.f19740e, f);
            }
        }
    }

    /* renamed from: a */
    public final void m25121a() {
        Surface surface;
        if (Util.f19577a >= 30 && (surface = this.f19740e) != null && this.f19743h != 0.0f) {
            this.f19743h = 0.0f;
            m25113a(surface, 0.0f);
        }
    }

    /* renamed from: a */
    public static void m25113a(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            Log.m25599a("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* renamed from: a */
    public final void m25115a(@Nullable Display display) {
        if (display != null) {
            this.f19745j = (long) (1.0E9d / display.getRefreshRate());
            this.f19746k = (this.f19745j * 80) / 100;
            return;
        }
        Log.m25592d("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        this.f19745j = -9223372036854775807L;
        this.f19746k = -9223372036854775807L;
    }

    /* renamed from: a */
    public static long m25117a(long j, long j2, long j3) {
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

    @Nullable
    /* renamed from: a */
    public static DisplayHelper m25116a(@Nullable Context context) {
        DisplayHelper displayHelper = null;
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (Util.f19577a >= 17) {
            displayHelper = DisplayHelperV17.m25099a(applicationContext);
        }
        return displayHelper == null ? DisplayHelperV16.m25101a(applicationContext) : displayHelper;
    }
}
