package com.android.volley;

/* renamed from: com.android.volley.d */
/* loaded from: classes2.dex */
public class C3102d implements AbstractC3116l {

    /* renamed from: a */
    public static final int f9302a = 2500;

    /* renamed from: b */
    public static final int f9303b = 1;

    /* renamed from: c */
    public static final float f9304c = 1.0f;

    /* renamed from: d */
    private int f9305d;

    /* renamed from: e */
    private int f9306e;

    /* renamed from: f */
    private final int f9307f;

    /* renamed from: g */
    private final float f9308g;

    public C3102d() {
        this(2500, 1, 1.0f);
    }

    public C3102d(int i, int i2, float f) {
        this.f9305d = i;
        this.f9307f = i2;
        this.f9308g = f;
    }

    @Override // com.android.volley.AbstractC3116l
    /* renamed from: a */
    public int mo61705a() {
        return this.f9305d;
    }

    @Override // com.android.volley.AbstractC3116l
    /* renamed from: b */
    public int mo61703b() {
        return this.f9306e;
    }

    /* renamed from: c */
    public float m61725c() {
        return this.f9308g;
    }

    @Override // com.android.volley.AbstractC3116l
    /* renamed from: a */
    public void mo61704a(VolleyError volleyError) throws VolleyError {
        this.f9306e++;
        int i = this.f9305d;
        this.f9305d = (int) (i + (i * this.f9308g));
        if (!m61724d()) {
            throw volleyError;
        }
    }

    /* renamed from: d */
    protected boolean m61724d() {
        return this.f9306e <= this.f9307f;
    }
}
