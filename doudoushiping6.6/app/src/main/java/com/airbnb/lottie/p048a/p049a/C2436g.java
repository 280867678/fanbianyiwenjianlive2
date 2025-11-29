package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.LongSparseArray;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2580c;
import com.airbnb.lottie.model.content.C2581d;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.g */
/* loaded from: classes2.dex */
public class C2436g implements AbstractC2433d, AbstractC2439j, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private static final int f4636a = 32;
    @AbstractC0208af

    /* renamed from: b */
    private final String f4637b;

    /* renamed from: c */
    private final AbstractC2594a f4638c;

    /* renamed from: d */
    private final LongSparseArray<LinearGradient> f4639d = new LongSparseArray<>();

    /* renamed from: e */
    private final LongSparseArray<RadialGradient> f4640e = new LongSparseArray<>();

    /* renamed from: f */
    private final Matrix f4641f = new Matrix();

    /* renamed from: g */
    private final Path f4642g = new Path();

    /* renamed from: h */
    private final Paint f4643h = new Paint(1);

    /* renamed from: i */
    private final RectF f4644i = new RectF();

    /* renamed from: j */
    private final List<AbstractC2443m> f4645j = new ArrayList();

    /* renamed from: k */
    private final GradientType f4646k;

    /* renamed from: l */
    private final AbstractC2452a<C2580c, C2580c> f4647l;

    /* renamed from: m */
    private final AbstractC2452a<Integer, Integer> f4648m;

    /* renamed from: n */
    private final AbstractC2452a<PointF, PointF> f4649n;

    /* renamed from: o */
    private final AbstractC2452a<PointF, PointF> f4650o;
    @AbstractC0209ag

    /* renamed from: p */
    private AbstractC2452a<ColorFilter, ColorFilter> f4651p;

    /* renamed from: q */
    private final C2537g f4652q;

    /* renamed from: r */
    private final int f4653r;

    public C2436g(C2537g gVar, AbstractC2594a aVar, C2581d dVar) {
        this.f4638c = aVar;
        this.f4637b = dVar.m67318a();
        this.f4652q = gVar;
        this.f4646k = dVar.m67317b();
        this.f4642g.setFillType(dVar.m67316c());
        this.f4653r = (int) (gVar.m67398z().m67485d() / 32.0f);
        this.f4647l = dVar.m67315d().mo67358a();
        this.f4647l.m67697a(this);
        aVar.m67233a(this.f4647l);
        this.f4648m = dVar.m67314e().mo67358a();
        this.f4648m.m67697a(this);
        aVar.m67233a(this.f4648m);
        this.f4649n = dVar.m67313f().mo67358a();
        this.f4649n.m67697a(this);
        aVar.m67233a(this.f4649n);
        this.f4650o = dVar.m67312g().mo67358a();
        this.f4650o.m67697a(this);
        aVar.m67233a(this.f4650o);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        this.f4652q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list2.size(); i++) {
            AbstractC2431b bVar = list2.get(i);
            if (bVar instanceof AbstractC2443m) {
                this.f4645j.add((AbstractC2443m) bVar);
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        C2522e.m67523b("GradientFillContent#draw");
        this.f4642g.reset();
        for (int i2 = 0; i2 < this.f4645j.size(); i2++) {
            this.f4642g.addPath(this.f4645j.get(i2).mo67704e(), matrix);
        }
        this.f4642g.computeBounds(this.f4644i, false);
        if (this.f4646k == GradientType.Linear) {
            shader = m67718c();
        } else {
            shader = m67717d();
        }
        this.f4641f.set(matrix);
        shader.setLocalMatrix(this.f4641f);
        this.f4643h.setShader(shader);
        AbstractC2452a<ColorFilter, ColorFilter> aVar = this.f4651p;
        if (aVar != null) {
            this.f4643h.setColorFilter(aVar.mo67662e());
        }
        this.f4643h.setAlpha(C2519e.m67540a((int) ((((i / 255.0f) * this.f4648m.mo67662e().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f4642g, this.f4643h);
        C2522e.m67522c("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        this.f4642g.reset();
        for (int i = 0; i < this.f4645j.size(); i++) {
            this.f4642g.addPath(this.f4645j.get(i).mo67704e(), matrix);
        }
        this.f4642g.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4637b;
    }

    /* renamed from: c */
    private LinearGradient m67718c() {
        long e = m67716e();
        LinearGradient linearGradient = this.f4639d.get(e);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF e2 = this.f4649n.mo67662e();
        PointF e3 = this.f4650o.mo67662e();
        C2580c e4 = this.f4647l.mo67662e();
        LinearGradient linearGradient2 = new LinearGradient(e2.x, e2.y, e3.x, e3.y, e4.m67320b(), e4.m67322a(), Shader.TileMode.CLAMP);
        this.f4639d.put(e, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: d */
    private RadialGradient m67717d() {
        float f;
        float f2;
        long e = m67716e();
        RadialGradient radialGradient = this.f4640e.get(e);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF e2 = this.f4649n.mo67662e();
        PointF e3 = this.f4650o.mo67662e();
        C2580c e4 = this.f4647l.mo67662e();
        int[] b = e4.m67320b();
        float[] a = e4.m67322a();
        RadialGradient radialGradient2 = new RadialGradient(e2.x, e2.y, (float) Math.hypot(e3.x - f, e3.y - f2), b, a, Shader.TileMode.CLAMP);
        this.f4640e.put(e, radialGradient2);
        return radialGradient2;
    }

    /* renamed from: e */
    private int m67716e() {
        int round = Math.round(this.f4649n.m67694f() * this.f4653r);
        int round2 = Math.round(this.f4650o.m67694f() * this.f4653r);
        int round3 = Math.round(this.f4647l.m67694f() * this.f4653r);
        int i = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        if (t != AbstractC2552i.f4915x) {
            return;
        }
        if (jVar == null) {
            this.f4651p = null;
            return;
        }
        this.f4651p = new C2468p(jVar);
        this.f4651p.m67697a(this);
        this.f4638c.m67233a(this.f4651p);
    }
}
