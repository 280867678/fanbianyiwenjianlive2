package com.p440wj.rebound;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* renamed from: com.wj.rebound.f */
/* loaded from: classes5.dex */
public class C16633f {

    /* renamed from: a */
    private static final long f52294a = 17;

    /* renamed from: b */
    private static final boolean f52295b;

    /* renamed from: c */
    private static final C16633f f52296c;

    /* renamed from: d */
    private Handler f52297d;

    /* renamed from: e */
    private Choreographer f52298e;

    static {
        f52295b = Build.VERSION.SDK_INT >= 16;
        f52296c = new C16633f();
    }

    /* renamed from: a */
    public static C16633f m22131a() {
        return f52296c;
    }

    private C16633f() {
        if (f52295b) {
            this.f52298e = m22126b();
        } else {
            this.f52297d = new Handler(Looper.getMainLooper());
        }
    }

    /* renamed from: a */
    public void m22128a(AbstractC16634a aVar) {
        if (f52295b) {
            m22130a(aVar.m22123a());
        } else {
            this.f52297d.postDelayed(aVar.m22121b(), 0L);
        }
    }

    /* renamed from: a */
    public void m22127a(AbstractC16634a aVar, long j) {
        if (f52295b) {
            m22129a(aVar.m22123a(), j);
        } else {
            this.f52297d.postDelayed(aVar.m22121b(), j + f52294a);
        }
    }

    /* renamed from: b */
    public void m22124b(AbstractC16634a aVar) {
        if (f52295b) {
            m22125b(aVar.m22123a());
        } else {
            this.f52297d.removeCallbacks(aVar.m22121b());
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private Choreographer m22126b() {
        return Choreographer.getInstance();
    }

    @TargetApi(16)
    /* renamed from: a */
    private void m22130a(Choreographer.FrameCallback frameCallback) {
        this.f52298e.postFrameCallback(frameCallback);
    }

    @TargetApi(16)
    /* renamed from: a */
    private void m22129a(Choreographer.FrameCallback frameCallback, long j) {
        this.f52298e.postFrameCallbackDelayed(frameCallback, j);
    }

    @TargetApi(16)
    /* renamed from: b */
    private void m22125b(Choreographer.FrameCallback frameCallback) {
        this.f52298e.removeFrameCallback(frameCallback);
    }

    /* renamed from: com.wj.rebound.f$a */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC16634a {

        /* renamed from: a */
        private Runnable f52299a;

        /* renamed from: b */
        private Choreographer.FrameCallback f52300b;

        /* renamed from: a */
        public abstract void mo22122a(long j);

        @TargetApi(16)
        /* renamed from: a */
        Choreographer.FrameCallback m22123a() {
            if (this.f52300b == null) {
                this.f52300b = new Choreographer.FrameCallback() { // from class: com.wj.rebound.f.a.1
                    @Override // android.view.Choreographer.FrameCallback
                    public void doFrame(long j) {
                        AbstractC16634a.this.mo22122a(j);
                    }
                };
            }
            return this.f52300b;
        }

        /* renamed from: b */
        Runnable m22121b() {
            if (this.f52299a == null) {
                this.f52299a = new Runnable() { // from class: com.wj.rebound.f.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC16634a.this.mo22122a(System.nanoTime());
                    }
                };
            }
            return this.f52299a;
        }
    }
}
