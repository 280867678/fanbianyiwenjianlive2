package com.huantansheng.easyphotos.models.puzzle.p331g;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5189d;
import com.huantansheng.easyphotos.models.puzzle.p331g.C5196b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.d */
/* loaded from: classes.dex */
public abstract class AbstractC5199d implements AbstractC5189d {

    /* renamed from: a */
    private RectF f20077a;

    /* renamed from: b */
    private C5196b f20078b;

    /* renamed from: f */
    private float f20082f;

    /* renamed from: g */
    private float f20083g;

    /* renamed from: h */
    private int f20084h;

    /* renamed from: c */
    private List<AbstractC5186b> f20079c = new ArrayList(4);

    /* renamed from: d */
    private List<C5196b> f20080d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5186b> f20081e = new ArrayList();

    /* renamed from: i */
    private Comparator<C5196b> f20085i = new C5196b.C5197a();

    /* renamed from: j */
    private ArrayList<AbstractC5189d.C5190a> f20086j = new ArrayList<>();

    /* renamed from: q */
    private void m9137q() {
        Collections.sort(this.f20080d, this.f20085i);
    }

    /* renamed from: r */
    private void m9136r() {
        for (int i = 0; i < this.f20081e.size(); i++) {
            AbstractC5186b abstractC5186b = this.f20081e.get(i);
            m9134t(abstractC5186b);
            m9135s(abstractC5186b);
        }
    }

    /* renamed from: s */
    private void m9135s(AbstractC5186b abstractC5186b) {
        for (int i = 0; i < this.f20081e.size(); i++) {
            AbstractC5186b abstractC5186b2 = this.f20081e.get(i);
            if (abstractC5186b2.mo9087k() == abstractC5186b.mo9087k() && abstractC5186b2.mo9094d() == abstractC5186b.mo9094d() && abstractC5186b2.mo9081q() == abstractC5186b.mo9081q() && (abstractC5186b2.mo9087k() != AbstractC5186b.EnumC5187a.HORIZONTAL ? !(abstractC5186b2.mo9082p() <= abstractC5186b.mo9095c().mo9090h() || abstractC5186b2.mo9090h() >= abstractC5186b.mo9082p()) : !(abstractC5186b2.mo9084n() <= abstractC5186b.mo9095c().mo9093e() || abstractC5186b2.mo9093e() >= abstractC5186b.mo9084n()))) {
                abstractC5186b.mo9088j(abstractC5186b2);
            }
        }
    }

    /* renamed from: t */
    private void m9134t(AbstractC5186b abstractC5186b) {
        for (int i = 0; i < this.f20081e.size(); i++) {
            AbstractC5186b abstractC5186b2 = this.f20081e.get(i);
            if (abstractC5186b2.mo9087k() == abstractC5186b.mo9087k() && abstractC5186b2.mo9094d() == abstractC5186b.mo9094d() && abstractC5186b2.mo9081q() == abstractC5186b.mo9081q() && (abstractC5186b2.mo9087k() != AbstractC5186b.EnumC5187a.HORIZONTAL ? !(abstractC5186b2.mo9090h() >= abstractC5186b.mo9085m().mo9082p() || abstractC5186b2.mo9082p() <= abstractC5186b.mo9090h()) : !(abstractC5186b2.mo9093e() >= abstractC5186b.mo9085m().mo9084n() || abstractC5186b2.mo9084n() <= abstractC5186b.mo9093e()))) {
                abstractC5186b.mo9097a(abstractC5186b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: a */
    public void mo9077a(float f) {
        this.f20083g = f;
        for (C5196b c5196b : this.f20080d) {
            c5196b.mo9116a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: b */
    public void mo9076b(float f) {
        this.f20082f = f;
        for (C5196b c5196b : this.f20080d) {
            c5196b.mo9115b(f);
        }
        PointF mo9089i = this.f20078b.f20051a.mo9089i();
        RectF rectF = this.f20077a;
        mo9089i.set(rectF.left + f, rectF.top + f);
        PointF mo9086l = this.f20078b.f20051a.mo9086l();
        RectF rectF2 = this.f20077a;
        mo9086l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo9089i2 = this.f20078b.f20053c.mo9089i();
        RectF rectF3 = this.f20077a;
        mo9089i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo9086l2 = this.f20078b.f20053c.mo9086l();
        RectF rectF4 = this.f20077a;
        mo9086l2.set(rectF4.right - f, rectF4.bottom - f);
        this.f20078b.m9146r();
        mo9069j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: c */
    public List<AbstractC5186b> mo9075c() {
        return this.f20081e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: d */
    public void mo9074d(RectF rectF) {
        reset();
        this.f20077a = rectF;
        C5195a c5195a = new C5195a(rectF.left, rectF.top);
        C5195a c5195a2 = new C5195a(rectF.right, rectF.top);
        C5195a c5195a3 = new C5195a(rectF.left, rectF.bottom);
        C5195a c5195a4 = new C5195a(rectF.right, rectF.bottom);
        AbstractC5186b.EnumC5187a enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
        C5198c c5198c = new C5198c(c5195a, c5195a3, enumC5187a);
        AbstractC5186b.EnumC5187a enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
        C5198c c5198c2 = new C5198c(c5195a, c5195a2, enumC5187a2);
        C5198c c5198c3 = new C5198c(c5195a2, c5195a4, enumC5187a);
        C5198c c5198c4 = new C5198c(c5195a3, c5195a4, enumC5187a2);
        this.f20079c.clear();
        this.f20079c.add(c5198c);
        this.f20079c.add(c5198c2);
        this.f20079c.add(c5198c3);
        this.f20079c.add(c5198c4);
        C5196b c5196b = new C5196b();
        this.f20078b = c5196b;
        c5196b.f20051a = c5198c;
        c5196b.f20052b = c5198c2;
        c5196b.f20053c = c5198c3;
        c5196b.f20054d = c5198c4;
        c5196b.m9146r();
        this.f20080d.clear();
        this.f20080d.add(this.f20078b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: e */
    public List<AbstractC5186b> mo9073e() {
        return this.f20079c;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: g */
    public void mo9072g(int i) {
        this.f20084h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: i */
    public int mo9070i() {
        return this.f20080d.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: j */
    public void mo9069j() {
        for (int i = 0; i < this.f20081e.size(); i++) {
            this.f20081e.get(i).mo9091g(m9133u(), m9138p());
        }
        for (int i2 = 0; i2 < this.f20080d.size(); i2++) {
            this.f20080d.get(i2).m9146r();
        }
    }

    /* renamed from: k */
    public void m9143k(int i, float f, float f2, float f3, float f4) {
        C5196b c5196b = this.f20080d.get(i);
        this.f20080d.remove(c5196b);
        C5198c m9128e = C5200e.m9128e(c5196b, AbstractC5186b.EnumC5187a.HORIZONTAL, f, f2);
        C5198c m9128e2 = C5200e.m9128e(c5196b, AbstractC5186b.EnumC5187a.VERTICAL, f3, f4);
        this.f20081e.add(m9128e);
        this.f20081e.add(m9128e2);
        this.f20080d.addAll(C5200e.m9126g(c5196b, m9128e, m9128e2));
        m9137q();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 1;
        c5190a.f20018c = i;
        this.f20086j.add(c5190a);
    }

    /* renamed from: l */
    public List<C5196b> m9142l(int i, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        return m9141m(i, enumC5187a, f, f);
    }

    /* renamed from: m */
    public List<C5196b> m9141m(int i, AbstractC5186b.EnumC5187a enumC5187a, float f, float f2) {
        C5196b c5196b = this.f20080d.get(i);
        this.f20080d.remove(c5196b);
        C5198c m9128e = C5200e.m9128e(c5196b, enumC5187a, f, f2);
        this.f20081e.add(m9128e);
        List<C5196b> m9124i = C5200e.m9124i(c5196b, m9128e);
        this.f20080d.addAll(m9124i);
        m9136r();
        m9137q();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        int i2 = 0;
        c5190a.f20016a = 0;
        if (enumC5187a != AbstractC5186b.EnumC5187a.HORIZONTAL) {
            i2 = 1;
        }
        c5190a.f20017b = i2;
        c5190a.f20018c = i;
        this.f20086j.add(c5190a);
        return m9124i;
    }

    /* renamed from: n */
    public void m9140n(int i, int i2, int i3) {
        C5196b c5196b = this.f20080d.get(i);
        this.f20080d.remove(c5196b);
        Pair<List<C5198c>, List<C5196b>> m9125h = C5200e.m9125h(c5196b, i2, i3);
        this.f20081e.addAll((Collection) m9125h.first);
        this.f20080d.addAll((Collection) m9125h.second);
        m9136r();
        m9137q();
        AbstractC5189d.C5190a c5190a = new AbstractC5189d.C5190a();
        c5190a.f20016a = 2;
        c5190a.f20018c = i;
        c5190a.f20020e = i2;
        c5190a.f20021f = i3;
        this.f20086j.add(c5190a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: o */
    public C5196b mo9071h(int i) {
        return this.f20080d.get(i);
    }

    /* renamed from: p */
    public float m9138p() {
        C5196b c5196b = this.f20078b;
        if (c5196b == null) {
            return 0.0f;
        }
        return c5196b.m9148p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    public void reset() {
        this.f20081e.clear();
        this.f20080d.clear();
        this.f20080d.add(this.f20078b);
        this.f20086j.clear();
    }

    /* renamed from: u */
    public float m9133u() {
        C5196b c5196b = this.f20078b;
        if (c5196b == null) {
            return 0.0f;
        }
        return c5196b.m9145s();
    }
}
