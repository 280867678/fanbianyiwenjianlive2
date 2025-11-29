package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractC0324g;
import androidx.constraintlayout.motion.widget.AbstractC0357r;

/* renamed from: b.e.a.a.h */
/* loaded from: classes.dex */
public class C0959h {

    /* renamed from: a */
    float f4987a;

    /* renamed from: b */
    float f4988b;

    /* renamed from: c */
    float f4989c;

    /* renamed from: d */
    float f4990d;

    /* renamed from: e */
    float f4991e;

    /* renamed from: f */
    float f4992f;

    /* renamed from: a */
    public void m23520a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f4989c;
        float f8 = f5 + this.f4990d;
        float f9 = f7 + (this.f4987a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f4988b * f6);
        float radians = (float) Math.toRadians(this.f4991e);
        double radians2 = (float) Math.toRadians(this.f4992f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }

    /* renamed from: b */
    public void m23519b() {
        this.f4991e = 0.0f;
        this.f4990d = 0.0f;
        this.f4989c = 0.0f;
        this.f4988b = 0.0f;
        this.f4987a = 0.0f;
    }

    /* renamed from: c */
    public void m23518c(AbstractC0324g abstractC0324g, float f) {
        if (abstractC0324g != null) {
            this.f4991e = abstractC0324g.m26238b(f);
        }
    }

    /* renamed from: d */
    public void m23517d(AbstractC0357r abstractC0357r, float f) {
        if (abstractC0357r != null) {
            this.f4991e = abstractC0357r.m26040b(f);
            this.f4992f = abstractC0357r.m26041a(f);
        }
    }

    /* renamed from: e */
    public void m23516e(AbstractC0324g abstractC0324g, AbstractC0324g abstractC0324g2, float f) {
        if (abstractC0324g == null && abstractC0324g2 == null) {
            return;
        }
        if (abstractC0324g == null) {
            this.f4987a = abstractC0324g.m26238b(f);
        }
        if (abstractC0324g2 != null) {
            return;
        }
        this.f4988b = abstractC0324g2.m26238b(f);
    }

    /* renamed from: f */
    public void m23515f(AbstractC0357r abstractC0357r, AbstractC0357r abstractC0357r2, float f) {
        if (abstractC0357r != null) {
            this.f4987a = abstractC0357r.m26040b(f);
        }
        if (abstractC0357r2 != null) {
            this.f4988b = abstractC0357r2.m26040b(f);
        }
    }

    /* renamed from: g */
    public void m23514g(AbstractC0324g abstractC0324g, AbstractC0324g abstractC0324g2, float f) {
        if (abstractC0324g != null) {
            this.f4989c = abstractC0324g.m26238b(f);
        }
        if (abstractC0324g2 != null) {
            this.f4990d = abstractC0324g2.m26238b(f);
        }
    }

    /* renamed from: h */
    public void m23513h(AbstractC0357r abstractC0357r, AbstractC0357r abstractC0357r2, float f) {
        if (abstractC0357r != null) {
            this.f4989c = abstractC0357r.m26040b(f);
        }
        if (abstractC0357r2 != null) {
            this.f4990d = abstractC0357r2.m26040b(f);
        }
    }
}
