package com.wuyr.pathlayoutmanager.p445a;

/* renamed from: com.wuyr.pathlayoutmanager.a.a */
/* loaded from: classes2.dex */
public class Keyframes {

    /* renamed from: a */
    private int f23722a;

    /* renamed from: b */
    private float[] f23723b;

    /* renamed from: c */
    private float[] f23724c;

    /* renamed from: d */
    private float[] f23725d;

    /* renamed from: e */
    private PosTan f23726e;

    /* renamed from: f */
    private float f23727f;

    /* renamed from: g */
    private float f23728g;

    /* renamed from: a */
    public int m3189a() {
        return (int) this.f23727f;
    }

    /* renamed from: b */
    public int m3187b() {
        return (int) this.f23728g;
    }

    /* renamed from: a */
    public PosTan m3188a(float f) {
        if (f >= 1.0f || f < 0.0f) {
            return null;
        }
        int i = (int) (this.f23722a * f);
        this.f23726e.m3183a(this.f23723b[i], this.f23724c[i], this.f23725d[i]);
        return this.f23726e;
    }

    /* renamed from: c */
    public int m3186c() {
        return this.f23722a / 2;
    }

    /* renamed from: d */
    public void m3185d() {
        this.f23723b = null;
        this.f23724c = null;
        this.f23725d = null;
        this.f23726e = null;
    }
}
