package com.airbnb.lottie.p048a.p050b;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2571l;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p054e.C2532j;
import com.airbnb.lottie.p054e.C2533k;

/* renamed from: com.airbnb.lottie.a.b.o */
/* loaded from: classes2.dex */
public class C2467o {

    /* renamed from: a */
    private final Matrix f4742a = new Matrix();

    /* renamed from: b */
    private final AbstractC2452a<PointF, PointF> f4743b;

    /* renamed from: c */
    private final AbstractC2452a<?, PointF> f4744c;

    /* renamed from: d */
    private final AbstractC2452a<C2533k, C2533k> f4745d;

    /* renamed from: e */
    private final AbstractC2452a<Float, Float> f4746e;

    /* renamed from: f */
    private final AbstractC2452a<Integer, Integer> f4747f;
    @AbstractC0209ag

    /* renamed from: g */
    private final AbstractC2452a<?, Float> f4748g;
    @AbstractC0209ag

    /* renamed from: h */
    private final AbstractC2452a<?, Float> f4749h;

    public C2467o(C2571l lVar) {
        this.f4743b = lVar.m67366a().mo67358a();
        this.f4744c = lVar.m67365b().mo67358a();
        this.f4745d = lVar.m67364c().mo67358a();
        this.f4746e = lVar.m67363d().mo67358a();
        this.f4747f = lVar.m67362e().mo67358a();
        if (lVar.m67361f() != null) {
            this.f4748g = lVar.m67361f().mo67358a();
        } else {
            this.f4748g = null;
        }
        if (lVar.m67360g() != null) {
            this.f4749h = lVar.m67360g().mo67358a();
        } else {
            this.f4749h = null;
        }
    }

    /* renamed from: a */
    public void m67671a(AbstractC2594a aVar) {
        aVar.m67233a(this.f4743b);
        aVar.m67233a(this.f4744c);
        aVar.m67233a(this.f4745d);
        aVar.m67233a(this.f4746e);
        aVar.m67233a(this.f4747f);
        AbstractC2452a<?, Float> aVar2 = this.f4748g;
        if (aVar2 != null) {
            aVar.m67233a(aVar2);
        }
        AbstractC2452a<?, Float> aVar3 = this.f4749h;
        if (aVar3 != null) {
            aVar.m67233a(aVar3);
        }
    }

    /* renamed from: a */
    public void m67672a(AbstractC2452a.AbstractC2453a aVar) {
        this.f4743b.m67697a(aVar);
        this.f4744c.m67697a(aVar);
        this.f4745d.m67697a(aVar);
        this.f4746e.m67697a(aVar);
        this.f4747f.m67697a(aVar);
        AbstractC2452a<?, Float> aVar2 = this.f4748g;
        if (aVar2 != null) {
            aVar2.m67697a(aVar);
        }
        AbstractC2452a<?, Float> aVar3 = this.f4749h;
        if (aVar3 != null) {
            aVar3.m67697a(aVar);
        }
    }

    /* renamed from: a */
    public void m67673a(float f) {
        this.f4743b.mo67678a(f);
        this.f4744c.mo67678a(f);
        this.f4745d.mo67678a(f);
        this.f4746e.mo67678a(f);
        this.f4747f.mo67678a(f);
        AbstractC2452a<?, Float> aVar = this.f4748g;
        if (aVar != null) {
            aVar.mo67678a(f);
        }
        AbstractC2452a<?, Float> aVar2 = this.f4749h;
        if (aVar2 != null) {
            aVar2.mo67678a(f);
        }
    }

    /* renamed from: a */
    public AbstractC2452a<?, Integer> m67674a() {
        return this.f4747f;
    }

    @AbstractC0209ag
    /* renamed from: b */
    public AbstractC2452a<?, Float> m67669b() {
        return this.f4748g;
    }

    @AbstractC0209ag
    /* renamed from: c */
    public AbstractC2452a<?, Float> m67667c() {
        return this.f4749h;
    }

    /* renamed from: d */
    public Matrix m67666d() {
        this.f4742a.reset();
        PointF e = this.f4744c.mo67662e();
        if (!(e.x == 0.0f && e.y == 0.0f)) {
            this.f4742a.preTranslate(e.x, e.y);
        }
        float floatValue = this.f4746e.mo67662e().floatValue();
        if (floatValue != 0.0f) {
            this.f4742a.preRotate(floatValue);
        }
        C2533k e2 = this.f4745d.mo67662e();
        if (!(e2.m67496a() == 1.0f && e2.m67495b() == 1.0f)) {
            this.f4742a.preScale(e2.m67496a(), e2.m67495b());
        }
        PointF e3 = this.f4743b.mo67662e();
        if (!(e3.x == 0.0f && e3.y == 0.0f)) {
            this.f4742a.preTranslate(-e3.x, -e3.y);
        }
        return this.f4742a;
    }

    /* renamed from: b */
    public Matrix m67668b(float f) {
        PointF e = this.f4744c.mo67662e();
        PointF e2 = this.f4743b.mo67662e();
        C2533k e3 = this.f4745d.mo67662e();
        float floatValue = this.f4746e.mo67662e().floatValue();
        this.f4742a.reset();
        this.f4742a.preTranslate(e.x * f, e.y * f);
        double d = f;
        this.f4742a.preScale((float) Math.pow(e3.m67496a(), d), (float) Math.pow(e3.m67495b(), d));
        this.f4742a.preRotate(floatValue * f, e2.x, e2.y);
        return this.f4742a;
    }

    /* renamed from: a */
    public <T> boolean m67670a(T t, @AbstractC0209ag C2532j<T> jVar) {
        AbstractC2452a<?, Float> aVar;
        AbstractC2452a<?, Float> aVar2;
        if (t == AbstractC2552i.f4896e) {
            this.f4743b.m67696a((C2532j<PointF>) jVar);
            return true;
        } else if (t == AbstractC2552i.f4897f) {
            this.f4744c.m67696a((C2532j<PointF>) jVar);
            return true;
        } else if (t == AbstractC2552i.f4900i) {
            this.f4745d.m67696a((C2532j<C2533k>) jVar);
            return true;
        } else if (t == AbstractC2552i.f4901j) {
            this.f4746e.m67696a((C2532j<Float>) jVar);
            return true;
        } else if (t == AbstractC2552i.f4894c) {
            this.f4747f.m67696a((C2532j<Integer>) jVar);
            return true;
        } else if (t == AbstractC2552i.f4912u && (aVar2 = this.f4748g) != null) {
            aVar2.m67696a((C2532j<Float>) jVar);
            return true;
        } else if (t != AbstractC2552i.f4913v || (aVar = this.f4749h) == null) {
            return false;
        } else {
            aVar.m67696a((C2532j<Float>) jVar);
            return true;
        }
    }
}
