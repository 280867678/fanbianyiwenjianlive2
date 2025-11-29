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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.b0;

/* compiled from: VideoFrameReleaseTimeHelper.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class d {
    private static final long m = 500;
    private static final long n = 20000000;
    private static final long o = 80;
    private static final int p = 6;

    /* renamed from: a  reason: collision with root package name */
    private final WindowManager f5712a;

    /* renamed from: b  reason: collision with root package name */
    private final b f5713b;

    /* renamed from: c  reason: collision with root package name */
    private final a f5714c;

    /* renamed from: d  reason: collision with root package name */
    private long f5715d;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private long j;
    private long k;
    private long l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoFrameReleaseTimeHelper.java */
    @TargetApi(17)
    /* loaded from: classes.dex */
    public final class a implements DisplayManager.DisplayListener {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayManager f5716a;

        public a(DisplayManager displayManager) {
            this.f5716a = displayManager;
        }

        public void a() {
            this.f5716a.registerDisplayListener(this, null);
        }

        public void b() {
            this.f5716a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                d.this.c();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: VideoFrameReleaseTimeHelper.java */
    /* loaded from: classes.dex */
    private static final class b implements Choreographer.FrameCallback, Handler.Callback {
        private static final int t0 = 0;
        private static final int u0 = 1;
        private static final int v0 = 2;
        private static final b w0 = new b();
        private Choreographer r0;
        private int s0;
        public volatile long o0 = C.f4435b;
        private final HandlerThread q0 = new HandlerThread("ChoreographerOwner:Handler");
        private final Handler p0 = new Handler(this.q0.getLooper(), this);

        private b() {
            this.q0.start();
            this.p0.sendEmptyMessage(0);
        }

        private void c() {
            this.s0++;
            if (this.s0 == 1) {
                this.r0.postFrameCallback(this);
            }
        }

        private void d() {
            this.r0 = Choreographer.getInstance();
        }

        public static b e() {
            return w0;
        }

        private void f() {
            this.s0--;
            if (this.s0 == 0) {
                this.r0.removeFrameCallback(this);
                this.o0 = C.f4435b;
            }
        }

        public void a() {
            this.p0.sendEmptyMessage(1);
        }

        public void b() {
            this.p0.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.o0 = j;
            this.r0.postFrameCallbackDelayed(this, d.m);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                d();
                return true;
            } else if (i == 1) {
                c();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                f();
                return true;
            }
        }
    }

    public d() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Display defaultDisplay = this.f5712a.getDefaultDisplay();
        if (defaultDisplay != null) {
            this.f5715d = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            this.e = (this.f5715d * o) / 100;
        }
    }

    public void b() {
        this.i = false;
        if (this.f5712a != null) {
            this.f5713b.a();
            a aVar = this.f5714c;
            if (aVar != null) {
                aVar.a();
            }
            c();
        }
    }

    public d(@Nullable Context context) {
        a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f5712a = (WindowManager) context.getSystemService("window");
        } else {
            this.f5712a = null;
        }
        if (this.f5712a != null) {
            this.f5714c = b0.f5637a >= 17 ? a(context) : aVar;
            this.f5713b = b.e();
        } else {
            this.f5714c = null;
            this.f5713b = null;
        }
        this.f5715d = C.f4435b;
        this.e = C.f4435b;
    }

    public void a() {
        if (this.f5712a != null) {
            a aVar = this.f5714c;
            if (aVar != null) {
                aVar.b();
            }
            this.f5713b.b();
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
            boolean r2 = r10.i
            if (r2 == 0) goto L_0x0042
            long r2 = r10.f
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0019
            long r2 = r10.l
            r4 = 1
            long r2 = r2 + r4
            r10.l = r2
            long r2 = r10.h
            r10.g = r2
        L_0x0019:
            long r2 = r10.l
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x003a
            long r4 = r10.k
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.g
            long r2 = r2 + r4
            boolean r4 = r10.b(r2, r13)
            if (r4 == 0) goto L_0x0033
            r10.i = r6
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
            r10.i = r6
        L_0x0042:
            r4 = r13
            r2 = r0
        L_0x0044:
            boolean r6 = r10.i
            if (r6 != 0) goto L_0x0053
            r10.k = r0
            r10.j = r13
            r13 = 0
            r10.l = r13
            r13 = 1
            r10.i = r13
        L_0x0053:
            r10.f = r11
            r10.h = r2
            com.google.android.exoplayer2.video.d$b r11 = r10.f5713b
            if (r11 == 0) goto L_0x0078
            long r12 = r10.f5715d
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L_0x0067
            goto L_0x0078
        L_0x0067:
            long r6 = r11.o0
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x006e
            return r4
        L_0x006e:
            long r8 = r10.f5715d
            long r11 = a(r4, r6, r8)
            long r13 = r10.e
            long r11 = r11 - r13
            return r11
        L_0x0078:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.d.a(long, long):long");
    }

    private boolean b(long j, long j2) {
        return Math.abs((j2 - this.j) - (j - this.k)) > n;
    }

    @TargetApi(17)
    private a a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new a(displayManager);
    }

    private static long a(long j, long j2, long j3) {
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
