package tencent.p806z7;

import tencent.p559r8.C5082o;
import tencent.p559r8.EdgeTreatment;
import tencent.p583s1.outline;

/* renamed from: tencent.z7.f */
/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {

    /* renamed from: a */
    public float f27391a;

    /* renamed from: b */
    public float f27392b;

    /* renamed from: c */
    public float f27393c;

    /* renamed from: d */
    public float f27394d;

    /* renamed from: f */
    public float f27396f = -1.0f;

    /* renamed from: e */
    public float f27395e = 0.0f;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.f27392b = f;
        this.f27391a = f2;
        m115c(f3);
    }

    @Override // tencent.p559r8.EdgeTreatment
    /* renamed from: b */
    public void mo116b(float f, float f2, float f3, C5082o oVar) {
        float f4;
        float f5;
        float f6 = this.f27393c;
        if (f6 == 0.0f) {
            oVar.m3831d(f, 0.0f);
            return;
        }
        float f7 = ((this.f27392b * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.f27391a;
        float f9 = f2 + this.f27395e;
        float a = outline.m3639a(1.0f, f3, f7, this.f27394d * f3);
        if (a / f7 >= 1.0f) {
            oVar.m3831d(f, 0.0f);
            return;
        }
        float f10 = this.f27396f;
        float f11 = f10 * f3;
        boolean z = f10 == -1.0f || Math.abs((f10 * 2.0f) - f6) < 0.1f;
        if (!z) {
            f5 = 1.75f;
            f4 = 0.0f;
        } else {
            f4 = a;
            f5 = 0.0f;
        }
        float f12 = f7 + f8;
        float f13 = f4 + f8;
        float sqrt = (float) Math.sqrt((f12 * f12) - (f13 * f13));
        float f14 = f9 - sqrt;
        float f15 = f9 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f13));
        float f16 = (90.0f - degrees) + f5;
        oVar.m3831d(f14, 0.0f);
        float f17 = f8 * 2.0f;
        oVar.m3834a(f14 - f8, 0.0f, f14 + f8, f17, 270.0f, degrees);
        if (z) {
            oVar.m3834a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f16, (f16 * 2.0f) - 180.0f);
        } else {
            float f18 = this.f27392b;
            float f19 = f11 * 2.0f;
            float f20 = f9 - f7;
            oVar.m3834a(f20, -(f11 + f18), f20 + f18 + f19, f18 + f11, 180.0f - f16, ((f16 * 2.0f) - 180.0f) / 2.0f);
            float f21 = f9 + f7;
            float f22 = this.f27392b;
            oVar.m3831d(f21 - ((f22 / 2.0f) + f11), f22 + f11);
            float f23 = this.f27392b;
            oVar.m3834a(f21 - (f19 + f23), -(f11 + f23), f21, f23 + f11, 90.0f, f16 - 90.0f);
        }
        oVar.m3834a(f15 - f8, 0.0f, f15 + f8, f17, 270.0f - degrees, degrees);
        oVar.m3831d(f, 0.0f);
    }

    /* renamed from: c */
    public void m115c(float f) {
        if (f >= 0.0f) {
            this.f27394d = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }
}
