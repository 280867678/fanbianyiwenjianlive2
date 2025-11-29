package com.huantansheng.easyphotos.models.puzzle.p332h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5185a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5189d;
import com.huantansheng.easyphotos.models.puzzle.p332h.C5201a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.c */
/* loaded from: classes.dex */
public abstract class AbstractC5204c implements AbstractC5189d {

    /* renamed from: a */
    private RectF f20121a;

    /* renamed from: b */
    private C5201a f20122b;

    /* renamed from: f */
    private float f20126f;

    /* renamed from: g */
    private float f20127g;

    /* renamed from: h */
    private int f20128h;

    /* renamed from: c */
    private List<C5201a> f20123c = new ArrayList();

    /* renamed from: d */
    private List<AbstractC5186b> f20124d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5186b> f20125e = new ArrayList(4);

    /* renamed from: i */
    private Comparator<C5201a> f20129i = new C5201a.C5202a();

    /* renamed from: j */
    private ArrayList<AbstractC5189d.C5190a> f20130j = new ArrayList<>();

    /* renamed from: m */
    private List<C5201a> m9066m(C5201a c5201a, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        this.f20123c.remove(c5201a);
        C5203b m9055a = C5205d.m9055a(c5201a, enumC5187a, f);
        this.f20124d.add(m9055a);
        List<C5201a> m9053c = C5205d.m9053c(c5201a, m9055a);
        this.f20123c.addAll(m9053c);
        m9059t();
        m9060s();
        return m9053c;
    }

    /* renamed from: s */
    private void m9060s() {
        Collections.sort(this.f20123c, this.f20129i);
    }

    /* renamed from: t */
    private void m9059t() {
        for (int i = 0; i < this.f20124d.size(); i++) {
            AbstractC5186b abstractC5186b = this.f20124d.get(i);
            m9057v(abstractC5186b);
            m9058u(abstractC5186b);
        }
    }

    /* renamed from: u */
    private void m9058u(AbstractC5186b abstractC5186b) {
        for (int i = 0; i < this.f20124d.size(); i++) {
            AbstractC5186b abstractC5186b2 = this.f20124d.get(i);
            if (abstractC5186b2 != abstractC5186b && abstractC5186b2.mo9087k() == abstractC5186b.mo9087k() && (abstractC5186b2.mo9087k() != AbstractC5186b.EnumC5187a.HORIZONTAL ? !(abstractC5186b2.mo9093e() <= abstractC5186b.mo9084n() || abstractC5186b.mo9093e() <= abstractC5186b2.mo9084n() || abstractC5186b2.mo9082p() <= abstractC5186b.mo9095c().mo9090h() || abstractC5186b2.mo9090h() >= abstractC5186b.mo9082p()) : !(abstractC5186b2.mo9090h() <= abstractC5186b.mo9082p() || abstractC5186b.mo9090h() <= abstractC5186b2.mo9082p() || abstractC5186b2.mo9084n() <= abstractC5186b.mo9095c().mo9093e() || abstractC5186b2.mo9093e() >= abstractC5186b.mo9084n()))) {
                abstractC5186b.mo9088j(abstractC5186b2);
            }
        }
    }

    /* renamed from: v */
    private void m9057v(AbstractC5186b abstractC5186b) {
        for (int i = 0; i < this.f20124d.size(); i++) {
            AbstractC5186b abstractC5186b2 = this.f20124d.get(i);
            if (abstractC5186b2 != abstractC5186b && abstractC5186b2.mo9087k() == abstractC5186b.mo9087k() && (abstractC5186b2.mo9087k() != AbstractC5186b.EnumC5187a.HORIZONTAL ? !(abstractC5186b2.mo9093e() <= abstractC5186b.mo9084n() || abstractC5186b.mo9093e() <= abstractC5186b2.mo9084n() || abstractC5186b2.mo9090h() >= abstractC5186b.mo9085m().mo9082p() || abstractC5186b2.mo9082p() <= abstractC5186b.mo9090h()) : !(abstractC5186b2.mo9090h() <= abstractC5186b.mo9082p() || abstractC5186b.mo9090h() <= abstractC5186b2.mo9082p() || abstractC5186b2.mo9093e() >= abstractC5186b.mo9085m().mo9084n() || abstractC5186b2.mo9084n() <= abstractC5186b.mo9093e()))) {
                abstractC5186b.mo9097a(abstractC5186b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: a */
    public void mo9077a(float f) {
        this.f20127g = f;
        for (C5201a c5201a : this.f20123c) {
            c5201a.mo9116a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: b */
    public void mo9076b(float f) {
        this.f20126f = f;
        for (C5201a c5201a : this.f20123c) {
            c5201a.mo9115b(f);
        }
        PointF mo9089i = this.f20122b.f20099a.mo9089i();
        RectF rectF = this.f20121a;
        mo9089i.set(rectF.left + f, rectF.top + f);
        PointF mo9086l = this.f20122b.f20099a.mo9086l();
        RectF rectF2 = this.f20121a;
        mo9086l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo9089i2 = this.f20122b.f20101c.mo9089i();
        RectF rectF3 = this.f20121a;
        mo9089i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo9086l2 = this.f20122b.f20101c.mo9086l();
        RectF rectF4 = this.f20121a;
        mo9086l2.set(rectF4.right - f, rectF4.bottom - f);
        mo9069j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: c */
    public List<AbstractC5186b> mo9075c() {
        return this.f20124d;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: d */
    public void mo9074d(RectF rectF) {
        reset();
        this.f20121a = rectF;
        PointF pointF = new PointF(rectF.left, rectF.top);
        PointF pointF2 = new PointF(rectF.right, rectF.top);
        PointF pointF3 = new PointF(rectF.left, rectF.bottom);
        PointF pointF4 = new PointF(rectF.right, rectF.bottom);
        C5203b c5203b = new C5203b(pointF, pointF3);
        C5203b c5203b2 = new C5203b(pointF, pointF2);
        C5203b c5203b3 = new C5203b(pointF2, pointF4);
        C5203b c5203b4 = new C5203b(pointF3, pointF4);
        this.f20125e.clear();
        this.f20125e.add(c5203b);
        this.f20125e.add(c5203b2);
        this.f20125e.add(c5203b3);
        this.f20125e.add(c5203b4);
        C5201a c5201a = new C5201a();
        this.f20122b = c5201a;
        c5201a.f20099a = c5203b;
        c5201a.f20100b = c5203b2;
        c5201a.f20101c = c5203b3;
        c5201a.f20102d = c5203b4;
        this.f20123c.clear();
        this.f20123c.add(this.f20122b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: e */
    public List<AbstractC5186b> mo9073e() {
        return this.f20125e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: g */
    public void mo9072g(int i) {
        this.f20128h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: h */
    public AbstractC5185a mo9071h(int i) {
        return this.f20123c.get(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: i */
    public int mo9070i() {
        return this.f20123c.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: j */
    public void mo9069j() {
        for (AbstractC5186b abstractC5186b : this.f20124d) {
            abstractC5186b.mo9091g(m9056w(), m9061r());
        }
    }

    /* renamed from: k */
    public void m9068k(int i, float f) {
        m9067l(i, f, f);
    }

    /* renamed from: l */
    public void m9067l(int i, float f, float f2) {
        C5201a c5201a = this.f20123c.get(i);
        this.f20123c.remove(c5201a);
        C5203b m9055a = C5205d.m9055a(c5201a, AbstractC5186b.EnumC5187a.HORIZONTAL, f);
        C5203b m9055a2 = C5205d.m9055a(c5201a, AbstractC5186b.EnumC5187a.VERTICAL, f2);
        this.f20124d.add(m9055a);
        this.f20124d.add(m9055a2);
        this.f20123c.addAll(C5205d.m9052d(c5201a, m9055a, m9055a2));
        m9059t();
        m9060s();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 1;
        c5190a.f20018c = i;
        this.f20130j.add(c5190a);
    }

    /* renamed from: n */
    public void m9065n(int i, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        m9066m(this.f20123c.get(i), enumC5187a, f);
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        int i2 = 0;
        c5190a.f20016a = 0;
        if (enumC5187a != AbstractC5186b.EnumC5187a.HORIZONTAL) {
            i2 = 1;
        }
        c5190a.f20017b = i2;
        c5190a.f20018c = i;
        this.f20130j.add(c5190a);
    }

    /* renamed from: o */
    public void m9064o(int i, int i2, int i3) {
        C5201a c5201a = this.f20123c.get(i);
        this.f20123c.remove(c5201a);
        Pair<List<C5203b>, List<C5201a>> m9054b = C5205d.m9054b(c5201a, i2, i3);
        this.f20124d.addAll((List) m9054b.first);
        this.f20123c.addAll((List) m9054b.second);
        m9059t();
        m9060s();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 2;
        c5190a.f20018c = i;
        c5190a.f20020e = i2;
        c5190a.f20021f = i3;
        this.f20130j.add(c5190a);
    }

    /* renamed from: p */
    public void m9063p(int i, int i2, AbstractC5186b.EnumC5187a enumC5187a) {
        int i3;
        C5201a c5201a = this.f20123c.get(i);
        int i4 = i2;
        while (true) {
            i3 = 0;
            if (i4 <= 1) {
                break;
            }
            c5201a = m9066m(c5201a, enumC5187a, (i4 - 1) / i4).get(0);
            i4--;
        }
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 3;
        c5190a.f20019d = i2;
        c5190a.f20018c = i;
        if (enumC5187a != AbstractC5186b.EnumC5187a.HORIZONTAL) {
            i3 = 1;
        }
        c5190a.f20017b = i3;
        this.f20130j.add(c5190a);
    }

    /* renamed from: q */
    public void m9062q(int i) {
        C5201a c5201a = this.f20123c.get(i);
        this.f20123c.remove(c5201a);
        Pair<List<C5203b>, List<C5201a>> m9051e = C5205d.m9051e(c5201a);
        this.f20124d.addAll((Collection) m9051e.first);
        this.f20123c.addAll((Collection) m9051e.second);
        m9059t();
        m9060s();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 4;
        c5190a.f20018c = i;
        this.f20130j.add(c5190a);
    }

    /* renamed from: r */
    public float m9061r() {
        C5201a c5201a = this.f20122b;
        if (c5201a == null) {
            return 0.0f;
        }
        return c5201a.m9101p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    public void reset() {
        this.f20124d.clear();
        this.f20123c.clear();
        this.f20123c.add(this.f20122b);
        this.f20130j.clear();
    }

    /* renamed from: w */
    public float m9056w() {
        C5201a c5201a = this.f20122b;
        if (c5201a == null) {
            return 0.0f;
        }
        return c5201a.m9099r();
    }
}
