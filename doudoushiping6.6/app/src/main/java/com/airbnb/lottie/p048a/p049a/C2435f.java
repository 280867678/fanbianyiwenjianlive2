package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2586i;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.f */
/* loaded from: classes2.dex */
public class C2435f implements AbstractC2433d, AbstractC2439j, AbstractC2452a.AbstractC2453a {

    /* renamed from: c */
    private final AbstractC2594a f4629c;

    /* renamed from: d */
    private final String f4630d;

    /* renamed from: f */
    private final AbstractC2452a<Integer, Integer> f4632f;

    /* renamed from: g */
    private final AbstractC2452a<Integer, Integer> f4633g;
    @AbstractC0209ag

    /* renamed from: h */
    private AbstractC2452a<ColorFilter, ColorFilter> f4634h;

    /* renamed from: i */
    private final C2537g f4635i;

    /* renamed from: a */
    private final Path f4627a = new Path();

    /* renamed from: b */
    private final Paint f4628b = new Paint(1);

    /* renamed from: e */
    private final List<AbstractC2443m> f4631e = new ArrayList();

    public C2435f(C2537g gVar, AbstractC2594a aVar, C2586i iVar) {
        this.f4629c = aVar;
        this.f4630d = iVar.m67285a();
        this.f4635i = gVar;
        if (iVar.m67284b() == null || iVar.m67283c() == null) {
            this.f4632f = null;
            this.f4633g = null;
            return;
        }
        this.f4627a.setFillType(iVar.m67282d());
        this.f4632f = iVar.m67284b().mo67358a();
        this.f4632f.m67697a(this);
        aVar.m67233a(this.f4632f);
        this.f4633g = iVar.m67283c().mo67358a();
        this.f4633g.m67697a(this);
        aVar.m67233a(this.f4633g);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        this.f4635i.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list2.size(); i++) {
            AbstractC2431b bVar = list2.get(i);
            if (bVar instanceof AbstractC2443m) {
                this.f4631e.add((AbstractC2443m) bVar);
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4630d;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        C2522e.m67523b("FillContent#draw");
        this.f4628b.setColor(this.f4632f.mo67662e().intValue());
        this.f4628b.setAlpha(C2519e.m67540a((int) ((((i / 255.0f) * this.f4633g.mo67662e().intValue()) / 100.0f) * 255.0f), 0, 255));
        AbstractC2452a<ColorFilter, ColorFilter> aVar = this.f4634h;
        if (aVar != null) {
            this.f4628b.setColorFilter(aVar.mo67662e());
        }
        this.f4627a.reset();
        for (int i2 = 0; i2 < this.f4631e.size(); i2++) {
            this.f4627a.addPath(this.f4631e.get(i2).mo67704e(), matrix);
        }
        canvas.drawPath(this.f4627a, this.f4628b);
        C2522e.m67522c("FillContent#draw");
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        this.f4627a.reset();
        for (int i = 0; i < this.f4631e.size(); i++) {
            this.f4627a.addPath(this.f4631e.get(i).mo67704e(), matrix);
        }
        this.f4627a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        if (t == AbstractC2552i.f4892a) {
            this.f4632f.m67696a((C2532j<Integer>) jVar);
        } else if (t == AbstractC2552i.f4895d) {
            this.f4633g.m67696a((C2532j<Integer>) jVar);
        } else if (t != AbstractC2552i.f4915x) {
        } else {
            if (jVar == null) {
                this.f4634h = null;
                return;
            }
            this.f4634h = new C2468p(jVar);
            this.f4634h.m67697a(this);
            this.f4629c.m67233a(this.f4634h);
        }
    }
}
