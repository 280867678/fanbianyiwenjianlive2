package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6812ad;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.d */
/* loaded from: classes4.dex */
public final class C6859d {

    /* renamed from: a */
    private static final long f22748a = 500;

    /* renamed from: b */
    private static final long f22749b = 20000000;

    /* renamed from: c */
    private static final long f22750c = 80;

    /* renamed from: d */
    private static final int f22751d = 6;

    /* renamed from: e */
    private final WindowManager f22752e;

    /* renamed from: f */
    private final Choreographer$FrameCallbackC6861b f22753f;

    /* renamed from: g */
    private final C6860a f22754g;

    /* renamed from: h */
    private long f22755h;

    /* renamed from: i */
    private long f22756i;

    /* renamed from: j */
    private long f22757j;

    /* renamed from: k */
    private long f22758k;

    /* renamed from: l */
    private long f22759l;

    /* renamed from: m */
    private boolean f22760m;

    /* renamed from: n */
    private long f22761n;

    /* renamed from: o */
    private long f22762o;

    /* renamed from: p */
    private long f22763p;

    public C6859d() {
        this(null);
    }

    public C6859d(@AbstractC0209ag Context context) {
        C6860a aVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f22752e = (WindowManager) context.getSystemService("window");
        } else {
            this.f22752e = null;
        }
        if (this.f22752e != null) {
            this.f22754g = C6812ad.f22479a >= 17 ? m47460a(context) : aVar;
            this.f22753f = Choreographer$FrameCallbackC6861b.m47453a();
        } else {
            this.f22754g = null;
            this.f22753f = null;
        }
        this.f22755h = C6011c.f17743b;
        this.f22756i = C6011c.f17743b;
    }

    /* renamed from: a */
    public void m47463a() {
        this.f22760m = false;
        if (this.f22752e != null) {
            this.f22753f.m47452b();
            C6860a aVar = this.f22754g;
            if (aVar != null) {
                aVar.m47455a();
            }
            m47456c();
        }
    }

    /* renamed from: b */
    public void m47458b() {
        if (this.f22752e != null) {
            C6860a aVar = this.f22754g;
            if (aVar != null) {
                aVar.m47454b();
            }
            this.f22753f.m47451c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m47462a(long r11, long r13) {
        /*
            r10 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r11
            boolean r2 = r10.f22760m
            if (r2 == 0) goto L42
            long r2 = r10.f22757j
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L19
            long r2 = r10.f22763p
            r4 = 1
            long r2 = r2 + r4
            r10.f22763p = r2
            long r2 = r10.f22759l
            r10.f22758k = r2
        L19:
            long r2 = r10.f22763p
            r4 = 6
            r6 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L3a
            long r4 = r10.f22762o
            long r4 = r0 - r4
            long r4 = r4 / r2
            long r2 = r10.f22758k
            long r2 = r2 + r4
            boolean r4 = r10.m47457b(r2, r13)
            if (r4 == 0) goto L33
            r10.f22760m = r6
            goto L42
        L33:
            long r4 = r10.f22761n
            long r4 = r4 + r2
            long r6 = r10.f22762o
            long r4 = r4 - r6
            goto L44
        L3a:
            boolean r2 = r10.m47457b(r0, r13)
            if (r2 == 0) goto L42
            r10.f22760m = r6
        L42:
            r4 = r13
            r2 = r0
        L44:
            boolean r6 = r10.f22760m
            if (r6 != 0) goto L53
            r10.f22762o = r0
            r10.f22761n = r13
            r13 = 0
            r10.f22763p = r13
            r13 = 1
            r10.f22760m = r13
        L53:
            r10.f22757j = r11
            r10.f22759l = r2
            com.google.android.exoplayer2.video.d$b r11 = r10.f22753f
            if (r11 == 0) goto L78
            long r12 = r10.f22755h
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 != 0) goto L67
            goto L78
        L67:
            long r6 = r11.f22770a
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 != 0) goto L6e
            return r4
        L6e:
            long r8 = r10.f22755h
            long r11 = m47461a(r4, r6, r8)
            long r13 = r10.f22756i
            long r11 = r11 - r13
            return r11
        L78:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.C6859d.m47462a(long, long):long");
    }

    @TargetApi(17)
    /* renamed from: a */
    private C6860a m47460a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new C6860a(displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m47456c() {
        Display defaultDisplay = this.f22752e.getDefaultDisplay();
        if (defaultDisplay != null) {
            double refreshRate = defaultDisplay.getRefreshRate();
            Double.isNaN(refreshRate);
            this.f22755h = (long) (1.0E9d / refreshRate);
            this.f22756i = (this.f22755h * f22750c) / 100;
        }
    }

    /* renamed from: b */
    private boolean m47457b(long j, long j2) {
        return Math.abs((j2 - this.f22761n) - (j - this.f22762o)) > f22749b;
    }

    /* renamed from: a */
    private static long m47461a(long j, long j2, long j3) {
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
    @TargetApi(17)
    /* renamed from: com.google.android.exoplayer2.video.d$a */
    /* loaded from: classes4.dex */
    public final class C6860a implements DisplayManager.DisplayListener {

        /* renamed from: b */
        private final DisplayManager f22765b;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public C6860a(DisplayManager displayManager) {
            this.f22765b = displayManager;
        }

        /* renamed from: a */
        public void m47455a() {
            this.f22765b.registerDisplayListener(this, null);
        }

        /* renamed from: b */
        public void m47454b() {
            this.f22765b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                C6859d.this.m47456c();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.d$b */
    /* loaded from: classes4.dex */
    private static final class Choreographer$FrameCallbackC6861b implements Handler.Callback, Choreographer.FrameCallback {

        /* renamed from: b */
        private static final int f22766b = 0;

        /* renamed from: c */
        private static final int f22767c = 1;

        /* renamed from: d */
        private static final int f22768d = 2;

        /* renamed from: e */
        private static final Choreographer$FrameCallbackC6861b f22769e = new Choreographer$FrameCallbackC6861b();

        /* renamed from: h */
        private Choreographer f22773h;

        /* renamed from: i */
        private int f22774i;

        /* renamed from: a */
        public volatile long f22770a = C6011c.f17743b;

        /* renamed from: g */
        private final HandlerThread f22772g = new HandlerThread("ChoreographerOwner:Handler");

        /* renamed from: f */
        private final Handler f22771f = new Handler(this.f22772g.getLooper(), this);

        /* renamed from: a */
        public static Choreographer$FrameCallbackC6861b m47453a() {
            return f22769e;
        }

        private Choreographer$FrameCallbackC6861b() {
            this.f22772g.start();
            this.f22771f.sendEmptyMessage(0);
        }

        /* renamed from: b */
        public void m47452b() {
            this.f22771f.sendEmptyMessage(1);
        }

        /* renamed from: c */
        public void m47451c() {
            this.f22771f.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f22770a = j;
            this.f22773h.postFrameCallbackDelayed(this, C6859d.f22748a);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m47450d();
                return true;
            } else if (i == 1) {
                m47449e();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                m47448f();
                return true;
            }
        }

        /* renamed from: d */
        private void m47450d() {
            this.f22773h = Choreographer.getInstance();
        }

        /* renamed from: e */
        private void m47449e() {
            this.f22774i++;
            if (this.f22774i == 1) {
                this.f22773h.postFrameCallback(this);
            }
        }

        /* renamed from: f */
        private void m47448f() {
            this.f22774i--;
            if (this.f22774i == 0) {
                this.f22773h.removeFrameCallback(this);
                this.f22770a = C6011c.f17743b;
            }
        }
    }
}
