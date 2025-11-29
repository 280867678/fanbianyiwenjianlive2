package p067e.p170j.p171a.p172a.p220x0;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.annotation.Nullable;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

@TargetApi(16)
/* renamed from: e.j.a.a.x0.l */
/* loaded from: classes.dex */
public final class VideoFrameReleaseTimeHelper {

    /* renamed from: a */
    public final WindowManager f16554a;

    /* renamed from: b */
    public final Choreographer$FrameCallbackC4662b f16555b;

    /* renamed from: c */
    public final C4661a f16556c;

    /* renamed from: d */
    public long f16557d;

    /* renamed from: e */
    public long f16558e;

    /* renamed from: f */
    public long f16559f;

    /* renamed from: g */
    public long f16560g;

    /* renamed from: h */
    public long f16561h;

    /* renamed from: i */
    public boolean f16562i;

    /* renamed from: j */
    public long f16563j;

    /* renamed from: k */
    public long f16564k;

    /* renamed from: l */
    public long f16565l;

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    @TargetApi(17)
    /* renamed from: e.j.a.a.x0.l$a */
    /* loaded from: classes.dex */
    public final class C4661a implements DisplayManager.DisplayListener {

        /* renamed from: a */
        public final DisplayManager f16566a;

        public C4661a(DisplayManager displayManager) {
            this.f16566a = displayManager;
        }

        /* renamed from: a */
        public void m6006a() {
            this.f16566a.registerDisplayListener(this, null);
        }

        /* renamed from: b */
        public void m6005b() {
            this.f16566a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseTimeHelper.this.m6007c();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    /* renamed from: e.j.a.a.x0.l$b */
    /* loaded from: classes.dex */
    public static final class Choreographer$FrameCallbackC4662b implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: g */
        public static final Choreographer$FrameCallbackC4662b f16568g = new Choreographer$FrameCallbackC4662b();

        /* renamed from: e */
        public Choreographer f16572e;

        /* renamed from: f */
        public int f16573f;

        /* renamed from: b */
        public volatile long f16569b = -9223372036854775807L;

        /* renamed from: d */
        public final HandlerThread f16571d = new HandlerThread("ChoreographerOwner:Handler");

        /* renamed from: c */
        public final Handler f16570c = C4643i0.m6271a(this.f16571d.getLooper(), (Handler.Callback) this);

        public Choreographer$FrameCallbackC4662b() {
            this.f16571d.start();
            this.f16570c.sendEmptyMessage(0);
        }

        /* renamed from: f */
        public static Choreographer$FrameCallbackC4662b m5999f() {
            return f16568g;
        }

        /* renamed from: a */
        public void m6004a() {
            this.f16570c.sendEmptyMessage(1);
        }

        /* renamed from: b */
        public final void m6003b() {
            this.f16573f++;
            if (this.f16573f == 1) {
                this.f16572e.postFrameCallback(this);
            }
        }

        /* renamed from: c */
        public final void m6002c() {
            this.f16572e = Choreographer.getInstance();
        }

        /* renamed from: d */
        public void m6001d() {
            this.f16570c.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f16569b = j;
            this.f16572e.postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public final void m6000e() {
            this.f16573f--;
            if (this.f16573f == 0) {
                this.f16572e.removeFrameCallback(this);
                this.f16569b = -9223372036854775807L;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m6002c();
                return true;
            } else if (i == 1) {
                m6003b();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m6000e();
                return true;
            }
        }
    }

    public VideoFrameReleaseTimeHelper(@Nullable Context context) {
        C4661a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f16554a = (WindowManager) context.getSystemService("window");
        } else {
            this.f16554a = null;
        }
        if (this.f16554a != null) {
            this.f16556c = C4643i0.f16423a >= 17 ? m6011a(context) : aVar;
            this.f16555b = Choreographer$FrameCallbackC4662b.m5999f();
        } else {
            this.f16556c = null;
            this.f16555b = null;
        }
        this.f16557d = -9223372036854775807L;
        this.f16558e = -9223372036854775807L;
    }

    /* renamed from: b */
    public void m6009b() {
        this.f16562i = false;
        if (this.f16554a != null) {
            this.f16555b.m6004a();
            C4661a aVar = this.f16556c;
            if (aVar != null) {
                aVar.m6006a();
            }
            m6007c();
        }
    }

    /* renamed from: c */
    public final void m6007c() {
        Display defaultDisplay = this.f16554a.getDefaultDisplay();
        if (defaultDisplay != null) {
            double refreshRate = defaultDisplay.getRefreshRate();
            Double.isNaN(refreshRate);
            this.f16557d = (long) (1.0E9d / refreshRate);
            this.f16558e = (this.f16557d * 80) / 100;
        }
    }

    /* renamed from: a */
    public void m6014a() {
        if (this.f16554a != null) {
            C4661a aVar = this.f16556c;
            if (aVar != null) {
                aVar.m6005b();
            }
            this.f16555b.m6001d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m6013a(long r11, long r13) {
        /*
            r10 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r11
            boolean r2 = r10.f16562i
            if (r2 == 0) goto L_0x0042
            long r2 = r10.f16559f
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0019
            long r2 = r10.f16565l
            r4 = 1
            long r2 = r2 + r4
            r10.f16565l = r2
            long r2 = r10.f16561h
            r10.f16560g = r2
        L_0x0019:
            long r2 = r10.f16565l
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x003a
            long r4 = r10.f16564k
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.f16560g
            long r2 = r2 + r4
            boolean r4 = r10.m6008b(r2, r13)
            if (r4 == 0) goto L_0x0033
            r10.f16562i = r6
            goto L_0x0042
        L_0x0033:
            long r4 = r10.f16563j
            long r4 = r4 + r2
            long r6 = r10.f16564k
            long r4 = r4 - r6
            goto L_0x0044
        L_0x003a:
            boolean r2 = r10.m6008b(r0, r13)
            if (r2 == 0) goto L_0x0042
            r10.f16562i = r6
        L_0x0042:
            r4 = r13
            r2 = r0
        L_0x0044:
            boolean r6 = r10.f16562i
            if (r6 != 0) goto L_0x0053
            r10.f16564k = r0
            r10.f16563j = r13
            r13 = 0
            r10.f16565l = r13
            r13 = 1
            r10.f16562i = r13
        L_0x0053:
            r10.f16559f = r11
            r10.f16561h = r2
            e.j.a.a.x0.l$b r11 = r10.f16555b
            if (r11 == 0) goto L_0x0078
            long r12 = r10.f16557d
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L_0x0067
            goto L_0x0078
        L_0x0067:
            long r6 = r11.f16569b
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x006e
            return r4
        L_0x006e:
            long r8 = r10.f16557d
            long r11 = m6012a(r4, r6, r8)
            long r13 = r10.f16558e
            long r11 = r11 - r13
            return r11
        L_0x0078:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p220x0.VideoFrameReleaseTimeHelper.m6013a(long, long):long");
    }

    /* renamed from: b */
    public final boolean m6008b(long j, long j2) {
        return Math.abs((j2 - this.f16563j) - (j - this.f16564k)) > 20000000;
    }

    @TargetApi(17)
    /* renamed from: a */
    public final C4661a m6011a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C4661a(displayManager);
    }

    /* renamed from: a */
    public static long m6012a(long j, long j2, long j3) {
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
}
