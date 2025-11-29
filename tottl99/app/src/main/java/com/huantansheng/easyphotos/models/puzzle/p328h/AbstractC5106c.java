package com.huantansheng.easyphotos.models.puzzle.p328h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5087a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5091d;
import com.huantansheng.easyphotos.models.puzzle.p328h.C5103a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.c */
/* loaded from: classes.dex */
public abstract class AbstractC5106c implements AbstractC5091d {

    /* renamed from: a */
    private RectF f19935a;

    /* renamed from: b */
    private C5103a f19936b;

    /* renamed from: f */
    private float f19940f;

    /* renamed from: g */
    private float f19941g;

    /* renamed from: h */
    private int f19942h;

    /* renamed from: c */
    private List<C5103a> f19937c = new ArrayList();

    /* renamed from: d */
    private List<AbstractC5088b> f19938d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5088b> f19939e = new ArrayList(4);

    /* renamed from: i */
    private Comparator<C5103a> f19943i = new C5103a.C5104a();

    /* renamed from: j */
    private ArrayList<AbstractC5091d.C5092a> f19944j = new ArrayList<>();

    /* renamed from: m */
    private List<C5103a> m23026m(C5103a c5103a, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        this.f19937c.remove(c5103a);
        C5105b m23048a = C5107d.m23048a(c5103a, enumC5089a, f);
        this.f19938d.add(m23048a);
        List<C5103a> m23050c = C5107d.m23050c(c5103a, m23048a);
        this.f19937c.addAll(m23050c);
        m23028t();
        m23027s();
        return m23050c;
    }

    /* renamed from: s */
    private void m23027s() {
        Collections.sort(this.f19937c, this.f19943i);
    }

    /* renamed from: t */
    private void m23028t() {
        for (int i = 0; i < this.f19938d.size(); i++) {
            AbstractC5088b abstractC5088b = this.f19938d.get(i);
            m23030v(abstractC5088b);
            m23029u(abstractC5088b);
        }
    }

    /* renamed from: u */
    private void m23029u(AbstractC5088b abstractC5088b) {
        for (int i = 0; i < this.f19938d.size(); i++) {
            AbstractC5088b abstractC5088b2 = this.f19938d.get(i);
            if (abstractC5088b2 != abstractC5088b && abstractC5088b2.mo18565k() == abstractC5088b.mo18565k() && (abstractC5088b2.mo18565k() != AbstractC5088b.EnumC5089a.HORIZONTAL ? !(abstractC5088b2.mo18559e() <= abstractC5088b.mo18568n() || abstractC5088b.mo18559e() <= abstractC5088b2.mo18568n() || abstractC5088b2.mo18570p() <= abstractC5088b.mo18557c().mo18562h() || abstractC5088b2.mo18562h() >= abstractC5088b.mo18570p()) : !(abstractC5088b2.mo18562h() <= abstractC5088b.mo18570p() || abstractC5088b.mo18562h() <= abstractC5088b2.mo18570p() || abstractC5088b2.mo18568n() <= abstractC5088b.mo18557c().mo18559e() || abstractC5088b2.mo18559e() >= abstractC5088b.mo18568n()))) {
                abstractC5088b.mo18564j(abstractC5088b2);
            }
        }
    }

    /* renamed from: v */
    private void m23030v(AbstractC5088b abstractC5088b) {
        for (int i = 0; i < this.f19938d.size(); i++) {
            AbstractC5088b abstractC5088b2 = this.f19938d.get(i);
            if (abstractC5088b2 != abstractC5088b && abstractC5088b2.mo18565k() == abstractC5088b.mo18565k() && (abstractC5088b2.mo18565k() != AbstractC5088b.EnumC5089a.HORIZONTAL ? !(abstractC5088b2.mo18559e() <= abstractC5088b.mo18568n() || abstractC5088b.mo18559e() <= abstractC5088b2.mo18568n() || abstractC5088b2.mo18562h() >= abstractC5088b.mo18567m().mo18570p() || abstractC5088b2.mo18570p() <= abstractC5088b.mo18562h()) : !(abstractC5088b2.mo18562h() <= abstractC5088b.mo18570p() || abstractC5088b.mo18562h() <= abstractC5088b2.mo18570p() || abstractC5088b2.mo18559e() >= abstractC5088b.mo18567m().mo18568n() || abstractC5088b2.mo18568n() <= abstractC5088b.mo18559e()))) {
                abstractC5088b.mo18555a(abstractC5088b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: a */
    public void mo18572a(float f) {
        this.f19941g = f;
        for (C5103a c5103a : this.f19937c) {
            c5103a.mo18540a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: b */
    public void mo18573b(float f) {
        this.f19940f = f;
        for (C5103a c5103a : this.f19937c) {
            c5103a.mo18541b(f);
        }
        PointF mo18563i = this.f19936b.f19913a.mo18563i();
        RectF rectF = this.f19935a;
        mo18563i.set(rectF.left + f, rectF.top + f);
        PointF mo18566l = this.f19936b.f19913a.mo18566l();
        RectF rectF2 = this.f19935a;
        mo18566l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo18563i2 = this.f19936b.f19915c.mo18563i();
        RectF rectF3 = this.f19935a;
        mo18563i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo18566l2 = this.f19936b.f19915c.mo18566l();
        RectF rectF4 = this.f19935a;
        mo18566l2.set(rectF4.right - f, rectF4.bottom - f);
        mo18581j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: c */
    public List<AbstractC5088b> mo18574c() {
        return this.f19938d;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: d */
    public void mo18575d(RectF rectF) {
        reset();
        this.f19935a = rectF;
        PointF pointF = new PointF(rectF.left, rectF.top);
        PointF pointF2 = new PointF(rectF.right, rectF.top);
        PointF pointF3 = new PointF(rectF.left, rectF.bottom);
        PointF pointF4 = new PointF(rectF.right, rectF.bottom);
        C5105b c5105b = new C5105b(pointF, pointF3);
        C5105b c5105b2 = new C5105b(pointF, pointF2);
        C5105b c5105b3 = new C5105b(pointF2, pointF4);
        C5105b c5105b4 = new C5105b(pointF3, pointF4);
        this.f19939e.clear();
        this.f19939e.add(c5105b);
        this.f19939e.add(c5105b2);
        this.f19939e.add(c5105b3);
        this.f19939e.add(c5105b4);
        C5103a c5103a = new C5103a();
        this.f19936b = c5103a;
        c5103a.f19913a = c5105b;
        c5103a.f19914b = c5105b2;
        c5103a.f19915c = c5105b3;
        c5103a.f19916d = c5105b4;
        this.f19937c.clear();
        this.f19937c.add(this.f19936b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: e */
    public List<AbstractC5088b> mo18576e() {
        return this.f19939e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: g */
    public void mo18578g(int i) {
        this.f19942h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: h */
    public AbstractC5087a mo18579h(int i) {
        return this.f19937c.get(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: i */
    public int mo18580i() {
        return this.f19937c.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: j */
    public void mo18581j() {
        for (AbstractC5088b abstractC5088b : this.f19938d) {
            abstractC5088b.mo18561g(mo18645w(), mo18644r());
        }
    }

    /* renamed from: k */
    public void mo18638k(int i, float f) {
        mo18639l(i, f, f);
    }

    /* renamed from: l */
    public void mo18639l(int i, float f, float f2) {
        C5103a c5103a = this.f19937c.get(i);
        this.f19937c.remove(c5103a);
        C5105b m23048a = C5107d.m23048a(c5103a, AbstractC5088b.EnumC5089a.HORIZONTAL, f);
        C5105b m23048a2 = C5107d.m23048a(c5103a, AbstractC5088b.EnumC5089a.VERTICAL, f2);
        this.f19938d.add(m23048a);
        this.f19938d.add(m23048a2);
        this.f19937c.addAll(C5107d.m23051d(c5103a, m23048a, m23048a2));
        m23028t();
        m23027s();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 1;
        c5092a.f19832c = i;
        this.f19944j.add(c5092a);
    }

    /* renamed from: n */
    public void mo18640n(int i, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        m23026m(this.f19937c.get(i), enumC5089a, f);
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        int i2 = 0;
        c5092a.f19830a = 0;
        if (enumC5089a != AbstractC5088b.EnumC5089a.HORIZONTAL) {
            i2 = 1;
        }
        c5092a.f19831b = i2;
        c5092a.f19832c = i;
        this.f19944j.add(c5092a);
    }

    /* renamed from: o */
    public void mo18641o(int i, int i2, int i3) {
        C5103a c5103a = this.f19937c.get(i);
        this.f19937c.remove(c5103a);
        Pair<List<C5105b>, List<C5103a>> m23049b = C5107d.m23049b(c5103a, i2, i3);
        this.f19938d.addAll((List) m23049b.first);
        this.f19937c.addAll((List) m23049b.second);
        m23028t();
        m23027s();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 2;
        c5092a.f19832c = i;
        c5092a.f19834e = i2;
        c5092a.f19835f = i3;
        this.f19944j.add(c5092a);
    }

    /* renamed from: p */
    public void mo18642p(int i, int i2, AbstractC5088b.EnumC5089a enumC5089a) {
        int i3;
        C5103a c5103a = this.f19937c.get(i);
        int i4 = i2;
        while (true) {
            i3 = 0;
            if (i4 <= 1) {
                break;
            }
            c5103a = m23026m(c5103a, enumC5089a, (i4 - 1) / i4).get(0);
            i4--;
        }
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 3;
        c5092a.f19833d = i2;
        c5092a.f19832c = i;
        if (enumC5089a != AbstractC5088b.EnumC5089a.HORIZONTAL) {
            i3 = 1;
        }
        c5092a.f19831b = i3;
        this.f19944j.add(c5092a);
    }

    /* renamed from: q */
    public void mo18643q(int i) {
        C5103a c5103a = this.f19937c.get(i);
        this.f19937c.remove(c5103a);
        Pair<List<C5105b>, List<C5103a>> m23052e = C5107d.m23052e(c5103a);
        this.f19938d.addAll((Collection) m23052e.first);
        this.f19937c.addAll((Collection) m23052e.second);
        m23028t();
        m23027s();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 4;
        c5092a.f19832c = i;
        this.f19944j.add(c5092a);
    }

    /* renamed from: r */
    public float mo18644r() {
        C5103a c5103a = this.f19936b;
        if (c5103a == null) {
            return 0.0f;
        }
        return c5103a.mo18629p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    public void reset() {
        this.f19938d.clear();
        this.f19937c.clear();
        this.f19937c.add(this.f19936b);
        this.f19944j.clear();
    }

    /* renamed from: w */
    public float mo18645w() {
        C5103a c5103a = this.f19936b;
        if (c5103a == null) {
            return 0.0f;
        }
        return c5103a.mo18631r();
    }
}
