package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p054e.C2532j;

/* renamed from: com.airbnb.lottie.a.a.r */
/* loaded from: classes2.dex */
public class C2449r extends AbstractC2428a {

    /* renamed from: b */
    private final AbstractC2594a f4711b;

    /* renamed from: c */
    private final String f4712c;

    /* renamed from: d */
    private final AbstractC2452a<Integer, Integer> f4713d;
    @AbstractC0209ag

    /* renamed from: e */
    private AbstractC2452a<ColorFilter, ColorFilter> f4714e;

    public C2449r(C2537g gVar, AbstractC2594a aVar, ShapeStroke shapeStroke) {
        super(gVar, aVar, shapeStroke.m67333g().toPaintCap(), shapeStroke.m67332h().toPaintJoin(), shapeStroke.m67337c(), shapeStroke.m67336d(), shapeStroke.m67335e(), shapeStroke.m67334f());
        this.f4711b = aVar;
        this.f4712c = shapeStroke.m67339a();
        this.f4713d = shapeStroke.m67338b().mo67358a();
        this.f4713d.m67697a(this);
        aVar.m67233a(this.f4713d);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2428a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        this.f4594a.setColor(this.f4713d.mo67662e().intValue());
        if (this.f4714e != null) {
            this.f4594a.setColorFilter(this.f4714e.mo67662e());
        }
        super.mo67235a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4712c;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2428a, com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        super.mo67202a((C2449r) t, (C2532j<C2449r>) jVar);
        if (t == AbstractC2552i.f4893b) {
            this.f4713d.m67696a((C2532j<Integer>) jVar);
        } else if (t != AbstractC2552i.f4915x) {
        } else {
            if (jVar == null) {
                this.f4714e = null;
                return;
            }
            this.f4714e = new C2468p(jVar);
            this.f4714e.m67697a(this);
            this.f4711b.m67233a(this.f4713d);
        }
    }
}
