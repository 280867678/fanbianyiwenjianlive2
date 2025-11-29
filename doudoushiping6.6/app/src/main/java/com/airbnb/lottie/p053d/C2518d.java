package com.airbnb.lottie.p053d;

/* renamed from: com.airbnb.lottie.d.d */
/* loaded from: classes2.dex */
public class C2518d {

    /* renamed from: a */
    private float f4788a;

    /* renamed from: b */
    private int f4789b;

    /* renamed from: a */
    public void m67546a(float f) {
        this.f4788a += f;
        this.f4789b++;
        int i = this.f4789b;
        if (i == Integer.MAX_VALUE) {
            this.f4788a /= 2.0f;
            this.f4789b = i / 2;
        }
    }

    /* renamed from: a */
    public float m67547a() {
        int i = this.f4789b;
        if (i == 0) {
            return 0.0f;
        }
        return this.f4788a / i;
    }
}
