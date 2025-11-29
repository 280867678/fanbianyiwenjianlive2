package com.airbnb.lottie.p048a.p049a;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.n */
/* loaded from: classes2.dex */
public class C2444n implements AbstractC2439j, AbstractC2443m, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private static final float f4671a = 0.47829f;

    /* renamed from: b */
    private static final float f4672b = 0.25f;

    /* renamed from: c */
    private final Path f4673c = new Path();

    /* renamed from: d */
    private final String f4674d;

    /* renamed from: e */
    private final C2537g f4675e;

    /* renamed from: f */
    private final PolystarShape.Type f4676f;

    /* renamed from: g */
    private final AbstractC2452a<?, Float> f4677g;

    /* renamed from: h */
    private final AbstractC2452a<?, PointF> f4678h;

    /* renamed from: i */
    private final AbstractC2452a<?, Float> f4679i;
    @AbstractC0209ag

    /* renamed from: j */
    private final AbstractC2452a<?, Float> f4680j;

    /* renamed from: k */
    private final AbstractC2452a<?, Float> f4681k;
    @AbstractC0209ag

    /* renamed from: l */
    private final AbstractC2452a<?, Float> f4682l;

    /* renamed from: m */
    private final AbstractC2452a<?, Float> f4683m;
    @AbstractC0209ag

    /* renamed from: n */
    private C2450s f4684n;

    /* renamed from: o */
    private boolean f4685o;

    public C2444n(C2537g gVar, AbstractC2594a aVar, PolystarShape polystarShape) {
        this.f4675e = gVar;
        this.f4674d = polystarShape.m67348a();
        this.f4676f = polystarShape.m67347b();
        this.f4677g = polystarShape.m67346c().mo67358a();
        this.f4678h = polystarShape.m67345d().mo67358a();
        this.f4679i = polystarShape.m67344e().mo67358a();
        this.f4681k = polystarShape.m67342g().mo67358a();
        this.f4683m = polystarShape.m67340i().mo67358a();
        if (this.f4676f == PolystarShape.Type.Star) {
            this.f4680j = polystarShape.m67343f().mo67358a();
            this.f4682l = polystarShape.m67341h().mo67358a();
        } else {
            this.f4680j = null;
            this.f4682l = null;
        }
        aVar.m67233a(this.f4677g);
        aVar.m67233a(this.f4678h);
        aVar.m67233a(this.f4679i);
        aVar.m67233a(this.f4681k);
        aVar.m67233a(this.f4683m);
        if (this.f4676f == PolystarShape.Type.Star) {
            aVar.m67233a(this.f4680j);
            aVar.m67233a(this.f4682l);
        }
        this.f4677g.m67697a(this);
        this.f4678h.m67697a(this);
        this.f4679i.m67697a(this);
        this.f4681k.m67697a(this);
        this.f4683m.m67697a(this);
        if (this.f4676f == PolystarShape.Type.Star) {
            this.f4681k.m67697a(this);
            this.f4683m.m67697a(this);
        }
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        m67710c();
    }

    /* renamed from: c */
    private void m67710c() {
        this.f4685o = false;
        this.f4675e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list.size(); i++) {
            AbstractC2431b bVar = list.get(i);
            if (bVar instanceof C2450s) {
                C2450s sVar = (C2450s) bVar;
                if (sVar.m67702c() == ShapeTrimPath.Type.Simultaneously) {
                    this.f4684n = sVar;
                    this.f4684n.m67703a(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        if (this.f4685o) {
            return this.f4673c;
        }
        this.f4673c.reset();
        int i = C24451.f4686a[this.f4676f.ordinal()];
        if (i == 1) {
            m67709d();
        } else if (i == 2) {
            m67708f();
        }
        this.f4673c.close();
        C2520f.m67528a(this.f4673c, this.f4684n);
        this.f4685o = true;
        return this.f4673c;
    }

    /* renamed from: com.airbnb.lottie.a.a.n$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C24451 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4686a = new int[PolystarShape.Type.values().length];

        static {
            try {
                f4686a[PolystarShape.Type.Star.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4686a[PolystarShape.Type.Polygon.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4674d;
    }

    /* renamed from: d */
    private void m67709d() {
        AbstractC2452a<?, Float> aVar;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        double d2;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float floatValue = this.f4677g.mo67662e().floatValue();
        double radians = Math.toRadians((this.f4679i == null ? 0.0d : aVar.mo67662e().floatValue()) - 90.0d);
        double d3 = floatValue;
        Double.isNaN(d3);
        float f17 = (float) (6.283185307179586d / d3);
        float f18 = f17 / 2.0f;
        float f19 = floatValue - ((int) floatValue);
        if (f19 != 0.0f) {
            double d4 = (1.0f - f19) * f18;
            Double.isNaN(d4);
            radians += d4;
        }
        float floatValue2 = this.f4681k.mo67662e().floatValue();
        float floatValue3 = this.f4680j.mo67662e().floatValue();
        AbstractC2452a<?, Float> aVar2 = this.f4682l;
        float floatValue4 = aVar2 != null ? aVar2.mo67662e().floatValue() / 100.0f : 0.0f;
        AbstractC2452a<?, Float> aVar3 = this.f4683m;
        float floatValue5 = aVar3 != null ? aVar3.mo67662e().floatValue() / 100.0f : 0.0f;
        if (f19 != 0.0f) {
            float f20 = ((floatValue2 - floatValue3) * f19) + floatValue3;
            double d5 = f20;
            double cos = Math.cos(radians);
            Double.isNaN(d5);
            d = d3;
            float f21 = (float) (d5 * cos);
            double sin = Math.sin(radians);
            Double.isNaN(d5);
            float f22 = (float) (d5 * sin);
            this.f4673c.moveTo(f21, f22);
            double d6 = (f17 * f19) / 2.0f;
            Double.isNaN(d6);
            d2 = radians + d6;
            f3 = f21;
            f = f20;
            f5 = floatValue2;
            f2 = f22;
            f4 = f18;
        } else {
            d = d3;
            f5 = floatValue2;
            double d7 = f5;
            double cos2 = Math.cos(radians);
            Double.isNaN(d7);
            f4 = f18;
            f3 = (float) (d7 * cos2);
            double sin2 = Math.sin(radians);
            Double.isNaN(d7);
            f2 = (float) (d7 * sin2);
            this.f4673c.moveTo(f3, f2);
            double d8 = f4;
            Double.isNaN(d8);
            d2 = radians + d8;
            f = 0.0f;
        }
        double ceil = Math.ceil(d) * 2.0d;
        int i = 0;
        double d9 = d2;
        boolean z = false;
        while (true) {
            double d10 = i;
            if (d10 < ceil) {
                float f23 = z ? f5 : floatValue3;
                if (f == 0.0f || d10 != ceil - 2.0d) {
                    f6 = f23;
                    f7 = f4;
                } else {
                    f7 = (f17 * f19) / 2.0f;
                    f6 = f23;
                }
                if (f == 0.0f || d10 != ceil - 1.0d) {
                    f8 = f17;
                    f10 = f6;
                    f9 = f5;
                } else {
                    f8 = f17;
                    f9 = f5;
                    f10 = f;
                }
                double d11 = f10;
                double cos3 = Math.cos(d9);
                Double.isNaN(d11);
                float f24 = (float) (d11 * cos3);
                double sin3 = Math.sin(d9);
                Double.isNaN(d11);
                float f25 = (float) (d11 * sin3);
                if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                    this.f4673c.lineTo(f24, f25);
                    f11 = f25;
                    f14 = f4;
                    f13 = floatValue3;
                    f12 = floatValue4;
                    f15 = floatValue5;
                    f16 = f7;
                } else {
                    f14 = f4;
                    f13 = floatValue3;
                    f12 = floatValue4;
                    double atan2 = (float) (Math.atan2(f2, f3) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan2);
                    float sin4 = (float) Math.sin(atan2);
                    f15 = floatValue5;
                    double d12 = f25;
                    f16 = f7;
                    f11 = f25;
                    double atan22 = (float) (Math.atan2(d12, f24) - 1.5707963267948966d);
                    float cos5 = (float) Math.cos(atan22);
                    float sin5 = (float) Math.sin(atan22);
                    float f26 = z ? f12 : f15;
                    float f27 = z ? f15 : f12;
                    float f28 = z ? f13 : f9;
                    float f29 = z ? f9 : f13;
                    float f30 = f28 * f26 * f4671a;
                    float f31 = cos4 * f30;
                    float f32 = f30 * sin4;
                    float f33 = f29 * f27 * f4671a;
                    float f34 = cos5 * f33;
                    float f35 = f33 * sin5;
                    if (f19 != 0.0f) {
                        if (i == 0) {
                            f31 *= f19;
                            f32 *= f19;
                        } else if (d10 == ceil - 1.0d) {
                            f34 *= f19;
                            f35 *= f19;
                        }
                    }
                    this.f4673c.cubicTo(f3 - f31, f2 - f32, f24 + f34, f11 + f35, f24, f11);
                }
                double d13 = f16;
                Double.isNaN(d13);
                d9 += d13;
                z = !z;
                i++;
                floatValue5 = f15;
                f3 = f24;
                f4 = f14;
                f5 = f9;
                f17 = f8;
                floatValue3 = f13;
                floatValue4 = f12;
                f2 = f11;
            } else {
                PointF e = this.f4678h.mo67662e();
                this.f4673c.offset(e.x, e.y);
                this.f4673c.close();
                return;
            }
        }
    }

    /* renamed from: f */
    private void m67708f() {
        AbstractC2452a<?, Float> aVar;
        double d;
        double d2;
        double d3;
        int i;
        int floor = (int) Math.floor(this.f4677g.mo67662e().floatValue());
        double radians = Math.toRadians((this.f4679i == null ? 0.0d : aVar.mo67662e().floatValue()) - 90.0d);
        double d4 = floor;
        Double.isNaN(d4);
        float floatValue = this.f4683m.mo67662e().floatValue() / 100.0f;
        float floatValue2 = this.f4681k.mo67662e().floatValue();
        double d5 = floatValue2;
        double cos = Math.cos(radians);
        Double.isNaN(d5);
        float f = (float) (cos * d5);
        double sin = Math.sin(radians);
        Double.isNaN(d5);
        float f2 = (float) (sin * d5);
        this.f4673c.moveTo(f, f2);
        double d6 = (float) (6.283185307179586d / d4);
        Double.isNaN(d6);
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < ceil) {
            double cos2 = Math.cos(d7);
            Double.isNaN(d5);
            float f3 = (float) (cos2 * d5);
            double sin2 = Math.sin(d7);
            Double.isNaN(d5);
            ceil = ceil;
            float f4 = (float) (d5 * sin2);
            if (floatValue != 0.0f) {
                d3 = d5;
                i = i2;
                d2 = d7;
                double atan2 = (float) (Math.atan2(f2, f) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                d = d6;
                double atan22 = (float) (Math.atan2(f4, f3) - 1.5707963267948966d);
                float f5 = floatValue2 * floatValue * f4672b;
                this.f4673c.cubicTo(f - (cos3 * f5), f2 - (((float) Math.sin(atan2)) * f5), f3 + (((float) Math.cos(atan22)) * f5), f4 + (f5 * ((float) Math.sin(atan22))), f3, f4);
            } else {
                d2 = d7;
                d3 = d5;
                d = d6;
                i = i2;
                this.f4673c.lineTo(f3, f4);
            }
            Double.isNaN(d);
            d7 = d2 + d;
            i2 = i + 1;
            f2 = f4;
            f = f3;
            d5 = d3;
            d6 = d;
        }
        PointF e = this.f4678h.mo67662e();
        this.f4673c.offset(e.x, e.y);
        this.f4673c.close();
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        AbstractC2452a<?, Float> aVar;
        AbstractC2452a<?, Float> aVar2;
        if (t == AbstractC2552i.f4906o) {
            this.f4677g.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4907p) {
            this.f4679i.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4899h) {
            this.f4678h.m67696a((C2532j<PointF>) jVar);
        } else if (t == AbstractC2552i.f4908q && (aVar2 = this.f4680j) != null) {
            aVar2.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4909r) {
            this.f4681k.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4910s && (aVar = this.f4682l) != null) {
            aVar.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4911t) {
            this.f4683m.m67696a((C2532j<Float>) jVar);
        }
    }
}
