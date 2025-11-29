package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.AbstractC2592f;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.AbstractC2579b;
import com.airbnb.lottie.model.content.C2587j;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2571l;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2467o;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.c */
/* loaded from: classes2.dex */
public class C2432c implements AbstractC2433d, AbstractC2443m, AbstractC2452a.AbstractC2453a, AbstractC2592f {

    /* renamed from: a */
    private final Matrix f4610a;

    /* renamed from: b */
    private final Path f4611b;

    /* renamed from: c */
    private final RectF f4612c;

    /* renamed from: d */
    private final String f4613d;

    /* renamed from: e */
    private final List<AbstractC2431b> f4614e;

    /* renamed from: f */
    private final C2537g f4615f;
    @AbstractC0209ag

    /* renamed from: g */
    private List<AbstractC2443m> f4616g;
    @AbstractC0209ag

    /* renamed from: h */
    private C2467o f4617h;

    /* renamed from: a */
    private static List<AbstractC2431b> m67723a(C2537g gVar, AbstractC2594a aVar, List<AbstractC2579b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            AbstractC2431b a = list.get(i).mo67278a(gVar, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    @AbstractC0209ag
    /* renamed from: a */
    static C2571l m67722a(List<AbstractC2579b> list) {
        for (int i = 0; i < list.size(); i++) {
            AbstractC2579b bVar = list.get(i);
            if (bVar instanceof C2571l) {
                return (C2571l) bVar;
            }
        }
        return null;
    }

    public C2432c(C2537g gVar, AbstractC2594a aVar, C2587j jVar) {
        this(gVar, aVar, jVar.m67281a(), m67723a(gVar, aVar, jVar.m67280b()), m67722a(jVar.m67280b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2432c(C2537g gVar, AbstractC2594a aVar, String str, List<AbstractC2431b> list, @AbstractC0209ag C2571l lVar) {
        this.f4610a = new Matrix();
        this.f4611b = new Path();
        this.f4612c = new RectF();
        this.f4613d = str;
        this.f4615f = gVar;
        this.f4614e = list;
        if (lVar != null) {
            this.f4617h = lVar.m67359h();
            this.f4617h.m67671a(aVar);
            this.f4617h.m67672a(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = list.get(size);
            if (bVar instanceof AbstractC2438i) {
                arrayList.add((AbstractC2438i) bVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((AbstractC2438i) arrayList.get(size2)).mo67706a(list.listIterator(list.size()));
        }
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        this.f4615f.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4613d;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f4614e.size());
        arrayList.addAll(list);
        for (int size = this.f4614e.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = this.f4614e.get(size);
            bVar.mo67228a(arrayList, this.f4614e.subList(0, size));
            arrayList.add(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<AbstractC2443m> m67721c() {
        if (this.f4616g == null) {
            this.f4616g = new ArrayList();
            for (int i = 0; i < this.f4614e.size(); i++) {
                AbstractC2431b bVar = this.f4614e.get(i);
                if (bVar instanceof AbstractC2443m) {
                    this.f4616g.add((AbstractC2443m) bVar);
                }
            }
        }
        return this.f4616g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Matrix m67720d() {
        C2467o oVar = this.f4617h;
        if (oVar != null) {
            return oVar.m67666d();
        }
        this.f4610a.reset();
        return this.f4610a;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        this.f4610a.reset();
        C2467o oVar = this.f4617h;
        if (oVar != null) {
            this.f4610a.set(oVar.m67666d());
        }
        this.f4611b.reset();
        for (int size = this.f4614e.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = this.f4614e.get(size);
            if (bVar instanceof AbstractC2443m) {
                this.f4611b.addPath(((AbstractC2443m) bVar).mo67704e(), this.f4610a);
            }
        }
        return this.f4611b;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        this.f4610a.set(matrix);
        C2467o oVar = this.f4617h;
        if (oVar != null) {
            this.f4610a.preConcat(oVar.m67666d());
            i = (int) ((((this.f4617h.m67674a().mo67662e().intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        for (int size = this.f4614e.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = this.f4614e.get(size);
            if (bVar instanceof AbstractC2433d) {
                ((AbstractC2433d) bVar).mo67235a(canvas, this.f4610a, i);
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        this.f4610a.set(matrix);
        C2467o oVar = this.f4617h;
        if (oVar != null) {
            this.f4610a.preConcat(oVar.m67666d());
        }
        this.f4612c.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f4614e.size() - 1; size >= 0; size--) {
            AbstractC2431b bVar = this.f4614e.get(size);
            if (bVar instanceof AbstractC2433d) {
                ((AbstractC2433d) bVar).mo67209a(this.f4612c, this.f4610a);
                if (rectF.isEmpty()) {
                    rectF.set(this.f4612c);
                } else {
                    rectF.set(Math.min(rectF.left, this.f4612c.left), Math.min(rectF.top, this.f4612c.top), Math.max(rectF.right, this.f4612c.right), Math.max(rectF.bottom, this.f4612c.bottom));
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        if (eVar.m67268a(mo67226b(), i)) {
            if (!"__container".equals(mo67226b())) {
                eVar2 = eVar2.m67269a(mo67226b());
                if (eVar.m67263c(mo67226b(), i)) {
                    list.add(eVar2.m67270a(this));
                }
            }
            if (eVar.m67262d(mo67226b(), i)) {
                int b = i + eVar.m67265b(mo67226b(), i);
                for (int i2 = 0; i2 < this.f4614e.size(); i2++) {
                    AbstractC2431b bVar = this.f4614e.get(i2);
                    if (bVar instanceof AbstractC2592f) {
                        ((AbstractC2592f) bVar).mo67232a(eVar, b, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        C2467o oVar = this.f4617h;
        if (oVar != null) {
            oVar.m67670a(t, jVar);
        }
    }
}
