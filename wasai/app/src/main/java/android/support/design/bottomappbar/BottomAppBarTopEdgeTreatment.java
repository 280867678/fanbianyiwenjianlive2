package android.support.design.bottomappbar;

import android.support.design.p022g.EdgeTreatment;
import android.support.design.p022g.ShapePath;

/* renamed from: android.support.design.bottomappbar.a */
/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    private float f900a;

    /* renamed from: b */
    private float f901b;

    /* renamed from: c */
    private float f902c;

    /* renamed from: d */
    private float f903d;

    /* renamed from: e */
    private float f904e;

    @Override // android.support.design.p022g.EdgeTreatment
    /* renamed from: a */
    public void mo25508a(float f, float f2, ShapePath dVar) {
        float f3 = this.f902c;
        if (f3 == 0.0f) {
            dVar.m25489b(f, 0.0f);
            return;
        }
        float f4 = ((this.f901b * 2.0f) + f3) / 2.0f;
        float f5 = f2 * this.f900a;
        float f6 = (f / 2.0f) + this.f904e;
        float f7 = (this.f903d * f2) + ((1.0f - f2) * f4);
        if (f7 / f4 >= 1.0f) {
            dVar.m25489b(f, 0.0f);
            return;
        }
        float f8 = f4 + f5;
        float f9 = f7 + f5;
        float sqrt = (float) Math.sqrt((f8 * f8) - (f9 * f9));
        float f10 = f6 - sqrt;
        float f11 = f6 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f9));
        float f12 = 90.0f - degrees;
        float f13 = f10 - f5;
        dVar.m25489b(f13, 0.0f);
        float f14 = f5 * 2.0f;
        dVar.m25491a(f13, 0.0f, f10 + f5, f14, 270.0f, degrees);
        dVar.m25491a(f6 - f4, (-f4) - f7, f6 + f4, f4 - f7, 180.0f - f12, (f12 * 2.0f) - 180.0f);
        dVar.m25491a(f11 - f5, 0.0f, f11 + f5, f14, 270.0f - degrees, degrees);
        dVar.m25489b(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25559a(float f) {
        this.f904e = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m25560a() {
        return this.f904e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m25558b() {
        return this.f903d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25557b(float f) {
        this.f903d = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m25556c() {
        return this.f902c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m25555c(float f) {
        this.f902c = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m25554d() {
        return this.f901b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m25553d(float f) {
        this.f901b = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m25552e() {
        return this.f900a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m25551e(float f) {
        this.f900a = f;
    }
}
