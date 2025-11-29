package com.huantansheng.easyphotos.models.puzzle.p327h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5112a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5116d;
import com.huantansheng.easyphotos.models.puzzle.p327h.C5128a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.c */
/* loaded from: classes.dex */
public abstract class AbstractC5131c implements AbstractC5116d {

    /* renamed from: a */
    private RectF f19948a;

    /* renamed from: b */
    private C5128a f19949b;

    /* renamed from: f */
    private float f19953f;

    /* renamed from: g */
    private float f19954g;

    /* renamed from: h */
    private int f19955h;

    /* renamed from: c */
    private List<C5128a> f19950c = new ArrayList();

    /* renamed from: d */
    private List<AbstractC5113b> f19951d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5113b> f19952e = new ArrayList(4);

    /* renamed from: i */
    private Comparator<C5128a> f19956i = new C5128a.C5129a();

    /* renamed from: j */
    private ArrayList<AbstractC5116d.C5117a> f19957j = new ArrayList<>();

    /* renamed from: m */
    private List<C5128a> m8156m(C5128a c5128a, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        this.f19950c.remove(c5128a);
        C5130b m8145a = C5132d.m8145a(c5128a, enumC5114a, f);
        this.f19951d.add(m8145a);
        List<C5128a> m8143c = C5132d.m8143c(c5128a, m8145a);
        this.f19950c.addAll(m8143c);
        m8149t();
        m8150s();
        return m8143c;
    }

    /* renamed from: s */
    private void m8150s() {
        Collections.sort(this.f19950c, this.f19956i);
    }

    /* renamed from: t */
    private void m8149t() {
        for (int i = 0; i < this.f19951d.size(); i++) {
            AbstractC5113b abstractC5113b = this.f19951d.get(i);
            m8147v(abstractC5113b);
            m8148u(abstractC5113b);
        }
    }

    /* renamed from: u */
    private void m8148u(AbstractC5113b abstractC5113b) {
        for (int i = 0; i < this.f19951d.size(); i++) {
            AbstractC5113b abstractC5113b2 = this.f19951d.get(i);
            if (abstractC5113b2 != abstractC5113b && abstractC5113b2.mo8177k() == abstractC5113b.mo8177k() && (abstractC5113b2.mo8177k() != AbstractC5113b.EnumC5114a.HORIZONTAL ? !(abstractC5113b2.mo8183e() <= abstractC5113b.mo8174n() || abstractC5113b.mo8183e() <= abstractC5113b2.mo8174n() || abstractC5113b2.mo8172p() <= abstractC5113b.mo8185c().mo8180h() || abstractC5113b2.mo8180h() >= abstractC5113b.mo8172p()) : !(abstractC5113b2.mo8180h() <= abstractC5113b.mo8172p() || abstractC5113b.mo8180h() <= abstractC5113b2.mo8172p() || abstractC5113b2.mo8174n() <= abstractC5113b.mo8185c().mo8183e() || abstractC5113b2.mo8183e() >= abstractC5113b.mo8174n()))) {
                abstractC5113b.mo8178j(abstractC5113b2);
            }
        }
    }

    /* renamed from: v */
    private void m8147v(AbstractC5113b abstractC5113b) {
        for (int i = 0; i < this.f19951d.size(); i++) {
            AbstractC5113b abstractC5113b2 = this.f19951d.get(i);
            if (abstractC5113b2 != abstractC5113b && abstractC5113b2.mo8177k() == abstractC5113b.mo8177k() && (abstractC5113b2.mo8177k() != AbstractC5113b.EnumC5114a.HORIZONTAL ? !(abstractC5113b2.mo8183e() <= abstractC5113b.mo8174n() || abstractC5113b.mo8183e() <= abstractC5113b2.mo8174n() || abstractC5113b2.mo8180h() >= abstractC5113b.mo8175m().mo8172p() || abstractC5113b2.mo8172p() <= abstractC5113b.mo8180h()) : !(abstractC5113b2.mo8180h() <= abstractC5113b.mo8172p() || abstractC5113b.mo8180h() <= abstractC5113b2.mo8172p() || abstractC5113b2.mo8183e() >= abstractC5113b.mo8175m().mo8174n() || abstractC5113b2.mo8174n() <= abstractC5113b.mo8183e()))) {
                abstractC5113b.mo8187a(abstractC5113b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: a */
    public void mo8167a(float f) {
        this.f19954g = f;
        for (C5128a c5128a : this.f19950c) {
            c5128a.mo8206a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: b */
    public void mo8166b(float f) {
        this.f19953f = f;
        for (C5128a c5128a : this.f19950c) {
            c5128a.mo8205b(f);
        }
        PointF mo8179i = this.f19949b.f19926a.mo8179i();
        RectF rectF = this.f19948a;
        mo8179i.set(rectF.left + f, rectF.top + f);
        PointF mo8176l = this.f19949b.f19926a.mo8176l();
        RectF rectF2 = this.f19948a;
        mo8176l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo8179i2 = this.f19949b.f19928c.mo8179i();
        RectF rectF3 = this.f19948a;
        mo8179i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo8176l2 = this.f19949b.f19928c.mo8176l();
        RectF rectF4 = this.f19948a;
        mo8176l2.set(rectF4.right - f, rectF4.bottom - f);
        mo8159j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: c */
    public List<AbstractC5113b> mo8165c() {
        return this.f19951d;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: d */
    public void mo8164d(RectF rectF) {
        reset();
        this.f19948a = rectF;
        PointF pointF = new PointF(rectF.left, rectF.top);
        PointF pointF2 = new PointF(rectF.right, rectF.top);
        PointF pointF3 = new PointF(rectF.left, rectF.bottom);
        PointF pointF4 = new PointF(rectF.right, rectF.bottom);
        C5130b c5130b = new C5130b(pointF, pointF3);
        C5130b c5130b2 = new C5130b(pointF, pointF2);
        C5130b c5130b3 = new C5130b(pointF2, pointF4);
        C5130b c5130b4 = new C5130b(pointF3, pointF4);
        this.f19952e.clear();
        this.f19952e.add(c5130b);
        this.f19952e.add(c5130b2);
        this.f19952e.add(c5130b3);
        this.f19952e.add(c5130b4);
        C5128a c5128a = new C5128a();
        this.f19949b = c5128a;
        c5128a.f19926a = c5130b;
        c5128a.f19927b = c5130b2;
        c5128a.f19928c = c5130b3;
        c5128a.f19929d = c5130b4;
        this.f19950c.clear();
        this.f19950c.add(this.f19949b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: e */
    public List<AbstractC5113b> mo8163e() {
        return this.f19952e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: g */
    public void mo8162g(int i) {
        this.f19955h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: h */
    public AbstractC5112a mo8161h(int i) {
        return this.f19950c.get(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: i */
    public int mo8160i() {
        return this.f19950c.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: j */
    public void mo8159j() {
        for (AbstractC5113b abstractC5113b : this.f19951d) {
            abstractC5113b.mo8181g(m8146w(), m8151r());
        }
    }

    /* renamed from: k */
    public void m8158k(int i, float f) {
        m8157l(i, f, f);
    }

    /* renamed from: l */
    public void m8157l(int i, float f, float f2) {
        C5128a c5128a = this.f19950c.get(i);
        this.f19950c.remove(c5128a);
        C5130b m8145a = C5132d.m8145a(c5128a, AbstractC5113b.EnumC5114a.HORIZONTAL, f);
        C5130b m8145a2 = C5132d.m8145a(c5128a, AbstractC5113b.EnumC5114a.VERTICAL, f2);
        this.f19951d.add(m8145a);
        this.f19951d.add(m8145a2);
        this.f19950c.addAll(C5132d.m8142d(c5128a, m8145a, m8145a2));
        m8149t();
        m8150s();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 1;
        c5117a.f19845c = i;
        this.f19957j.add(c5117a);
    }

    /* renamed from: n */
    public void m8155n(int i, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        m8156m(this.f19950c.get(i), enumC5114a, f);
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        int i2 = 0;
        c5117a.f19843a = 0;
        if (enumC5114a != AbstractC5113b.EnumC5114a.HORIZONTAL) {
            i2 = 1;
        }
        c5117a.f19844b = i2;
        c5117a.f19845c = i;
        this.f19957j.add(c5117a);
    }

    /* renamed from: o */
    public void m8154o(int i, int i2, int i3) {
        C5128a c5128a = this.f19950c.get(i);
        this.f19950c.remove(c5128a);
        Pair<List<C5130b>, List<C5128a>> m8144b = C5132d.m8144b(c5128a, i2, i3);
        this.f19951d.addAll((List) m8144b.first);
        this.f19950c.addAll((List) m8144b.second);
        m8149t();
        m8150s();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 2;
        c5117a.f19845c = i;
        c5117a.f19847e = i2;
        c5117a.f19848f = i3;
        this.f19957j.add(c5117a);
    }

    /* renamed from: p */
    public void m8153p(int i, int i2, AbstractC5113b.EnumC5114a enumC5114a) {
        int i3;
        C5128a c5128a = this.f19950c.get(i);
        int i4 = i2;
        while (true) {
            i3 = 0;
            if (i4 <= 1) {
                break;
            }
            c5128a = m8156m(c5128a, enumC5114a, (i4 - 1) / i4).get(0);
            i4--;
        }
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 3;
        c5117a.f19846d = i2;
        c5117a.f19845c = i;
        if (enumC5114a != AbstractC5113b.EnumC5114a.HORIZONTAL) {
            i3 = 1;
        }
        c5117a.f19844b = i3;
        this.f19957j.add(c5117a);
    }

    /* renamed from: q */
    public void m8152q(int i) {
        C5128a c5128a = this.f19950c.get(i);
        this.f19950c.remove(c5128a);
        Pair<List<C5130b>, List<C5128a>> m8141e = C5132d.m8141e(c5128a);
        this.f19951d.addAll((Collection) m8141e.first);
        this.f19950c.addAll((Collection) m8141e.second);
        m8149t();
        m8150s();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 4;
        c5117a.f19845c = i;
        this.f19957j.add(c5117a);
    }

    /* renamed from: r */
    public float m8151r() {
        C5128a c5128a = this.f19949b;
        if (c5128a == null) {
            return 0.0f;
        }
        return c5128a.m8191p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    public void reset() {
        this.f19951d.clear();
        this.f19950c.clear();
        this.f19950c.add(this.f19949b);
        this.f19957j.clear();
    }

    /* renamed from: w */
    public float m8146w() {
        C5128a c5128a = this.f19949b;
        if (c5128a == null) {
            return 0.0f;
        }
        return c5128a.m8189r();
    }
}
