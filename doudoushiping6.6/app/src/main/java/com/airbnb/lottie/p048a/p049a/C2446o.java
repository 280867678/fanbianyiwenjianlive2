package com.airbnb.lottie.p048a.p049a;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2583f;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.o */
/* loaded from: classes2.dex */
public class C2446o implements AbstractC2439j, AbstractC2443m, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private final Path f4687a = new Path();

    /* renamed from: b */
    private final RectF f4688b = new RectF();

    /* renamed from: c */
    private final String f4689c;

    /* renamed from: d */
    private final C2537g f4690d;

    /* renamed from: e */
    private final AbstractC2452a<?, PointF> f4691e;

    /* renamed from: f */
    private final AbstractC2452a<?, PointF> f4692f;

    /* renamed from: g */
    private final AbstractC2452a<?, Float> f4693g;
    @AbstractC0209ag

    /* renamed from: h */
    private C2450s f4694h;

    /* renamed from: i */
    private boolean f4695i;

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
    }

    public C2446o(C2537g gVar, AbstractC2594a aVar, C2583f fVar) {
        this.f4689c = fVar.m67298a();
        this.f4690d = gVar;
        this.f4691e = fVar.m67295d().mo67358a();
        this.f4692f = fVar.m67296c().mo67358a();
        this.f4693g = fVar.m67297b().mo67358a();
        aVar.m67233a(this.f4691e);
        aVar.m67233a(this.f4692f);
        aVar.m67233a(this.f4693g);
        this.f4691e.m67697a(this);
        this.f4692f.m67697a(this);
        this.f4693g.m67697a(this);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4689c;
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        m67707c();
    }

    /* renamed from: c */
    private void m67707c() {
        this.f4695i = false;
        this.f4690d.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list.size(); i++) {
            AbstractC2431b bVar = list.get(i);
            if (bVar instanceof C2450s) {
                C2450s sVar = (C2450s) bVar;
                if (sVar.m67702c() == ShapeTrimPath.Type.Simultaneously) {
                    this.f4694h = sVar;
                    this.f4694h.m67703a(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        if (this.f4695i) {
            return this.f4687a;
        }
        this.f4687a.reset();
        PointF e = this.f4692f.mo67662e();
        float f = e.x / 2.0f;
        float f2 = e.y / 2.0f;
        AbstractC2452a<?, Float> aVar = this.f4693g;
        float floatValue = aVar == null ? 0.0f : aVar.mo67662e().floatValue();
        float min = Math.min(f, f2);
        if (floatValue > min) {
            floatValue = min;
        }
        PointF e2 = this.f4691e.mo67662e();
        this.f4687a.moveTo(e2.x + f, (e2.y - f2) + floatValue);
        this.f4687a.lineTo(e2.x + f, (e2.y + f2) - floatValue);
        if (floatValue > 0.0f) {
            float f3 = floatValue * 2.0f;
            this.f4688b.set((e2.x + f) - f3, (e2.y + f2) - f3, e2.x + f, e2.y + f2);
            this.f4687a.arcTo(this.f4688b, 0.0f, 90.0f, false);
        }
        this.f4687a.lineTo((e2.x - f) + floatValue, e2.y + f2);
        if (floatValue > 0.0f) {
            float f4 = floatValue * 2.0f;
            this.f4688b.set(e2.x - f, (e2.y + f2) - f4, (e2.x - f) + f4, e2.y + f2);
            this.f4687a.arcTo(this.f4688b, 90.0f, 90.0f, false);
        }
        this.f4687a.lineTo(e2.x - f, (e2.y - f2) + floatValue);
        if (floatValue > 0.0f) {
            float f5 = floatValue * 2.0f;
            this.f4688b.set(e2.x - f, e2.y - f2, (e2.x - f) + f5, (e2.y - f2) + f5);
            this.f4687a.arcTo(this.f4688b, 180.0f, 90.0f, false);
        }
        this.f4687a.lineTo((e2.x + f) - floatValue, e2.y - f2);
        if (floatValue > 0.0f) {
            float f6 = floatValue * 2.0f;
            this.f4688b.set((e2.x + f) - f6, e2.y - f2, e2.x + f, (e2.y - f2) + f6);
            this.f4687a.arcTo(this.f4688b, 270.0f, 90.0f, false);
        }
        this.f4687a.close();
        C2520f.m67528a(this.f4687a, this.f4694h);
        this.f4695i = true;
        return this.f4687a;
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }
}
