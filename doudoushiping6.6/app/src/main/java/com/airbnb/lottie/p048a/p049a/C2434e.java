package com.airbnb.lottie.p048a.p049a;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2578a;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.e */
/* loaded from: classes2.dex */
public class C2434e implements AbstractC2439j, AbstractC2443m, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private static final float f4618a = 0.55228f;

    /* renamed from: b */
    private final Path f4619b = new Path();

    /* renamed from: c */
    private final String f4620c;

    /* renamed from: d */
    private final C2537g f4621d;

    /* renamed from: e */
    private final AbstractC2452a<?, PointF> f4622e;

    /* renamed from: f */
    private final AbstractC2452a<?, PointF> f4623f;

    /* renamed from: g */
    private final C2578a f4624g;
    @AbstractC0209ag

    /* renamed from: h */
    private C2450s f4625h;

    /* renamed from: i */
    private boolean f4626i;

    public C2434e(C2537g gVar, AbstractC2594a aVar, C2578a aVar2) {
        this.f4620c = aVar2.m67326a();
        this.f4621d = gVar;
        this.f4622e = aVar2.m67324c().mo67358a();
        this.f4623f = aVar2.m67325b().mo67358a();
        this.f4624g = aVar2;
        aVar.m67233a(this.f4622e);
        aVar.m67233a(this.f4623f);
        this.f4622e.m67697a(this);
        this.f4623f.m67697a(this);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        m67719c();
    }

    /* renamed from: c */
    private void m67719c() {
        this.f4626i = false;
        this.f4621d.invalidateSelf();
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < list.size(); i++) {
            AbstractC2431b bVar = list.get(i);
            if (bVar instanceof C2450s) {
                C2450s sVar = (C2450s) bVar;
                if (sVar.m67702c() == ShapeTrimPath.Type.Simultaneously) {
                    this.f4625h = sVar;
                    this.f4625h.m67703a(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4620c;
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        if (this.f4626i) {
            return this.f4619b;
        }
        this.f4619b.reset();
        PointF e = this.f4622e.mo67662e();
        float f = e.x / 2.0f;
        float f2 = e.y / 2.0f;
        float f3 = f * f4618a;
        float f4 = f4618a * f2;
        this.f4619b.reset();
        if (this.f4624g.m67323d()) {
            float f5 = -f2;
            this.f4619b.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.f4619b.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.f4619b.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.f4619b.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.f4619b.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.f4619b.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.f4619b.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.f4619b.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.f4619b.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.f4619b.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF e2 = this.f4623f.mo67662e();
        this.f4619b.offset(e2.x, e2.y);
        this.f4619b.close();
        C2520f.m67528a(this.f4619b, this.f4625h);
        this.f4626i = true;
        return this.f4619b;
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        C2519e.m67537a(eVar, i, list, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        if (t == AbstractC2552i.f4898g) {
            this.f4622e.m67696a((C2532j<PointF>) jVar);
        } else if (t == AbstractC2552i.f4899h) {
            this.f4623f.m67696a((C2532j<PointF>) jVar);
        }
    }
}
