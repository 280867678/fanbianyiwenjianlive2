package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.C2558m;
import com.airbnb.lottie.model.C2575b;
import com.airbnb.lottie.model.C2576c;
import com.airbnb.lottie.model.C2590d;
import com.airbnb.lottie.model.content.C2587j;
import com.airbnb.lottie.model.p055a.C2570k;
import com.airbnb.lottie.p048a.p049a.C2432c;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2466n;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.airbnb.lottie.model.layer.g */
/* loaded from: classes2.dex */
public class C2603g extends AbstractC2594a {

    /* renamed from: e */
    private final char[] f5120e = new char[1];

    /* renamed from: f */
    private final RectF f5121f = new RectF();

    /* renamed from: g */
    private final Matrix f5122g = new Matrix();

    /* renamed from: h */
    private final Paint f5123h = new Paint(1) { // from class: com.airbnb.lottie.model.layer.g.1
        {
            setStyle(Paint.Style.FILL);
        }
    };

    /* renamed from: i */
    private final Paint f5124i = new Paint(1) { // from class: com.airbnb.lottie.model.layer.g.2
        {
            setStyle(Paint.Style.STROKE);
        }
    };

    /* renamed from: j */
    private final Map<C2590d, List<C2432c>> f5125j = new HashMap();

    /* renamed from: k */
    private final C2466n f5126k;

    /* renamed from: l */
    private final C2537g f5127l;

    /* renamed from: m */
    private final C2535f f5128m;
    @AbstractC0209ag

    /* renamed from: n */
    private AbstractC2452a<Integer, Integer> f5129n;
    @AbstractC0209ag

    /* renamed from: o */
    private AbstractC2452a<Integer, Integer> f5130o;
    @AbstractC0209ag

    /* renamed from: p */
    private AbstractC2452a<Float, Float> f5131p;
    @AbstractC0209ag

    /* renamed from: q */
    private AbstractC2452a<Float, Float> f5132q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2603g(C2537g gVar, Layer layer) {
        super(gVar, layer);
        this.f5127l = gVar;
        this.f5128m = layer.m67259a();
        this.f5126k = layer.m67240s().mo67358a();
        this.f5126k.m67697a(this);
        m67233a(this.f5126k);
        C2570k t = layer.m67239t();
        if (!(t == null || t.f4931a == null)) {
            this.f5129n = t.f4931a.mo67358a();
            this.f5129n.m67697a(this);
            m67233a(this.f5129n);
        }
        if (!(t == null || t.f4932b == null)) {
            this.f5130o = t.f4932b.mo67358a();
            this.f5130o.m67697a(this);
            m67233a(this.f5130o);
        }
        if (!(t == null || t.f4933c == null)) {
            this.f5131p = t.f4933c.mo67358a();
            this.f5131p.m67697a(this);
            m67233a(this.f5131p);
        }
        if (t != null && t.f4934d != null) {
            this.f5132q = t.f4934d.mo67358a();
            this.f5132q.m67697a(this);
            m67233a(this.f5132q);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    void mo67200b(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.f5127l.m67400x()) {
            canvas.setMatrix(matrix);
        }
        C2575b e = this.f5126k.mo67662e();
        C2576c cVar = this.f5128m.m67479j().get(e.f4944b);
        if (cVar == null) {
            canvas.restore();
            return;
        }
        AbstractC2452a<Integer, Integer> aVar = this.f5129n;
        if (aVar != null) {
            this.f5123h.setColor(aVar.mo67662e().intValue());
        } else {
            this.f5123h.setColor(e.f4950h);
        }
        AbstractC2452a<Integer, Integer> aVar2 = this.f5130o;
        if (aVar2 != null) {
            this.f5124i.setColor(aVar2.mo67662e().intValue());
        } else {
            this.f5124i.setColor(e.f4951i);
        }
        int intValue = (this.f5079d.m67674a().mo67662e().intValue() * 255) / 100;
        this.f5123h.setAlpha(intValue);
        this.f5124i.setAlpha(intValue);
        AbstractC2452a<Float, Float> aVar3 = this.f5131p;
        if (aVar3 != null) {
            this.f5124i.setStrokeWidth(aVar3.mo67662e().floatValue());
        } else {
            this.f5124i.setStrokeWidth(e.f4952j * C2520f.m67533a() * C2520f.m67530a(matrix));
        }
        if (this.f5127l.m67400x()) {
            m67206a(e, matrix, cVar, canvas);
        } else {
            m67205a(e, cVar, matrix, canvas);
        }
        canvas.restore();
    }

    /* renamed from: a */
    private void m67206a(C2575b bVar, Matrix matrix, C2576c cVar, Canvas canvas) {
        float f = ((float) bVar.f4945c) / 100.0f;
        float a = C2520f.m67530a(matrix);
        String str = bVar.f4943a;
        for (int i = 0; i < str.length(); i++) {
            C2590d dVar = this.f5128m.m67480i().get(C2590d.m67275a(str.charAt(i), cVar.m67357a(), cVar.m67355c()));
            if (dVar != null) {
                m67203a(dVar, matrix, f, bVar, canvas);
                float c = ((float) dVar.m67273c()) * f * C2520f.m67533a() * a;
                float f2 = bVar.f4947e / 10.0f;
                AbstractC2452a<Float, Float> aVar = this.f5132q;
                if (aVar != null) {
                    f2 += aVar.mo67662e().floatValue();
                }
                canvas.translate(c + (f2 * a), 0.0f);
            }
        }
    }

    /* renamed from: a */
    private void m67205a(C2575b bVar, C2576c cVar, Matrix matrix, Canvas canvas) {
        float a = C2520f.m67530a(matrix);
        Typeface a2 = this.f5127l.m67438a(cVar.m67357a(), cVar.m67355c());
        if (a2 != null) {
            String str = bVar.f4943a;
            C2558m w = this.f5127l.m67401w();
            if (w != null) {
                str = w.m67375b(str);
            }
            this.f5123h.setTypeface(a2);
            Paint paint = this.f5123h;
            double d = bVar.f4945c;
            double a3 = C2520f.m67533a();
            Double.isNaN(a3);
            paint.setTextSize((float) (d * a3));
            this.f5124i.setTypeface(this.f5123h.getTypeface());
            this.f5124i.setTextSize(this.f5123h.getTextSize());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                m67208a(charAt, bVar, canvas);
                char[] cArr = this.f5120e;
                cArr[0] = charAt;
                float measureText = this.f5123h.measureText(cArr, 0, 1);
                float f = bVar.f4947e / 10.0f;
                AbstractC2452a<Float, Float> aVar = this.f5132q;
                if (aVar != null) {
                    f += aVar.mo67662e().floatValue();
                }
                canvas.translate(measureText + (f * a), 0.0f);
            }
        }
    }

    /* renamed from: a */
    private void m67203a(C2590d dVar, Matrix matrix, float f, C2575b bVar, Canvas canvas) {
        List<C2432c> a = m67204a(dVar);
        for (int i = 0; i < a.size(); i++) {
            Path e = a.get(i).mo67704e();
            e.computeBounds(this.f5121f, false);
            this.f5122g.set(matrix);
            this.f5122g.preTranslate(0.0f, ((float) (-bVar.f4949g)) * C2520f.m67533a());
            this.f5122g.preScale(f, f);
            e.transform(this.f5122g);
            if (bVar.f4953k) {
                m67207a(e, this.f5123h, canvas);
                m67207a(e, this.f5124i, canvas);
            } else {
                m67207a(e, this.f5124i, canvas);
                m67207a(e, this.f5123h, canvas);
            }
        }
    }

    /* renamed from: a */
    private void m67207a(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    /* renamed from: a */
    private void m67208a(char c, C2575b bVar, Canvas canvas) {
        this.f5120e[0] = c;
        if (bVar.f4953k) {
            m67201a(this.f5120e, this.f5123h, canvas);
            m67201a(this.f5120e, this.f5124i, canvas);
            return;
        }
        m67201a(this.f5120e, this.f5124i, canvas);
        m67201a(this.f5120e, this.f5123h, canvas);
    }

    /* renamed from: a */
    private void m67201a(char[] cArr, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
            }
        }
    }

    /* renamed from: a */
    private List<C2432c> m67204a(C2590d dVar) {
        if (this.f5125j.containsKey(dVar)) {
            return this.f5125j.get(dVar);
        }
        List<C2587j> a = dVar.m67276a();
        int size = a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new C2432c(this.f5127l, this, a.get(i)));
        }
        this.f5125j.put(dVar, arrayList);
        return arrayList;
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        AbstractC2452a<Float, Float> aVar;
        AbstractC2452a<Float, Float> aVar2;
        AbstractC2452a<Integer, Integer> aVar3;
        AbstractC2452a<Integer, Integer> aVar4;
        super.mo67202a((C2603g) t, (C2532j<C2603g>) jVar);
        if (t == AbstractC2552i.f4892a && (aVar4 = this.f5129n) != null) {
            aVar4.m67696a((C2532j<Integer>) jVar);
        } else if (t == AbstractC2552i.f4893b && (aVar3 = this.f5130o) != null) {
            aVar3.m67696a((C2532j<Integer>) jVar);
        } else if (t == AbstractC2552i.f4902k && (aVar2 = this.f5131p) != null) {
            aVar2.m67696a((C2532j<Float>) jVar);
        } else if (t == AbstractC2552i.f4903l && (aVar = this.f5132q) != null) {
            aVar.m67696a((C2532j<Float>) jVar);
        }
    }
}
