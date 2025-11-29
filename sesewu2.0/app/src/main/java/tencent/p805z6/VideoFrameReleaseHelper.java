package tencent.p805z6;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Objects;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;

/* renamed from: tencent.z6.w */
/* loaded from: classes.dex */
public final class VideoFrameReleaseHelper {

    /* renamed from: a */
    public final FixedFrameRateEstimator f27351a = new FixedFrameRateEstimator();

    /* renamed from: b */
    public final AbstractC7187a f27352b;

    /* renamed from: c */
    public final Choreographer$FrameCallbackC7191d f27353c;

    /* renamed from: d */
    public boolean f27354d;

    /* renamed from: e */
    public Surface f27355e;

    /* renamed from: f */
    public float f27356f;

    /* renamed from: g */
    public float f27357g;

    /* renamed from: h */
    public float f27358h;

    /* renamed from: i */
    public float f27359i;

    /* renamed from: j */
    public long f27360j;

    /* renamed from: k */
    public long f27361k;

    /* renamed from: l */
    public long f27362l;

    /* renamed from: m */
    public long f27363m;

    /* renamed from: n */
    public long f27364n;

    /* renamed from: o */
    public long f27365o;

    /* renamed from: p */
    public long f27366p;

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: tencent.z6.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC7187a {

        /* compiled from: VideoFrameReleaseHelper.java */
        /* renamed from: tencent.z6.w$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC7188a {
        }

        /* renamed from: a */
        void mo120a(AbstractC7188a aVar);

        /* renamed from: b */
        void mo119b();
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: tencent.z6.w$b */
    /* loaded from: classes.dex */
    public static final class C7189b implements AbstractC7187a {

        /* renamed from: a */
        public final WindowManager f27367a;

        public C7189b(WindowManager windowManager) {
            this.f27367a = windowManager;
        }

        @Override // tencent.p805z6.VideoFrameReleaseHelper.AbstractC7187a
        /* renamed from: a */
        public void mo120a(AbstractC7187a.AbstractC7188a aVar) {
            ((C7170a) aVar).m190a(this.f27367a.getDefaultDisplay());
        }

        @Override // tencent.p805z6.VideoFrameReleaseHelper.AbstractC7187a
        /* renamed from: b */
        public void mo119b() {
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: tencent.z6.w$c */
    /* loaded from: classes.dex */
    public static final class C7190c implements AbstractC7187a, DisplayManager.DisplayListener {

        /* renamed from: a */
        public final DisplayManager f27368a;

        /* renamed from: b */
        public AbstractC7187a.AbstractC7188a f27369b;

        public C7190c(DisplayManager displayManager) {
            this.f27368a = displayManager;
        }

        @Override // tencent.p805z6.VideoFrameReleaseHelper.AbstractC7187a
        /* renamed from: a */
        public void mo120a(AbstractC7187a.AbstractC7188a aVar) {
            this.f27369b = aVar;
            this.f27368a.registerDisplayListener(this, C6958m0.m617l());
            ((C7170a) aVar).m190a(this.f27368a.getDisplay(0));
        }

        @Override // tencent.p805z6.VideoFrameReleaseHelper.AbstractC7187a
        /* renamed from: b */
        public void mo119b() {
            this.f27368a.unregisterDisplayListener(this);
            this.f27369b = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            AbstractC7187a.AbstractC7188a aVar = this.f27369b;
            if (aVar != null && i == 0) {
                ((C7170a) aVar).m190a(this.f27368a.getDisplay(0));
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: tencent.z6.w$d */
    /* loaded from: classes.dex */
    public static final class Choreographer$FrameCallbackC7191d implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: f */
        public static final Choreographer$FrameCallbackC7191d f27370f = new Choreographer$FrameCallbackC7191d();

        /* renamed from: a */
        public volatile long f27371a = -9223372036854775807L;

        /* renamed from: b */
        public final Handler f27372b;

        /* renamed from: c */
        public final HandlerThread f27373c;

        /* renamed from: d */
        public Choreographer f27374d;

        /* renamed from: e */
        public int f27375e;

        public Choreographer$FrameCallbackC7191d() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f27373c = handlerThread;
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            int i = C6958m0.f26345a;
            Handler handler = new Handler(looper, this);
            this.f27372b = handler;
            handler.sendEmptyMessage(0);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f27371a = j;
            Choreographer choreographer = this.f27374d;
            Objects.requireNonNull(choreographer);
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.f27374d = Choreographer.getInstance();
                return true;
            } else if (i == 1) {
                int i2 = this.f27375e + 1;
                this.f27375e = i2;
                if (i2 == 1) {
                    Choreographer choreographer = this.f27374d;
                    Objects.requireNonNull(choreographer);
                    choreographer.postFrameCallback(this);
                }
                return true;
            } else if (i != 2) {
                return false;
            } else {
                int i3 = this.f27375e - 1;
                this.f27375e = i3;
                if (i3 == 0) {
                    Choreographer choreographer2 = this.f27374d;
                    Objects.requireNonNull(choreographer2);
                    choreographer2.removeFrameCallback(this);
                    this.f27371a = -9223372036854775807L;
                }
                return true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public VideoFrameReleaseHelper(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            tencent.z6.p r0 = new tencent.z6.p
            r0.<init>()
            r3.f27351a = r0
            r0 = 0
            if (r4 == 0) goto L3a
            android.content.Context r4 = r4.getApplicationContext()
            int r1 = tencent.p774y6.C6958m0.f26345a
            r2 = 17
            if (r1 < r2) goto L27
            java.lang.String r1 = "display"
            java.lang.Object r1 = r4.getSystemService(r1)
            android.hardware.display.DisplayManager r1 = (android.hardware.display.DisplayManager) r1
            if (r1 == 0) goto L27
            tencent.z6.w$c r2 = new tencent.z6.w$c
            r2.<init>(r1)
            goto L28
        L27:
            r2 = r0
        L28:
            if (r2 != 0) goto L3b
            java.lang.String r1 = "window"
            java.lang.Object r4 = r4.getSystemService(r1)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            if (r4 == 0) goto L3a
            tencent.z6.w$b r2 = new tencent.z6.w$b
            r2.<init>(r4)
            goto L3b
        L3a:
            r2 = r0
        L3b:
            r3.f27352b = r2
            if (r2 == 0) goto L41
            tencent.z6.w$d r0 = tencent.p805z6.VideoFrameReleaseHelper.Choreographer$FrameCallbackC7191d.f27370f
        L41:
            r3.f27353c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f27360j = r0
            r3.f27361k = r0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.f27356f = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f27359i = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p805z6.VideoFrameReleaseHelper.<init>(android.content.Context):void");
    }

    /* renamed from: c */
    public static void m123c(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            Log.m585b("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* renamed from: a */
    public final void m125a() {
        Surface surface;
        if (C6958m0.f26345a >= 30 && (surface = this.f27355e) != null && this.f27358h != 0.0f) {
            this.f27358h = 0.0f;
            m123c(surface, 0.0f);
        }
    }

    /* renamed from: b */
    public final void m124b() {
        this.f27362l = 0L;
        this.f27365o = -1L;
        this.f27363m = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
        if (java.lang.Math.abs(r0 - r10.f27357g) < (!r1 ? 0.02f : 1.0f)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
        if (r10.f27351a.f27297e >= 30) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m122d() {
        /*
            r10 = this;
            int r0 = tencent.p774y6.C6958m0.f26345a
            r1 = 30
            if (r0 < r1) goto L97
            android.view.Surface r0 = r10.f27355e
            if (r0 != 0) goto Lc
            goto L97
        Lc:
            tencent.z6.p r0 = r10.f27351a
            boolean r0 = r0.m181a()
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 == 0) goto L37
            tencent.z6.p r0 = r10.f27351a
            boolean r3 = r0.m181a()
            if (r3 == 0) goto L35
            r3 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            tencent.z6.p$a r0 = r0.f27293a
            long r5 = r0.f27302e
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L2e
            goto L31
        L2e:
            long r7 = r0.f27303f
            long r7 = r7 / r5
        L31:
            double r5 = (double) r7
            double r3 = r3 / r5
            float r0 = (float) r3
            goto L39
        L35:
            r0 = r2
            goto L39
        L37:
            float r0 = r10.f27356f
        L39:
            float r3 = r10.f27357g
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 != 0) goto L40
            return
        L40:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L87
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L87
            tencent.z6.p r1 = r10.f27351a
            boolean r1 = r1.m181a()
            if (r1 == 0) goto L6f
            tencent.z6.p r1 = r10.f27351a
            boolean r2 = r1.m181a()
            if (r2 == 0) goto L5f
            tencent.z6.p$a r1 = r1.f27293a
            long r1 = r1.f27303f
            goto L64
        L5f:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L64:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L6f
            r1 = r6
            goto L70
        L6f:
            r1 = r5
        L70:
            if (r1 == 0) goto L76
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L78
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
        L78:
            float r2 = r10.f27357g
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L85
            goto L90
        L85:
            r6 = r5
            goto L90
        L87:
            if (r4 == 0) goto L8a
            goto L90
        L8a:
            tencent.z6.p r2 = r10.f27351a
            int r2 = r2.f27297e
            if (r2 < r1) goto L85
        L90:
            if (r6 == 0) goto L97
            r10.f27357g = r0
            r10.m121e(r5)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p805z6.VideoFrameReleaseHelper.m122d():void");
    }

    /* renamed from: e */
    public final void m121e(boolean z) {
        Surface surface;
        if (C6958m0.f26345a >= 30 && (surface = this.f27355e) != null) {
            float f = 0.0f;
            if (this.f27354d) {
                float f2 = this.f27357g;
                if (f2 != -1.0f) {
                    f = this.f27359i * f2;
                }
            }
            if (z || this.f27358h != f) {
                this.f27358h = f;
                m123c(surface, f);
            }
        }
    }
}
