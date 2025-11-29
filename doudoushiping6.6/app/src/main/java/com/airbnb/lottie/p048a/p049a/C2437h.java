package com.airbnb.lottie.p048a.p049a;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.p019v4.util.LongSparseArray;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.content.C2580c;
import com.airbnb.lottie.model.content.C2582e;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;

/* renamed from: com.airbnb.lottie.a.a.h */
/* loaded from: classes2.dex */
public class C2437h extends AbstractC2428a {

    /* renamed from: b */
    private static final int f4654b = 32;

    /* renamed from: c */
    private final String f4655c;

    /* renamed from: d */
    private final LongSparseArray<LinearGradient> f4656d = new LongSparseArray<>();

    /* renamed from: e */
    private final LongSparseArray<RadialGradient> f4657e = new LongSparseArray<>();

    /* renamed from: f */
    private final RectF f4658f = new RectF();

    /* renamed from: g */
    private final GradientType f4659g;

    /* renamed from: h */
    private final int f4660h;

    /* renamed from: i */
    private final AbstractC2452a<C2580c, C2580c> f4661i;

    /* renamed from: j */
    private final AbstractC2452a<PointF, PointF> f4662j;

    /* renamed from: k */
    private final AbstractC2452a<PointF, PointF> f4663k;

    public C2437h(C2537g gVar, AbstractC2594a aVar, C2582e eVar) {
        super(gVar, aVar, eVar.m67302h().toPaintCap(), eVar.m67301i().toPaintJoin(), eVar.m67306d(), eVar.m67303g(), eVar.m67300j(), eVar.m67299k());
        this.f4655c = eVar.m67309a();
        this.f4659g = eVar.m67308b();
        this.f4660h = (int) (gVar.m67398z().m67485d() / 32.0f);
        this.f4661i = eVar.m67307c().mo67358a();
        this.f4661i.m67697a(this);
        aVar.m67233a(this.f4661i);
        this.f4662j = eVar.m67305e().mo67358a();
        this.f4662j.m67697a(this);
        aVar.m67233a(this.f4662j);
        this.f4663k = eVar.m67304f().mo67358a();
        this.f4663k.m67697a(this);
        aVar.m67233a(this.f4663k);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2428a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        mo67209a(this.f4658f, matrix);
        if (this.f4659g == GradientType.Linear) {
            this.f4594a.setShader(m67715c());
        } else {
            this.f4594a.setShader(m67714d());
        }
        super.mo67235a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4655c;
    }

    /* renamed from: c */
    private LinearGradient m67715c() {
        long e = m67713e();
        LinearGradient linearGradient = this.f4656d.get(e);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF e2 = this.f4662j.mo67662e();
        PointF e3 = this.f4663k.mo67662e();
        C2580c e4 = this.f4661i.mo67662e();
        LinearGradient linearGradient2 = new LinearGradient((int) (this.f4658f.left + (this.f4658f.width() / 2.0f) + e2.x), (int) (this.f4658f.top + (this.f4658f.height() / 2.0f) + e2.y), (int) (this.f4658f.left + (this.f4658f.width() / 2.0f) + e3.x), (int) (this.f4658f.top + (this.f4658f.height() / 2.0f) + e3.y), e4.m67320b(), e4.m67322a(), Shader.TileMode.CLAMP);
        this.f4656d.put(e, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: d */
    private RadialGradient m67714d() {
        int width;
        int height;
        long e = m67713e();
        RadialGradient radialGradient = this.f4657e.get(e);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF e2 = this.f4662j.mo67662e();
        PointF e3 = this.f4663k.mo67662e();
        C2580c e4 = this.f4661i.mo67662e();
        int[] b = e4.m67320b();
        float[] a = e4.m67322a();
        RadialGradient radialGradient2 = new RadialGradient((int) (this.f4658f.left + (this.f4658f.width() / 2.0f) + e2.x), (int) (this.f4658f.top + (this.f4658f.height() / 2.0f) + e2.y), (float) Math.hypot(((int) ((this.f4658f.left + (this.f4658f.width() / 2.0f)) + e3.x)) - width, ((int) ((this.f4658f.top + (this.f4658f.height() / 2.0f)) + e3.y)) - height), b, a, Shader.TileMode.CLAMP);
        this.f4657e.put(e, radialGradient2);
        return radialGradient2;
    }

    /* renamed from: e */
    private int m67713e() {
        int round = Math.round(this.f4662j.m67694f() * this.f4660h);
        int round2 = Math.round(this.f4663k.m67694f() * this.f4660h);
        int round3 = Math.round(this.f4661i.m67694f() * this.f4660h);
        int i = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }
}
