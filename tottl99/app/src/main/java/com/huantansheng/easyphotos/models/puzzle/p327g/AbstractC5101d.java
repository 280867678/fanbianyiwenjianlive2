package com.huantansheng.easyphotos.models.puzzle.p327g;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5091d;
import com.huantansheng.easyphotos.models.puzzle.p327g.C5098b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.d */
/* loaded from: classes.dex */
public abstract class AbstractC5101d implements AbstractC5091d {

    /* renamed from: a */
    private RectF f19891a;

    /* renamed from: b */
    private C5098b f19892b;

    /* renamed from: f */
    private float f19896f;

    /* renamed from: g */
    private float f19897g;

    /* renamed from: h */
    private int f19898h;

    /* renamed from: c */
    private List<AbstractC5088b> f19893c = new ArrayList(4);

    /* renamed from: d */
    private List<C5098b> f19894d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5088b> f19895e = new ArrayList();

    /* renamed from: i */
    private Comparator<C5098b> f19899i = new C5098b.C5099a();

    /* renamed from: j */
    private ArrayList<AbstractC5091d.C5092a> f19900j = new ArrayList<>();

    /* renamed from: q */
    private void m22951q() {
        Collections.sort(this.f19894d, this.f19899i);
    }

    /* renamed from: r */
    private void m22952r() {
        for (int i = 0; i < this.f19895e.size(); i++) {
            AbstractC5088b abstractC5088b = this.f19895e.get(i);
            m22954t(abstractC5088b);
            m22953s(abstractC5088b);
        }
    }

    /* renamed from: s */
    private void m22953s(AbstractC5088b abstractC5088b) {
        for (int i = 0; i < this.f19895e.size(); i++) {
            AbstractC5088b abstractC5088b2 = this.f19895e.get(i);
            if (abstractC5088b2.mo18565k() == abstractC5088b.mo18565k() && abstractC5088b2.mo18558d() == abstractC5088b.mo18558d() && abstractC5088b2.mo18571q() == abstractC5088b.mo18571q() && (abstractC5088b2.mo18565k() != AbstractC5088b.EnumC5089a.HORIZONTAL ? !(abstractC5088b2.mo18570p() <= abstractC5088b.mo18557c().mo18562h() || abstractC5088b2.mo18562h() >= abstractC5088b.mo18570p()) : !(abstractC5088b2.mo18568n() <= abstractC5088b.mo18557c().mo18559e() || abstractC5088b2.mo18559e() >= abstractC5088b.mo18568n()))) {
                abstractC5088b.mo18564j(abstractC5088b2);
            }
        }
    }

    /* renamed from: t */
    private void m22954t(AbstractC5088b abstractC5088b) {
        for (int i = 0; i < this.f19895e.size(); i++) {
            AbstractC5088b abstractC5088b2 = this.f19895e.get(i);
            if (abstractC5088b2.mo18565k() == abstractC5088b.mo18565k() && abstractC5088b2.mo18558d() == abstractC5088b.mo18558d() && abstractC5088b2.mo18571q() == abstractC5088b.mo18571q() && (abstractC5088b2.mo18565k() != AbstractC5088b.EnumC5089a.HORIZONTAL ? !(abstractC5088b2.mo18562h() >= abstractC5088b.mo18567m().mo18570p() || abstractC5088b2.mo18570p() <= abstractC5088b.mo18562h()) : !(abstractC5088b2.mo18559e() >= abstractC5088b.mo18567m().mo18568n() || abstractC5088b2.mo18568n() <= abstractC5088b.mo18559e()))) {
                abstractC5088b.mo18555a(abstractC5088b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: a */
    public void mo18572a(float f) {
        this.f19897g = f;
        for (C5098b c5098b : this.f19894d) {
            c5098b.mo18540a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: b */
    public void mo18573b(float f) {
        this.f19896f = f;
        for (C5098b c5098b : this.f19894d) {
            c5098b.mo18541b(f);
        }
        PointF mo18563i = this.f19892b.f19865a.mo18563i();
        RectF rectF = this.f19891a;
        mo18563i.set(rectF.left + f, rectF.top + f);
        PointF mo18566l = this.f19892b.f19865a.mo18566l();
        RectF rectF2 = this.f19891a;
        mo18566l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo18563i2 = this.f19892b.f19867c.mo18563i();
        RectF rectF3 = this.f19891a;
        mo18563i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo18566l2 = this.f19892b.f19867c.mo18566l();
        RectF rectF4 = this.f19891a;
        mo18566l2.set(rectF4.right - f, rectF4.bottom - f);
        this.f19892b.mo18617r();
        mo18581j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: c */
    public List<AbstractC5088b> mo18574c() {
        return this.f19895e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: d */
    public void mo18575d(RectF rectF) {
        reset();
        this.f19891a = rectF;
        C5097a c5097a = new C5097a(rectF.left, rectF.top);
        C5097a c5097a2 = new C5097a(rectF.right, rectF.top);
        C5097a c5097a3 = new C5097a(rectF.left, rectF.bottom);
        C5097a c5097a4 = new C5097a(rectF.right, rectF.bottom);
        AbstractC5088b.EnumC5089a enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
        C5100c c5100c = new C5100c(c5097a, c5097a3, enumC5089a);
        AbstractC5088b.EnumC5089a enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
        C5100c c5100c2 = new C5100c(c5097a, c5097a2, enumC5089a2);
        C5100c c5100c3 = new C5100c(c5097a2, c5097a4, enumC5089a);
        C5100c c5100c4 = new C5100c(c5097a3, c5097a4, enumC5089a2);
        this.f19893c.clear();
        this.f19893c.add(c5100c);
        this.f19893c.add(c5100c2);
        this.f19893c.add(c5100c3);
        this.f19893c.add(c5100c4);
        C5098b c5098b = new C5098b();
        this.f19892b = c5098b;
        c5098b.f19865a = c5100c;
        c5098b.f19866b = c5100c2;
        c5098b.f19867c = c5100c3;
        c5098b.f19868d = c5100c4;
        c5098b.mo18617r();
        this.f19894d.clear();
        this.f19894d.add(this.f19892b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: e */
    public List<AbstractC5088b> mo18576e() {
        return this.f19893c;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: g */
    public void mo18578g(int i) {
        this.f19898h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: i */
    public int mo18580i() {
        return this.f19894d.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: j */
    public void mo18581j() {
        for (int i = 0; i < this.f19895e.size(); i++) {
            this.f19895e.get(i).mo18561g(mo18628u(), mo18627p());
        }
        for (int i2 = 0; i2 < this.f19894d.size(); i2++) {
            this.f19894d.get(i2).mo18617r();
        }
    }

    /* renamed from: k */
    public void mo18622k(int i, float f, float f2, float f3, float f4) {
        C5098b c5098b = this.f19894d.get(i);
        this.f19894d.remove(c5098b);
        C5100c m22975e = C5102e.m22975e(c5098b, AbstractC5088b.EnumC5089a.HORIZONTAL, f, f2);
        C5100c m22975e2 = C5102e.m22975e(c5098b, AbstractC5088b.EnumC5089a.VERTICAL, f3, f4);
        this.f19895e.add(m22975e);
        this.f19895e.add(m22975e2);
        this.f19894d.addAll(C5102e.m22977g(c5098b, m22975e, m22975e2));
        m22951q();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 1;
        c5092a.f19832c = i;
        this.f19900j.add(c5092a);
    }

    /* renamed from: l */
    public List<C5098b> mo18623l(int i, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        return mo18624m(i, enumC5089a, f, f);
    }

    /* renamed from: m */
    public List<C5098b> mo18624m(int i, AbstractC5088b.EnumC5089a enumC5089a, float f, float f2) {
        C5098b c5098b = this.f19894d.get(i);
        this.f19894d.remove(c5098b);
        C5100c m22975e = C5102e.m22975e(c5098b, enumC5089a, f, f2);
        this.f19895e.add(m22975e);
        List<C5098b> m22979i = C5102e.m22979i(c5098b, m22975e);
        this.f19894d.addAll(m22979i);
        m22952r();
        m22951q();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        int i2 = 0;
        c5092a.f19830a = 0;
        if (enumC5089a != AbstractC5088b.EnumC5089a.HORIZONTAL) {
            i2 = 1;
        }
        c5092a.f19831b = i2;
        c5092a.f19832c = i;
        this.f19900j.add(c5092a);
        return m22979i;
    }

    /* renamed from: n */
    public void mo18625n(int i, int i2, int i3) {
        C5098b c5098b = this.f19894d.get(i);
        this.f19894d.remove(c5098b);
        Pair<List<C5100c>, List<C5098b>> m22978h = C5102e.m22978h(c5098b, i2, i3);
        this.f19895e.addAll((Collection) m22978h.first);
        this.f19894d.addAll((Collection) m22978h.second);
        m22952r();
        m22951q();
        AbstractC5091d.C5092a c5092a = new AbstractC5091d.C5092a();
        c5092a.f19830a = 2;
        c5092a.f19832c = i;
        c5092a.f19834e = i2;
        c5092a.f19835f = i3;
        this.f19900j.add(c5092a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: o */
    public C5098b mo18579h(int i) {
        return this.f19894d.get(i);
    }

    /* renamed from: p */
    public float mo18627p() {
        C5098b c5098b = this.f19892b;
        if (c5098b == null) {
            return 0.0f;
        }
        return c5098b.mo18615p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    public void reset() {
        this.f19895e.clear();
        this.f19894d.clear();
        this.f19894d.add(this.f19892b);
        this.f19900j.clear();
    }

    /* renamed from: u */
    public float mo18628u() {
        C5098b c5098b = this.f19892b;
        if (c5098b == null) {
            return 0.0f;
        }
        return c5098b.mo18618s();
    }
}
