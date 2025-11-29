package com.app.hubert.guide.model;

import android.graphics.RectF;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.view.View;
import android.view.animation.Animation;
import com.app.hubert.guide.model.C3224b;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.p093a.AbstractC3203c;
import com.app.hubert.guide.p093a.AbstractC3204d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.app.hubert.guide.model.a */
/* loaded from: classes2.dex */
public class C3223a {

    /* renamed from: a */
    private List<HighLight> f9649a = new ArrayList();

    /* renamed from: b */
    private boolean f9650b = true;

    /* renamed from: c */
    private int f9651c;

    /* renamed from: d */
    private int f9652d;

    /* renamed from: e */
    private int[] f9653e;

    /* renamed from: f */
    private AbstractC3204d f9654f;

    /* renamed from: g */
    private AbstractC3203c f9655g;

    /* renamed from: h */
    private Animation f9656h;

    /* renamed from: i */
    private Animation f9657i;

    /* renamed from: a */
    public static C3223a m61348a() {
        return new C3223a();
    }

    /* renamed from: a */
    public C3223a m61336a(View view) {
        return m61332a(view, HighLight.Shape.RECTANGLE, 0, 0, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61327a(View view, C3228e eVar) {
        return m61332a(view, HighLight.Shape.RECTANGLE, 0, 0, eVar);
    }

    /* renamed from: a */
    public C3223a m61335a(View view, HighLight.Shape shape) {
        return m61332a(view, shape, 0, 0, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61329a(View view, HighLight.Shape shape, C3228e eVar) {
        return m61332a(view, shape, 0, 0, eVar);
    }

    /* renamed from: a */
    public C3223a m61334a(View view, HighLight.Shape shape, int i) {
        return m61332a(view, shape, 0, i, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61331a(View view, HighLight.Shape shape, int i, C3228e eVar) {
        return m61332a(view, shape, 0, i, eVar);
    }

    /* renamed from: a */
    public C3223a m61332a(View view, HighLight.Shape shape, int i, int i2, @AbstractC0209ag C3228e eVar) {
        C3227d dVar = new C3227d(view, shape, i, i2);
        if (eVar != null) {
            eVar.f9673a = dVar;
            dVar.m61304a(new C3224b.C3225a().m61309a(eVar).m61312a());
        }
        this.f9649a.add(dVar);
        return this;
    }

    /* renamed from: a */
    public C3223a m61345a(RectF rectF) {
        return m61341a(rectF, HighLight.Shape.RECTANGLE, 0, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61337a(RectF rectF, C3228e eVar) {
        return m61341a(rectF, HighLight.Shape.RECTANGLE, 0, eVar);
    }

    /* renamed from: a */
    public C3223a m61344a(RectF rectF, HighLight.Shape shape) {
        return m61341a(rectF, shape, 0, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61339a(RectF rectF, HighLight.Shape shape, C3228e eVar) {
        return m61341a(rectF, shape, 0, eVar);
    }

    /* renamed from: a */
    public C3223a m61343a(RectF rectF, HighLight.Shape shape, int i) {
        return m61341a(rectF, shape, i, (C3228e) null);
    }

    /* renamed from: a */
    public C3223a m61341a(RectF rectF, HighLight.Shape shape, int i, C3228e eVar) {
        C3226c cVar = new C3226c(rectF, shape, i);
        if (eVar != null) {
            eVar.f9673a = cVar;
            cVar.m61307a(new C3224b.C3225a().m61309a(eVar).m61312a());
        }
        this.f9649a.add(cVar);
        return this;
    }

    /* renamed from: a */
    public C3223a m61328a(View view, C3224b bVar) {
        return m61333a(view, HighLight.Shape.RECTANGLE, 0, 0, bVar);
    }

    /* renamed from: a */
    public C3223a m61330a(View view, HighLight.Shape shape, C3224b bVar) {
        return m61333a(view, shape, 0, 0, bVar);
    }

    /* renamed from: a */
    public C3223a m61333a(View view, HighLight.Shape shape, int i, int i2, C3224b bVar) {
        C3227d dVar = new C3227d(view, shape, i, i2);
        if (!(bVar == null || bVar.f9659b == null)) {
            bVar.f9659b.f9673a = dVar;
        }
        dVar.m61304a(bVar);
        this.f9649a.add(dVar);
        return this;
    }

    /* renamed from: a */
    public C3223a m61338a(RectF rectF, C3224b bVar) {
        return m61342a(rectF, HighLight.Shape.RECTANGLE, 0, bVar);
    }

    /* renamed from: a */
    public C3223a m61340a(RectF rectF, HighLight.Shape shape, C3224b bVar) {
        return m61342a(rectF, shape, 0, bVar);
    }

    /* renamed from: a */
    public C3223a m61342a(RectF rectF, HighLight.Shape shape, int i, C3224b bVar) {
        C3226c cVar = new C3226c(rectF, shape, i);
        if (!(bVar == null || bVar.f9659b == null)) {
            bVar.f9659b.f9673a = cVar;
        }
        cVar.m61307a(bVar);
        this.f9649a.add(cVar);
        return this;
    }

    /* renamed from: a */
    public C3223a m61346a(@AbstractC0203aa int i, int... iArr) {
        this.f9652d = i;
        this.f9653e = iArr;
        return this;
    }

    /* renamed from: a */
    public C3223a m61324a(boolean z) {
        this.f9650b = z;
        return this;
    }

    /* renamed from: a */
    public C3223a m61347a(@AbstractC0237k int i) {
        this.f9651c = i;
        return this;
    }

    /* renamed from: a */
    public C3223a m61325a(AbstractC3204d dVar) {
        this.f9654f = dVar;
        return this;
    }

    /* renamed from: a */
    public C3223a m61326a(Animation animation) {
        this.f9656h = animation;
        return this;
    }

    /* renamed from: b */
    public C3223a m61322b(Animation animation) {
        this.f9657i = animation;
        return this;
    }

    /* renamed from: b */
    public boolean m61323b() {
        return this.f9650b;
    }

    /* renamed from: c */
    public boolean m61321c() {
        return this.f9652d == 0 && this.f9649a.size() == 0;
    }

    /* renamed from: d */
    public List<HighLight> m61320d() {
        return this.f9649a;
    }

    /* renamed from: e */
    public int m61319e() {
        return this.f9651c;
    }

    /* renamed from: f */
    public int m61318f() {
        return this.f9652d;
    }

    /* renamed from: g */
    public int[] m61317g() {
        return this.f9653e;
    }

    /* renamed from: h */
    public AbstractC3204d m61316h() {
        return this.f9654f;
    }

    /* renamed from: i */
    public Animation m61315i() {
        return this.f9656h;
    }

    /* renamed from: j */
    public Animation m61314j() {
        return this.f9657i;
    }

    /* renamed from: k */
    public List<C3228e> m61313k() {
        ArrayList arrayList = new ArrayList();
        for (HighLight highLight : this.f9649a) {
            C3224b d = highLight.mo61300d();
            if (!(d == null || d.f9659b == null)) {
                arrayList.add(d.f9659b);
            }
        }
        return arrayList;
    }
}
