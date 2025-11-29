package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2428a implements AbstractC2433d, AbstractC2439j, AbstractC2452a.AbstractC2453a {

    /* renamed from: f */
    private final C2537g f4599f;

    /* renamed from: g */
    private final AbstractC2594a f4600g;

    /* renamed from: i */
    private final float[] f4602i;

    /* renamed from: j */
    private final AbstractC2452a<?, Float> f4603j;

    /* renamed from: k */
    private final AbstractC2452a<?, Integer> f4604k;

    /* renamed from: l */
    private final List<AbstractC2452a<?, Float>> f4605l;
    @AbstractC0209ag

    /* renamed from: m */
    private final AbstractC2452a<?, Float> f4606m;
    @AbstractC0209ag

    /* renamed from: n */
    private AbstractC2452a<ColorFilter, ColorFilter> f4607n;

    /* renamed from: b */
    private final PathMeasure f4595b = new PathMeasure();

    /* renamed from: c */
    private final Path f4596c = new Path();

    /* renamed from: d */
    private final Path f4597d = new Path();

    /* renamed from: e */
    private final RectF f4598e = new RectF();

    /* renamed from: h */
    private final List<C2430a> f4601h = new ArrayList();

    /* renamed from: a */
    final Paint f4594a = new Paint(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2428a(C2537g gVar, AbstractC2594a aVar, Paint.Cap cap, Paint.Join join, C2563d dVar, C2561b bVar, List<C2561b> list, C2561b bVar2) {
        this.f4599f = gVar;
        this.f4600g = aVar;
        this.f4594a.setStyle(Paint.Style.STROKE);
        this.f4594a.setStrokeCap(cap);
        this.f4594a.setStrokeJoin(join);
        this.f4604k = dVar.mo67358a();
        this.f4603j = bVar.mo67358a();
        if (bVar2 == null) {
            this.f4606m = null;
        } else {
            this.f4606m = bVar2.mo67358a();
        }
        this.f4605l = new ArrayList(list.size());
        this.f4602i = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.f4605l.add(list.get(i).mo67358a());
        }
        aVar.m67233a(this.f4604k);
        aVar.m67233a(this.f4603j);
        for (int i2 = 0; i2 < this.f4605l.size(); i2++) {
            aVar.m67233a(this.f4605l.get(i2));
        }
        AbstractC2452a<?, Float> aVar2 = this.f4606m;
        if (aVar2 != null) {
            aVar.m67233a(aVar2);
        }
        this.f4604k.m67697a(this);
        this.f4603j.m67697a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f4605l.get(i3).m67697a(this);
        }
        AbstractC2452a<?, Float> aVar3 = this.f4606m;
        if (aVar3 != null) {
            aVar3.m67697a(this);
        }
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        this.f4599f.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        C2450s sVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = list.get(size);
            if (bVar instanceof C2450s) {
                C2450s sVar2 = (C2450s) bVar;
                if (sVar2.m67702c() == ShapeTrimPath.Type.Individually) {
                    sVar = sVar2;
                }
            }
        }
        if (sVar != null) {
            sVar.m67703a(this);
        }
        C2430a aVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            AbstractC2431b bVar2 = list2.get(size2);
            if (bVar2 instanceof C2450s) {
                C2450s sVar3 = (C2450s) bVar2;
                if (sVar3.m67702c() == ShapeTrimPath.Type.Individually) {
                    if (aVar != null) {
                        this.f4601h.add(aVar);
                    }
                    aVar = new C2430a(sVar3);
                    sVar3.m67703a(this);
                }
            }
            if (bVar2 instanceof AbstractC2443m) {
                if (aVar == null) {
                    aVar = new C2430a(sVar);
                }
                aVar.f4608a.add((AbstractC2443m) bVar2);
            }
        }
        if (aVar != null) {
            this.f4601h.add(aVar);
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        C2522e.m67523b("StrokeContent#draw");
        this.f4594a.setAlpha(C2519e.m67540a((int) ((((i / 255.0f) * this.f4604k.mo67662e().intValue()) / 100.0f) * 255.0f), 0, 255));
        this.f4594a.setStrokeWidth(this.f4603j.mo67662e().floatValue() * C2520f.m67530a(matrix));
        if (this.f4594a.getStrokeWidth() <= 0.0f) {
            C2522e.m67522c("StrokeContent#draw");
            return;
        }
        m67726a(matrix);
        AbstractC2452a<ColorFilter, ColorFilter> aVar = this.f4607n;
        if (aVar != null) {
            this.f4594a.setColorFilter(aVar.mo67662e());
        }
        for (int i2 = 0; i2 < this.f4601h.size(); i2++) {
            C2430a aVar2 = this.f4601h.get(i2);
            if (aVar2.f4609b != null) {
                m67727a(canvas, aVar2, matrix);
            } else {
                C2522e.m67523b("StrokeContent#buildPath");
                this.f4596c.reset();
                for (int size = aVar2.f4608a.size() - 1; size >= 0; size--) {
                    this.f4596c.addPath(((AbstractC2443m) aVar2.f4608a.get(size)).mo67704e(), matrix);
                }
                C2522e.m67522c("StrokeContent#buildPath");
                C2522e.m67523b("StrokeContent#drawPath");
                canvas.drawPath(this.f4596c, this.f4594a);
                C2522e.m67522c("StrokeContent#drawPath");
            }
        }
        C2522e.m67522c("StrokeContent#draw");
    }

    /* renamed from: a */
    private void m67727a(Canvas canvas, C2430a aVar, Matrix matrix) {
        C2522e.m67523b("StrokeContent#applyTrimPath");
        if (aVar.f4609b == null) {
            C2522e.m67522c("StrokeContent#applyTrimPath");
            return;
        }
        this.f4596c.reset();
        for (int size = aVar.f4608a.size() - 1; size >= 0; size--) {
            this.f4596c.addPath(((AbstractC2443m) aVar.f4608a.get(size)).mo67704e(), matrix);
        }
        this.f4595b.setPath(this.f4596c, false);
        float length = this.f4595b.getLength();
        while (this.f4595b.nextContour()) {
            length += this.f4595b.getLength();
        }
        float floatValue = (aVar.f4609b.m67699f().mo67662e().floatValue() * length) / 360.0f;
        float floatValue2 = ((aVar.f4609b.m67701d().mo67662e().floatValue() * length) / 100.0f) + floatValue;
        float floatValue3 = ((aVar.f4609b.m67700e().mo67662e().floatValue() * length) / 100.0f) + floatValue;
        float f = 0.0f;
        for (int size2 = aVar.f4608a.size() - 1; size2 >= 0; size2--) {
            this.f4597d.set(((AbstractC2443m) aVar.f4608a.get(size2)).mo67704e());
            this.f4597d.transform(matrix);
            this.f4595b.setPath(this.f4597d, false);
            float length2 = this.f4595b.getLength();
            float f2 = 1.0f;
            if (floatValue3 > length) {
                float f3 = floatValue3 - length;
                if (f3 < f + length2 && f < f3) {
                    C2520f.m67529a(this.f4597d, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f3 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f4597d, this.f4594a);
                    f += length2;
                }
            }
            float f4 = f + length2;
            if (f4 >= floatValue2 && f <= floatValue3) {
                if (f4 > floatValue3 || floatValue2 >= f) {
                    float f5 = floatValue2 < f ? 0.0f : (floatValue2 - f) / length2;
                    if (floatValue3 <= f4) {
                        f2 = (floatValue3 - f) / length2;
                    }
                    C2520f.m67529a(this.f4597d, f5, f2, 0.0f);
                    canvas.drawPath(this.f4597d, this.f4594a);
                } else {
                    canvas.drawPath(this.f4597d, this.f4594a);
                }
            }
            f += length2;
        }
        C2522e.m67522c("StrokeContent#applyTrimPath");
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        C2522e.m67523b("StrokeContent#getBounds");
        this.f4596c.reset();
        for (int i = 0; i < this.f4601h.size(); i++) {
            C2430a aVar = this.f4601h.get(i);
            for (int i2 = 0; i2 < aVar.f4608a.size(); i2++) {
                this.f4596c.addPath(((AbstractC2443m) aVar.f4608a.get(i2)).mo67704e(), matrix);
            }
        }
        this.f4596c.computeBounds(this.f4598e, false);
        float floatValue = this.f4603j.mo67662e().floatValue();
        RectF rectF2 = this.f4598e;
        float f = floatValue / 2.0f;
        rectF2.set(rectF2.left - f, this.f4598e.top - f, this.f4598e.right + f, this.f4598e.bottom + f);
        rectF.set(this.f4598e);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C2522e.m67522c("StrokeContent#getBounds");
    }

    /* renamed from: a */
    private void m67726a(Matrix matrix) {
        C2522e.m67523b("StrokeContent#applyDashPattern");
        if (this.f4605l.isEmpty()) {
            C2522e.m67522c("StrokeContent#applyDashPattern");
            return;
        }
        float a = C2520f.m67530a(matrix);
        for (int i = 0; i < this.f4605l.size(); i++) {
            this.f4602i[i] = this.f4605l.get(i).mo67662e().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.f4602i;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f4602i;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.f4602i;
            fArr3[i] = fArr3[i] * a;
        }
        AbstractC2452a<?, Float> aVar = this.f4606m;
        this.f4594a.setPathEffect(new DashPathEffect(this.f4602i, aVar == null ? 0.0f : aVar.mo67662e().floatValue()));
        C2522e.m67522c("StrokeContent#applyDashPattern");
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    @AbstractC0235i
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        if (t == AbstractC2552i.f4895d) {
            this.f4604k.m67696a((C2532j<Integer>) jVar);
        } else if (t == AbstractC2552i.f4902k) {
            this.f4603j.m67696a((C2532j<Float>) jVar);
        } else if (t != AbstractC2552i.f4915x) {
        } else {
            if (jVar == null) {
                this.f4607n = null;
                return;
            }
            this.f4607n = new C2468p(jVar);
            this.f4607n.m67697a(this);
            this.f4600g.m67233a(this.f4607n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.airbnb.lottie.a.a.a$a */
    /* loaded from: classes2.dex */
    public static final class C2430a {

        /* renamed from: a */
        private final List<AbstractC2443m> f4608a;
        @AbstractC0209ag

        /* renamed from: b */
        private final C2450s f4609b;

        private C2430a(@AbstractC0209ag C2450s sVar) {
            this.f4608a = new ArrayList();
            this.f4609b = sVar;
        }
    }
}
