package com.asha.vrlib.p099b;

import com.asha.vrlib.C3285b;

/* renamed from: com.asha.vrlib.b.c */
/* loaded from: classes2.dex */
public class C3290c {

    /* renamed from: a */
    private float[] f9843a = new float[16];

    /* renamed from: b */
    private float[] f9844b = new float[16];

    /* renamed from: c */
    private float f9845c;

    /* renamed from: d */
    private float f9846d;

    /* renamed from: a */
    public float[] m61035a() {
        return this.f9843a;
    }

    /* renamed from: b */
    public float[] m61033b() {
        return this.f9844b;
    }

    /* renamed from: c */
    public float m61032c() {
        return this.f9845c;
    }

    /* renamed from: d */
    public float m61031d() {
        return this.f9846d;
    }

    /* renamed from: a */
    public void m61034a(C3285b bVar) {
        this.f9845c = bVar.m61094h();
        this.f9846d = bVar.m61093i();
        System.arraycopy(bVar.m61092j(), 0, this.f9843a, 0, 16);
        System.arraycopy(bVar.m61095g(), 0, this.f9844b, 0, 16);
    }
}
