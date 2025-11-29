package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0243q;
import android.support.p019v4.util.LongSparseArray;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.layer.b */
/* loaded from: classes2.dex */
public class C2597b extends AbstractC2594a {
    @AbstractC0209ag

    /* renamed from: e */
    private AbstractC2452a<Float, Float> f5102e;

    /* renamed from: f */
    private final List<AbstractC2594a> f5103f = new ArrayList();

    /* renamed from: g */
    private final RectF f5104g = new RectF();

    /* renamed from: h */
    private final RectF f5105h = new RectF();
    @AbstractC0209ag

    /* renamed from: i */
    private Boolean f5106i;
    @AbstractC0209ag

    /* renamed from: j */
    private Boolean f5107j;

    public C2597b(C2537g gVar, Layer layer, List<Layer> list, C2535f fVar) {
        super(gVar, layer);
        int i;
        AbstractC2594a aVar;
        C2561b u = layer.m67238u();
        if (u != null) {
            this.f5102e = u.mo67358a();
            m67233a(this.f5102e);
            this.f5102e.m67697a(this);
        } else {
            this.f5102e = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(fVar.m67481h().size());
        int size = list.size() - 1;
        AbstractC2594a aVar2 = null;
        while (true) {
            if (size >= 0) {
                Layer layer2 = list.get(size);
                AbstractC2594a a = AbstractC2594a.m67231a(layer2, gVar, fVar);
                if (a != null) {
                    longSparseArray.put(a.m67222c().m67254e(), a);
                    if (aVar2 != null) {
                        aVar2.m67230a(a);
                        aVar2 = null;
                    } else {
                        this.f5103f.add(0, a);
                        int i2 = C25981.f5108a[layer2.m67247l().ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            aVar2 = a;
                        }
                    }
                }
                size--;
            }
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            AbstractC2594a aVar3 = (AbstractC2594a) longSparseArray.get(longSparseArray.keyAt(i));
            if (!(aVar3 == null || (aVar = (AbstractC2594a) longSparseArray.get(aVar3.m67222c().m67246m())) == null)) {
                aVar3.m67223b(aVar);
            }
        }
    }

    /* renamed from: com.airbnb.lottie.model.layer.b$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C25981 {

        /* renamed from: a */
        static final /* synthetic */ int[] f5108a = new int[Layer.MatteType.values().length];

        static {
            try {
                f5108a[Layer.MatteType.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5108a[Layer.MatteType.Invert.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    void mo67200b(Canvas canvas, Matrix matrix, int i) {
        C2522e.m67523b("CompositionLayer#draw");
        canvas.save();
        this.f5105h.set(0.0f, 0.0f, this.f5078c.m67251h(), this.f5078c.m67250i());
        matrix.mapRect(this.f5105h);
        for (int size = this.f5103f.size() - 1; size >= 0; size--) {
            if (!this.f5105h.isEmpty() ? canvas.clipRect(this.f5105h) : true) {
                this.f5103f.get(size).mo67235a(canvas, matrix, i);
            }
        }
        canvas.restore();
        C2522e.m67522c("CompositionLayer#draw");
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        super.mo67209a(rectF, matrix);
        this.f5104g.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f5103f.size() - 1; size >= 0; size--) {
            this.f5103f.get(size).mo67209a(this.f5104g, this.f5076a);
            if (rectF.isEmpty()) {
                rectF.set(this.f5104g);
            } else {
                rectF.set(Math.min(rectF.left, this.f5104g.left), Math.min(rectF.top, this.f5104g.top), Math.max(rectF.right, this.f5104g.right), Math.max(rectF.bottom, this.f5104g.bottom));
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: a */
    public void mo67214a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        super.mo67214a(f);
        if (this.f5102e != null) {
            f = (this.f5102e.mo67662e().floatValue() * 1000.0f) / this.f5077b.m67398z().m67485d();
        }
        if (this.f5078c.m67257b() != 0.0f) {
            f /= this.f5078c.m67257b();
        }
        float c = f - this.f5078c.m67256c();
        for (int size = this.f5103f.size() - 1; size >= 0; size--) {
            this.f5103f.get(size).mo67214a(c);
        }
    }

    /* renamed from: f */
    public boolean m67213f() {
        if (this.f5107j == null) {
            for (int size = this.f5103f.size() - 1; size >= 0; size--) {
                AbstractC2594a aVar = this.f5103f.get(size);
                if (aVar instanceof C2601e) {
                    if (aVar.m67219e()) {
                        this.f5107j = true;
                        return true;
                    }
                } else if ((aVar instanceof C2597b) && ((C2597b) aVar).m67213f()) {
                    this.f5107j = true;
                    return true;
                }
            }
            this.f5107j = false;
        }
        return this.f5107j.booleanValue();
    }

    /* renamed from: g */
    public boolean m67212g() {
        if (this.f5106i == null) {
            if (m67220d()) {
                this.f5106i = true;
                return true;
            }
            for (int size = this.f5103f.size() - 1; size >= 0; size--) {
                if (this.f5103f.get(size).m67220d()) {
                    this.f5106i = true;
                    return true;
                }
            }
            this.f5106i = false;
        }
        return this.f5106i.booleanValue();
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    protected void mo67210b(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        for (int i2 = 0; i2 < this.f5103f.size(); i2++) {
            this.f5103f.get(i2).mo67232a(eVar, i, list, eVar2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        super.mo67202a((C2597b) t, (C2532j<C2597b>) jVar);
        if (t != AbstractC2552i.f4914w) {
            return;
        }
        if (jVar == null) {
            this.f5102e = null;
            return;
        }
        this.f5102e = new C2468p(jVar);
        m67233a(this.f5102e);
    }
}
