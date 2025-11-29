package com.p440wj.rebound;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;

/* renamed from: com.wj.rebound.a */
/* loaded from: classes5.dex */
abstract class AbstractC16622a {
    AbstractC16622a() {
    }

    /* renamed from: a */
    public static AbstractC16646n m22178a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return C16623a.m22177a();
        }
        return C16625b.m22171a();
    }

    /* renamed from: com.wj.rebound.a$b */
    /* loaded from: classes5.dex */
    private static class C16625b extends AbstractC16646n {

        /* renamed from: b */
        private final Handler f52265b;

        /* renamed from: c */
        private final Runnable f52266c = new Runnable() { // from class: com.wj.rebound.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (C16625b.this.f52267d && C16625b.this.f52339a != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    C16625b.this.f52339a.m22149b(uptimeMillis - C16625b.this.f52268e);
                    C16625b.this.f52268e = uptimeMillis;
                    C16625b.this.f52265b.post(C16625b.this.f52266c);
                }
            }
        };

        /* renamed from: d */
        private boolean f52267d;

        /* renamed from: e */
        private long f52268e;

        /* renamed from: a */
        public static AbstractC16646n m22171a() {
            return new C16625b(new Handler());
        }

        public C16625b(Handler handler) {
            this.f52265b = handler;
        }

        @Override // com.p440wj.rebound.AbstractC16646n
        /* renamed from: b */
        public void mo22061b() {
            if (!this.f52267d) {
                this.f52267d = true;
                this.f52268e = SystemClock.uptimeMillis();
                this.f52265b.removeCallbacks(this.f52266c);
                this.f52265b.post(this.f52266c);
            }
        }

        @Override // com.p440wj.rebound.AbstractC16646n
        /* renamed from: c */
        public void mo22060c() {
            this.f52267d = false;
            this.f52265b.removeCallbacks(this.f52266c);
        }
    }

    @TargetApi(16)
    /* renamed from: com.wj.rebound.a$a */
    /* loaded from: classes5.dex */
    private static class C16623a extends AbstractC16646n {

        /* renamed from: b */
        private final Choreographer f52260b;

        /* renamed from: c */
        private final Choreographer.FrameCallback f52261c = new Choreographer.FrameCallback() { // from class: com.wj.rebound.a.a.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (C16623a.this.f52262d && C16623a.this.f52339a != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    C16623a.this.f52339a.m22149b(uptimeMillis - C16623a.this.f52263e);
                    C16623a.this.f52263e = uptimeMillis;
                    C16623a.this.f52260b.postFrameCallback(C16623a.this.f52261c);
                }
            }
        };

        /* renamed from: d */
        private boolean f52262d;

        /* renamed from: e */
        private long f52263e;

        /* renamed from: a */
        public static C16623a m22177a() {
            return new C16623a(Choreographer.getInstance());
        }

        public C16623a(Choreographer choreographer) {
            this.f52260b = choreographer;
        }

        @Override // com.p440wj.rebound.AbstractC16646n
        /* renamed from: b */
        public void mo22061b() {
            if (!this.f52262d) {
                this.f52262d = true;
                this.f52263e = SystemClock.uptimeMillis();
                this.f52260b.removeFrameCallback(this.f52261c);
                this.f52260b.postFrameCallback(this.f52261c);
            }
        }

        @Override // com.p440wj.rebound.AbstractC16646n
        /* renamed from: c */
        public void mo22060c() {
            this.f52262d = false;
            this.f52260b.removeFrameCallback(this.f52261c);
        }
    }
}
