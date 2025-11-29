package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2584g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2467o;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.airbnb.lottie.a.a.p */
/* loaded from: classes2.dex */
public class C2447p implements AbstractC2433d, AbstractC2438i, AbstractC2439j, AbstractC2443m, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private final Matrix f4696a = new Matrix();

    /* renamed from: b */
    private final Path f4697b = new Path();

    /* renamed from: c */
    private final C2537g f4698c;

    /* renamed from: d */
    private final AbstractC2594a f4699d;

    /* renamed from: e */
    private final String f4700e;

    /* renamed from: f */
    private final AbstractC2452a<Float, Float> f4701f;

    /* renamed from: g */
    private final AbstractC2452a<Float, Float> f4702g;

    /* renamed from: h */
    private final C2467o f4703h;

    /* renamed from: i */
    private C2432c f4704i;

    public C2447p(C2537g gVar, AbstractC2594a aVar, C2584g gVar2) {
        this.f4698c = gVar;
        this.f4699d = aVar;
        this.f4700e = gVar2.m67294a();
        this.f4701f = gVar2.m67293b().mo67358a();
        aVar.m67233a(this.f4701f);
        this.f4701f.m67697a(this);
        this.f4702g = gVar2.m67292c().mo67358a();
        aVar.m67233a(this.f4702g);
        this.f4702g.m67697a(this);
        this.f4703h = gVar2.m67291d().m67359h();
        this.f4703h.m67671a(aVar);
        this.f4703h.m67672a(this);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2438i
    /* renamed from: a */
    public void mo67706a(ListIterator<AbstractC2431b> listIterator) {
        if (this.f4704i == null) {
            while (listIterator.hasPrevious() && listIterator.previous() != this) {
            }
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasPrevious()) {
                arrayList.add(listIterator.previous());
                listIterator.remove();
            }
            Collections.reverse(arrayList);
            this.f4704i = new C2432c(this.f4698c, this.f4699d, "Repeater", arrayList, null);
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4700e;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        this.f4704i.mo67228a(list, list2);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        Path e = this.f4704i.mo67704e();
        this.f4697b.reset();
        float floatValue = this.f4701f.mo67662e().floatValue();
        float floatValue2 = this.f4702g.mo67662e().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.f4696a.set(this.f4703h.m67668b(i + floatValue2));
            this.f4697b.addPath(e, this.f4696a);
        }
        return this.f4697b;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.f4701f.mo67662e().floatValue();
        float floatValue2 = this.f4702g.mo67662e().floatValue();
        float floatValue3 = this.f4703h.m67669b().mo67662e().floatValue() / 100.0f;
        float floatValue4 = this.f4703h.m67667c().mo67662e().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.f4696a.set(matrix);
            float f = i2;
            this.f4696a.preConcat(this.f4703h.m67668b(f + floatValue2));
            this.f4704i.mo67235a(canvas, this.f4696a, (int) (i * C2519e.m67543a(floatValue3, floatValue4, f / floatValue)));
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        this.f4704i.mo67209a(rectF, matrix);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        this.f4698c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        if (!this.f4703h.m67670a(t, jVar)) {
            if (t == AbstractC2552i.f4904m) {
                this.f4701f.m67696a((C2532j<Float>) jVar);
            } else if (t == AbstractC2552i.f4905n) {
                this.f4702g.m67696a((C2532j<Float>) jVar);
            }
        }
    }
}
