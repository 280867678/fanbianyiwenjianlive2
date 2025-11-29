package e.j.a.a.x0;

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
import e.j.a.a.w0.i0;

/* compiled from: VideoFrameReleaseTimeHelper.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final WindowManager f10945a;

    /* renamed from: b  reason: collision with root package name */
    public final b f10946b;

    /* renamed from: c  reason: collision with root package name */
    public final a f10947c;

    /* renamed from: d  reason: collision with root package name */
    public long f10948d;

    /* renamed from: e  reason: collision with root package name */
    public long f10949e;

    /* renamed from: f  reason: collision with root package name */
    public long f10950f;

    /* renamed from: g  reason: collision with root package name */
    public long f10951g;

    /* renamed from: h  reason: collision with root package name */
    public long f10952h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10953i;
    public long j;
    public long k;
    public long l;

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    @TargetApi(17)
    /* loaded from: classes.dex */
    public final class a implements DisplayManager.DisplayListener {

        /* renamed from: a  reason: collision with root package name */
        public final DisplayManager f10954a;

        public a(DisplayManager displayManager) {
            this.f10954a = displayManager;
        }

        public void a() {
            this.f10954a.registerDisplayListener(this, null);
        }

        public void b() {
            this.f10954a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i2) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i2) {
            if (i2 == 0) {
                l.this.c();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i2) {
        }
    }

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    /* loaded from: classes.dex */
    public static final class b implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: g  reason: collision with root package name */
        public static final b f10956g = new b();

        /* renamed from: e  reason: collision with root package name */
        public Choreographer f10960e;

        /* renamed from: f  reason: collision with root package name */
        public int f10961f;

        /* renamed from: b  reason: collision with root package name */
        public volatile long f10957b = -9223372036854775807L;

        /* renamed from: d  reason: collision with root package name */
        public final HandlerThread f10959d = new HandlerThread("ChoreographerOwner:Handler");

        /* renamed from: c  reason: collision with root package name */
        public final Handler f10958c = i0.a(this.f10959d.getLooper(), (Handler.Callback) this);

        public b() {
            this.f10959d.start();
            this.f10958c.sendEmptyMessage(0);
        }

        public static b f() {
            return f10956g;
        }

        public void a() {
            this.f10958c.sendEmptyMessage(1);
        }

        public final void b() {
            this.f10961f++;
            if (this.f10961f == 1) {
                this.f10960e.postFrameCallback(this);
            }
        }

        public final void c() {
            this.f10960e = Choreographer.getInstance();
        }

        public void d() {
            this.f10958c.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f10957b = j;
            this.f10960e.postFrameCallbackDelayed(this, 500L);
        }

        public final void e() {
            this.f10961f--;
            if (this.f10961f == 0) {
                this.f10960e.removeFrameCallback(this);
                this.f10957b = -9223372036854775807L;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 0) {
                c();
                return true;
            } else if (i2 == 1) {
                b();
                return true;
            } else if (i2 != 2) {
                return false;
            } else {
                e();
                return true;
            }
        }
    }

    public l(@Nullable Context context) {
        a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f10945a = (WindowManager) context.getSystemService("window");
        } else {
            this.f10945a = null;
        }
        if (this.f10945a != null) {
            this.f10947c = i0.f10860a >= 17 ? a(context) : aVar;
            this.f10946b = b.f();
        } else {
            this.f10947c = null;
            this.f10946b = null;
        }
        this.f10948d = -9223372036854775807L;
        this.f10949e = -9223372036854775807L;
    }

    public void b() {
        this.f10953i = false;
        if (this.f10945a != null) {
            this.f10946b.a();
            a aVar = this.f10947c;
            if (aVar != null) {
                aVar.a();
            }
            c();
        }
    }

    public final void c() {
        Display defaultDisplay = this.f10945a.getDefaultDisplay();
        if (defaultDisplay != null) {
            double refreshRate = defaultDisplay.getRefreshRate();
            Double.isNaN(refreshRate);
            this.f10948d = (long) (1.0E9d / refreshRate);
            this.f10949e = (this.f10948d * 80) / 100;
        }
    }

    public void a() {
        if (this.f10945a != null) {
            a aVar = this.f10947c;
            if (aVar != null) {
                aVar.b();
            }
            this.f10946b.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(long r11, long r13) {
        /*
            r10 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r11
            boolean r2 = r10.f10953i
            if (r2 == 0) goto L_0x0042
            long r2 = r10.f10950f
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0019
            long r2 = r10.l
            r4 = 1
            long r2 = r2 + r4
            r10.l = r2
            long r2 = r10.f10952h
            r10.f10951g = r2
        L_0x0019:
            long r2 = r10.l
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x003a
            long r4 = r10.k
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.f10951g
            long r2 = r2 + r4
            boolean r4 = r10.b(r2, r13)
            if (r4 == 0) goto L_0x0033
            r10.f10953i = r6
            goto L_0x0042
        L_0x0033:
            long r4 = r10.j
            long r4 = r4 + r2
            long r6 = r10.k
            long r4 = r4 - r6
            goto L_0x0044
        L_0x003a:
            boolean r2 = r10.b(r0, r13)
            if (r2 == 0) goto L_0x0042
            r10.f10953i = r6
        L_0x0042:
            r4 = r13
            r2 = r0
        L_0x0044:
            boolean r6 = r10.f10953i
            if (r6 != 0) goto L_0x0053
            r10.k = r0
            r10.j = r13
            r13 = 0
            r10.l = r13
            r13 = 1
            r10.f10953i = r13
        L_0x0053:
            r10.f10950f = r11
            r10.f10952h = r2
            e.j.a.a.x0.l$b r11 = r10.f10946b
            if (r11 == 0) goto L_0x0078
            long r12 = r10.f10948d
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L_0x0067
            goto L_0x0078
        L_0x0067:
            long r6 = r11.f10957b
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x006e
            return r4
        L_0x006e:
            long r8 = r10.f10948d
            long r11 = a(r4, r6, r8)
            long r13 = r10.f10949e
            long r11 = r11 - r13
            return r11
        L_0x0078:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.x0.l.a(long, long):long");
    }

    public final boolean b(long j, long j2) {
        return Math.abs((j2 - this.j) - (j - this.k)) > 20000000;
    }

    @TargetApi(17)
    public final a a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new a(displayManager);
    }

    public static long a(long j, long j2, long j3) {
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
