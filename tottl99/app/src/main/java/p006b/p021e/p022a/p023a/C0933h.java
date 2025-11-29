package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractC0313g;
import androidx.constraintlayout.motion.widget.AbstractC0346r;

/* renamed from: b.e.a.a.h */
/* loaded from: classes.dex */
public class C0933h {

    /* renamed from: a */
    float f4996a;

    /* renamed from: b */
    float f4997b;

    /* renamed from: c */
    float f4998c;

    /* renamed from: d */
    float f4999d;

    /* renamed from: e */
    float f5000e;

    /* renamed from: f */
    float f5001f;

    /* renamed from: a */
    public void mo5442a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f4998c;
        float f8 = f5 + this.f4999d;
        float f9 = f7 + (this.f4996a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f4997b * f6);
        float radians = (float) Math.toRadians(this.f5000e);
        double radians2 = (float) Math.toRadians(this.f5001f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }

    /* renamed from: b */
    public void mo5443b() {
        this.f5000e = 0.0f;
        this.f4999d = 0.0f;
        this.f4998c = 0.0f;
        this.f4997b = 0.0f;
        this.f4996a = 0.0f;
    }

    /* renamed from: c */
    public void mo5444c(AbstractC0313g abstractC0313g, float f) {
        if (abstractC0313g != null) {
            this.f5000e = abstractC0313g.mo2174b(f);
        }
    }

    /* renamed from: d */
    public void mo5445d(AbstractC0346r abstractC0346r, float f) {
        if (abstractC0346r != null) {
            this.f5000e = abstractC0346r.mo2283b(f);
            this.f5001f = abstractC0346r.mo2282a(f);
        }
    }

    /* renamed from: e */
    public void mo5446e(AbstractC0313g abstractC0313g, AbstractC0313g abstractC0313g2, float f) {
        if (abstractC0313g == null && abstractC0313g2 == null) {
            return;
        }
        if (abstractC0313g == null) {
            this.f4996a = abstractC0313g.mo2174b(f);
        }
        if (abstractC0313g2 != null) {
            return;
        }
        this.f4997b = abstractC0313g2.mo2174b(f);
    }

    /* renamed from: f */
    public void mo5447f(AbstractC0346r abstractC0346r, AbstractC0346r abstractC0346r2, float f) {
        if (abstractC0346r != null) {
            this.f4996a = abstractC0346r.mo2283b(f);
        }
        if (abstractC0346r2 != null) {
            this.f4997b = abstractC0346r2.mo2283b(f);
        }
    }

    /* renamed from: g */
    public void mo5448g(AbstractC0313g abstractC0313g, AbstractC0313g abstractC0313g2, float f) {
        if (abstractC0313g != null) {
            this.f4998c = abstractC0313g.mo2174b(f);
        }
        if (abstractC0313g2 != null) {
            this.f4999d = abstractC0313g2.mo2174b(f);
        }
    }

    /* renamed from: h */
    public void mo5449h(AbstractC0346r abstractC0346r, AbstractC0346r abstractC0346r2, float f) {
        if (abstractC0346r != null) {
            this.f4998c = abstractC0346r.mo2283b(f);
        }
        if (abstractC0346r2 != null) {
            this.f4999d = abstractC0346r2.mo2283b(f);
        }
    }
}
