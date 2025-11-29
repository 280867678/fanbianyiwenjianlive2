package com.google.android.material.bottomappbar;

import com.google.android.material.i.c;
import com.google.android.material.i.g;

/* compiled from: BottomAppBarTopEdgeTreatment.java */
/* loaded from: classes.dex */
public class a extends c {
    private static final int f = 90;
    private static final int g = 180;
    private static final int h = 270;
    private static final int i = 180;

    /* renamed from: a  reason: collision with root package name */
    private float f6810a;

    /* renamed from: b  reason: collision with root package name */
    private float f6811b;

    /* renamed from: c  reason: collision with root package name */
    private float f6812c;

    /* renamed from: d  reason: collision with root package name */
    private float f6813d;
    private float e;

    public a(float f2, float f3, float f4) {
        this.f6811b = f2;
        this.f6810a = f3;
        this.f6813d = f4;
        if (f4 >= 0.0f) {
            this.e = 0.0f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    @Override // com.google.android.material.i.c
    public void a(float f2, float f3, g gVar) {
        float f4 = this.f6812c;
        if (f4 == 0.0f) {
            gVar.a(f2, 0.0f);
            return;
        }
        float f5 = ((this.f6811b * 2.0f) + f4) / 2.0f;
        float f6 = f3 * this.f6810a;
        float f7 = (f2 / 2.0f) + this.e;
        float f8 = (this.f6813d * f3) + ((1.0f - f3) * f5);
        if (f8 / f5 >= 1.0f) {
            gVar.a(f2, 0.0f);
            return;
        }
        float f9 = f5 + f6;
        float f10 = f8 + f6;
        float sqrt = (float) Math.sqrt((f9 * f9) - (f10 * f10));
        float f11 = f7 - sqrt;
        float f12 = f7 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f10));
        float f13 = 90.0f - degrees;
        float f14 = f11 - f6;
        gVar.a(f14, 0.0f);
        float f15 = f6 * 2.0f;
        gVar.a(f14, 0.0f, f11 + f6, f15, 270.0f, degrees);
        gVar.a(f7 - f5, (-f5) - f8, f7 + f5, f5 - f8, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        gVar.a(f12 - f6, 0.0f, f12 + f6, f15, 270.0f - degrees, degrees);
        gVar.a(f2, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.f6811b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f6810a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.f6812c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(float f2) {
        this.e = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(float f2) {
        this.f6811b = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float f2) {
        this.f6810a = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(float f2) {
        this.f6812c = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float e() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a() {
        return this.f6813d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f2) {
        this.f6813d = f2;
    }
}
