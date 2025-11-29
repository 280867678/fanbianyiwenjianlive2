package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractC0324g;
import androidx.constraintlayout.motion.widget.AbstractC0357r;

/* renamed from: b.e.a.a.h */
/* loaded from: classes.dex */
public class C0951h {

    /* renamed from: a */
    float f5002a;

    /* renamed from: b */
    float f5003b;

    /* renamed from: c */
    float f5004c;

    /* renamed from: d */
    float f5005d;

    /* renamed from: e */
    float f5006e;

    /* renamed from: f */
    float f5007f;

    /* renamed from: a */
    public void m22475a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f5004c;
        float f8 = f5 + this.f5005d;
        float f9 = f7 + (this.f5002a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f5003b * f6);
        float radians = (float) Math.toRadians(this.f5006e);
        double radians2 = (float) Math.toRadians(this.f5007f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }

    /* renamed from: b */
    public void m22474b() {
        this.f5006e = 0.0f;
        this.f5005d = 0.0f;
        this.f5004c = 0.0f;
        this.f5003b = 0.0f;
        this.f5002a = 0.0f;
    }

    /* renamed from: c */
    public void m22473c(AbstractC0324g abstractC0324g, float f) {
        if (abstractC0324g != null) {
            this.f5006e = abstractC0324g.m25203b(f);
        }
    }

    /* renamed from: d */
    public void m22472d(AbstractC0357r abstractC0357r, float f) {
        if (abstractC0357r != null) {
            this.f5006e = abstractC0357r.m25005b(f);
            this.f5007f = abstractC0357r.m25006a(f);
        }
    }

    /* renamed from: e */
    public void m22471e(AbstractC0324g abstractC0324g, AbstractC0324g abstractC0324g2, float f) {
        if (abstractC0324g == null && abstractC0324g2 == null) {
            return;
        }
        if (abstractC0324g == null) {
            this.f5002a = abstractC0324g.m25203b(f);
        }
        if (abstractC0324g2 != null) {
            return;
        }
        this.f5003b = abstractC0324g2.m25203b(f);
    }

    /* renamed from: f */
    public void m22470f(AbstractC0357r abstractC0357r, AbstractC0357r abstractC0357r2, float f) {
        if (abstractC0357r != null) {
            this.f5002a = abstractC0357r.m25005b(f);
        }
        if (abstractC0357r2 != null) {
            this.f5003b = abstractC0357r2.m25005b(f);
        }
    }

    /* renamed from: g */
    public void m22469g(AbstractC0324g abstractC0324g, AbstractC0324g abstractC0324g2, float f) {
        if (abstractC0324g != null) {
            this.f5004c = abstractC0324g.m25203b(f);
        }
        if (abstractC0324g2 != null) {
            this.f5005d = abstractC0324g2.m25203b(f);
        }
    }

    /* renamed from: h */
    public void m22468h(AbstractC0357r abstractC0357r, AbstractC0357r abstractC0357r2, float f) {
        if (abstractC0357r != null) {
            this.f5004c = abstractC0357r.m25005b(f);
        }
        if (abstractC0357r2 != null) {
            this.f5005d = abstractC0357r2.m25005b(f);
        }
    }
}
