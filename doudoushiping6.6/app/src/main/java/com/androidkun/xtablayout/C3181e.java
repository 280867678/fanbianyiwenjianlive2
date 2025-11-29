package com.androidkun.xtablayout;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.androidkun.xtablayout.C3171d;

/* renamed from: com.androidkun.xtablayout.e */
/* loaded from: classes2.dex */
class C3181e extends C3171d.AbstractC3178e {

    /* renamed from: a */
    private static final int f9560a = 10;

    /* renamed from: b */
    private static final int f9561b = 200;

    /* renamed from: c */
    private static final Handler f9562c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private long f9563d;

    /* renamed from: e */
    private boolean f9564e;

    /* renamed from: i */
    private Interpolator f9568i;

    /* renamed from: j */
    private C3171d.AbstractC3178e.AbstractC3179a f9569j;

    /* renamed from: k */
    private C3171d.AbstractC3178e.AbstractC3180b f9570k;

    /* renamed from: l */
    private float f9571l;

    /* renamed from: f */
    private final int[] f9565f = new int[2];

    /* renamed from: g */
    private final float[] f9566g = new float[2];

    /* renamed from: h */
    private int f9567h = 200;

    /* renamed from: m */
    private final Runnable f9572m = new Runnable() { // from class: com.androidkun.xtablayout.e.1
        @Override // java.lang.Runnable
        public void run() {
            C3181e.this.m61441i();
        }
    };

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61440a() {
        if (!this.f9564e) {
            if (this.f9568i == null) {
                this.f9568i = new AccelerateDecelerateInterpolator();
            }
            this.f9563d = SystemClock.uptimeMillis();
            this.f9564e = true;
            C3171d.AbstractC3178e.AbstractC3179a aVar = this.f9569j;
            if (aVar != null) {
                aVar.mo61446a();
            }
            f9562c.postDelayed(this.f9572m, 10L);
        }
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: b */
    public boolean mo61433b() {
        return this.f9564e;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61436a(Interpolator interpolator) {
        this.f9568i = interpolator;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61435a(C3171d.AbstractC3178e.AbstractC3179a aVar) {
        this.f9569j = aVar;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61434a(C3171d.AbstractC3178e.AbstractC3180b bVar) {
        this.f9570k = bVar;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61437a(int i, int i2) {
        int[] iArr = this.f9565f;
        iArr[0] = i;
        iArr[1] = i2;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: c */
    public int mo61432c() {
        int[] iArr = this.f9565f;
        return C3167a.m61470a(iArr[0], iArr[1], mo61429f());
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61439a(float f, float f2) {
        float[] fArr = this.f9566g;
        fArr[0] = f;
        fArr[1] = f2;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: d */
    public float mo61431d() {
        float[] fArr = this.f9566g;
        return C3167a.m61471a(fArr[0], fArr[1], mo61429f());
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: a */
    public void mo61438a(int i) {
        this.f9567h = i;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: e */
    public void mo61430e() {
        this.f9564e = false;
        f9562c.removeCallbacks(this.f9572m);
        C3171d.AbstractC3178e.AbstractC3179a aVar = this.f9569j;
        if (aVar != null) {
            aVar.mo61444c();
        }
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: f */
    public float mo61429f() {
        return this.f9571l;
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: g */
    public void mo61428g() {
        if (this.f9564e) {
            this.f9564e = false;
            f9562c.removeCallbacks(this.f9572m);
            this.f9571l = 1.0f;
            C3171d.AbstractC3178e.AbstractC3180b bVar = this.f9570k;
            if (bVar != null) {
                bVar.mo61443a();
            }
            C3171d.AbstractC3178e.AbstractC3179a aVar = this.f9569j;
            if (aVar != null) {
                aVar.mo61445b();
            }
        }
    }

    @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e
    /* renamed from: h */
    public long mo61427h() {
        return this.f9567h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m61441i() {
        if (this.f9564e) {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.f9563d)) / this.f9567h;
            Interpolator interpolator = this.f9568i;
            if (interpolator != null) {
                uptimeMillis = interpolator.getInterpolation(uptimeMillis);
            }
            this.f9571l = uptimeMillis;
            C3171d.AbstractC3178e.AbstractC3180b bVar = this.f9570k;
            if (bVar != null) {
                bVar.mo61443a();
            }
            if (SystemClock.uptimeMillis() >= this.f9563d + this.f9567h) {
                this.f9564e = false;
                C3171d.AbstractC3178e.AbstractC3179a aVar = this.f9569j;
                if (aVar != null) {
                    aVar.mo61445b();
                }
            }
        }
        if (this.f9564e) {
            f9562c.postDelayed(this.f9572m, 10L);
        }
    }
}
