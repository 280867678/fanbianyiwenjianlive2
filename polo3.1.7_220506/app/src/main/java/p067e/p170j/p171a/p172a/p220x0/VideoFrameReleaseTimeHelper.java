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
    */
    public long m6013a(long j, long j2) {
        long j3;
        long j4;
        Choreographer$FrameCallbackC4662b bVar;
        long j5 = 1000 * j;
        if (this.f16562i) {
            if (j != this.f16559f) {
                this.f16565l++;
                this.f16560g = this.f16561h;
            }
            long j6 = this.f16565l;
            if (j6 >= 6) {
                j4 = this.f16560g + ((j5 - this.f16564k) / j6);
                if (m6008b(j4, j2)) {
                    this.f16562i = false;
                } else {
                    j3 = (this.f16563j + j4) - this.f16564k;
                    if (!this.f16562i) {
                        this.f16564k = j5;
                        this.f16563j = j2;
                        this.f16565l = 0L;
                        this.f16562i = true;
                    }
                    this.f16559f = j;
                    this.f16561h = j4;
                    bVar = this.f16555b;
                    if (bVar != null || this.f16557d == -9223372036854775807L) {
                        return j3;
                    }
                    long j7 = bVar.f16569b;
                    return j7 == -9223372036854775807L ? j3 : m6012a(j3, j7, this.f16557d) - this.f16558e;
                }
            } else if (m6008b(j5, j2)) {
                this.f16562i = false;
            }
        }
        j3 = j2;
        j4 = j5;
        if (!this.f16562i) {
        }
        this.f16559f = j;
        this.f16561h = j4;
        bVar = this.f16555b;
        if (bVar != null) {
        }
        return j3;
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
