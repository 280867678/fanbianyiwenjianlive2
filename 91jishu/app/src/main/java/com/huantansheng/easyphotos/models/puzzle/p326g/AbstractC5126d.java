package com.huantansheng.easyphotos.models.puzzle.p326g;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5116d;
import com.huantansheng.easyphotos.models.puzzle.p326g.C5123b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.d */
/* loaded from: classes.dex */
public abstract class AbstractC5126d implements AbstractC5116d {

    /* renamed from: a */
    private RectF f19904a;

    /* renamed from: b */
    private C5123b f19905b;

    /* renamed from: f */
    private float f19909f;

    /* renamed from: g */
    private float f19910g;

    /* renamed from: h */
    private int f19911h;

    /* renamed from: c */
    private List<AbstractC5113b> f19906c = new ArrayList(4);

    /* renamed from: d */
    private List<C5123b> f19907d = new ArrayList();

    /* renamed from: e */
    private List<AbstractC5113b> f19908e = new ArrayList();

    /* renamed from: i */
    private Comparator<C5123b> f19912i = new C5123b.C5124a();

    /* renamed from: j */
    private ArrayList<AbstractC5116d.C5117a> f19913j = new ArrayList<>();

    /* renamed from: q */
    private void m8227q() {
        Collections.sort(this.f19907d, this.f19912i);
    }

    /* renamed from: r */
    private void m8226r() {
        for (int i = 0; i < this.f19908e.size(); i++) {
            AbstractC5113b abstractC5113b = this.f19908e.get(i);
            m8224t(abstractC5113b);
            m8225s(abstractC5113b);
        }
    }

    /* renamed from: s */
    private void m8225s(AbstractC5113b abstractC5113b) {
        for (int i = 0; i < this.f19908e.size(); i++) {
            AbstractC5113b abstractC5113b2 = this.f19908e.get(i);
            if (abstractC5113b2.mo8177k() == abstractC5113b.mo8177k() && abstractC5113b2.mo8184d() == abstractC5113b.mo8184d() && abstractC5113b2.mo8171q() == abstractC5113b.mo8171q() && (abstractC5113b2.mo8177k() != AbstractC5113b.EnumC5114a.HORIZONTAL ? !(abstractC5113b2.mo8172p() <= abstractC5113b.mo8185c().mo8180h() || abstractC5113b2.mo8180h() >= abstractC5113b.mo8172p()) : !(abstractC5113b2.mo8174n() <= abstractC5113b.mo8185c().mo8183e() || abstractC5113b2.mo8183e() >= abstractC5113b.mo8174n()))) {
                abstractC5113b.mo8178j(abstractC5113b2);
            }
        }
    }

    /* renamed from: t */
    private void m8224t(AbstractC5113b abstractC5113b) {
        for (int i = 0; i < this.f19908e.size(); i++) {
            AbstractC5113b abstractC5113b2 = this.f19908e.get(i);
            if (abstractC5113b2.mo8177k() == abstractC5113b.mo8177k() && abstractC5113b2.mo8184d() == abstractC5113b.mo8184d() && abstractC5113b2.mo8171q() == abstractC5113b.mo8171q() && (abstractC5113b2.mo8177k() != AbstractC5113b.EnumC5114a.HORIZONTAL ? !(abstractC5113b2.mo8180h() >= abstractC5113b.mo8175m().mo8172p() || abstractC5113b2.mo8172p() <= abstractC5113b.mo8180h()) : !(abstractC5113b2.mo8183e() >= abstractC5113b.mo8175m().mo8174n() || abstractC5113b2.mo8174n() <= abstractC5113b.mo8183e()))) {
                abstractC5113b.mo8187a(abstractC5113b2);
            }
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: a */
    public void mo8167a(float f) {
        this.f19910g = f;
        for (C5123b c5123b : this.f19907d) {
            c5123b.mo8206a(f);
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: b */
    public void mo8166b(float f) {
        this.f19909f = f;
        for (C5123b c5123b : this.f19907d) {
            c5123b.mo8205b(f);
        }
        PointF mo8179i = this.f19905b.f19878a.mo8179i();
        RectF rectF = this.f19904a;
        mo8179i.set(rectF.left + f, rectF.top + f);
        PointF mo8176l = this.f19905b.f19878a.mo8176l();
        RectF rectF2 = this.f19904a;
        mo8176l.set(rectF2.left + f, rectF2.bottom - f);
        PointF mo8179i2 = this.f19905b.f19880c.mo8179i();
        RectF rectF3 = this.f19904a;
        mo8179i2.set(rectF3.right - f, rectF3.top + f);
        PointF mo8176l2 = this.f19905b.f19880c.mo8176l();
        RectF rectF4 = this.f19904a;
        mo8176l2.set(rectF4.right - f, rectF4.bottom - f);
        this.f19905b.m8236r();
        mo8159j();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: c */
    public List<AbstractC5113b> mo8165c() {
        return this.f19908e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: d */
    public void mo8164d(RectF rectF) {
        reset();
        this.f19904a = rectF;
        C5122a c5122a = new C5122a(rectF.left, rectF.top);
        C5122a c5122a2 = new C5122a(rectF.right, rectF.top);
        C5122a c5122a3 = new C5122a(rectF.left, rectF.bottom);
        C5122a c5122a4 = new C5122a(rectF.right, rectF.bottom);
        AbstractC5113b.EnumC5114a enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
        C5125c c5125c = new C5125c(c5122a, c5122a3, enumC5114a);
        AbstractC5113b.EnumC5114a enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
        C5125c c5125c2 = new C5125c(c5122a, c5122a2, enumC5114a2);
        C5125c c5125c3 = new C5125c(c5122a2, c5122a4, enumC5114a);
        C5125c c5125c4 = new C5125c(c5122a3, c5122a4, enumC5114a2);
        this.f19906c.clear();
        this.f19906c.add(c5125c);
        this.f19906c.add(c5125c2);
        this.f19906c.add(c5125c3);
        this.f19906c.add(c5125c4);
        C5123b c5123b = new C5123b();
        this.f19905b = c5123b;
        c5123b.f19878a = c5125c;
        c5123b.f19879b = c5125c2;
        c5123b.f19880c = c5125c3;
        c5123b.f19881d = c5125c4;
        c5123b.m8236r();
        this.f19907d.clear();
        this.f19907d.add(this.f19905b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: e */
    public List<AbstractC5113b> mo8163e() {
        return this.f19906c;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: g */
    public void mo8162g(int i) {
        this.f19911h = i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: i */
    public int mo8160i() {
        return this.f19907d.size();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: j */
    public void mo8159j() {
        for (int i = 0; i < this.f19908e.size(); i++) {
            this.f19908e.get(i).mo8181g(m8223u(), m8228p());
        }
        for (int i2 = 0; i2 < this.f19907d.size(); i2++) {
            this.f19907d.get(i2).m8236r();
        }
    }

    /* renamed from: k */
    public void m8233k(int i, float f, float f2, float f3, float f4) {
        C5123b c5123b = this.f19907d.get(i);
        this.f19907d.remove(c5123b);
        C5125c m8218e = C5127e.m8218e(c5123b, AbstractC5113b.EnumC5114a.HORIZONTAL, f, f2);
        C5125c m8218e2 = C5127e.m8218e(c5123b, AbstractC5113b.EnumC5114a.VERTICAL, f3, f4);
        this.f19908e.add(m8218e);
        this.f19908e.add(m8218e2);
        this.f19907d.addAll(C5127e.m8216g(c5123b, m8218e, m8218e2));
        m8227q();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 1;
        c5117a.f19845c = i;
        this.f19913j.add(c5117a);
    }

    /* renamed from: l */
    public List<C5123b> m8232l(int i, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        return m8231m(i, enumC5114a, f, f);
    }

    /* renamed from: m */
    public List<C5123b> m8231m(int i, AbstractC5113b.EnumC5114a enumC5114a, float f, float f2) {
        C5123b c5123b = this.f19907d.get(i);
        this.f19907d.remove(c5123b);
        C5125c m8218e = C5127e.m8218e(c5123b, enumC5114a, f, f2);
        this.f19908e.add(m8218e);
        List<C5123b> m8214i = C5127e.m8214i(c5123b, m8218e);
        this.f19907d.addAll(m8214i);
        m8226r();
        m8227q();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        int i2 = 0;
        c5117a.f19843a = 0;
        if (enumC5114a != AbstractC5113b.EnumC5114a.HORIZONTAL) {
            i2 = 1;
        }
        c5117a.f19844b = i2;
        c5117a.f19845c = i;
        this.f19913j.add(c5117a);
        return m8214i;
    }

    /* renamed from: n */
    public void m8230n(int i, int i2, int i3) {
        C5123b c5123b = this.f19907d.get(i);
        this.f19907d.remove(c5123b);
        Pair<List<C5125c>, List<C5123b>> m8215h = C5127e.m8215h(c5123b, i2, i3);
        this.f19908e.addAll((Collection) m8215h.first);
        this.f19907d.addAll((Collection) m8215h.second);
        m8226r();
        m8227q();
        AbstractC5116d.C5117a c5117a = new AbstractC5116d.C5117a();
        c5117a.f19843a = 2;
        c5117a.f19845c = i;
        c5117a.f19847e = i2;
        c5117a.f19848f = i3;
        this.f19913j.add(c5117a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: o */
    public C5123b mo8161h(int i) {
        return this.f19907d.get(i);
    }

    /* renamed from: p */
    public float m8228p() {
        C5123b c5123b = this.f19905b;
        if (c5123b == null) {
            return 0.0f;
        }
        return c5123b.m8238p();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    public void reset() {
        this.f19908e.clear();
        this.f19907d.clear();
        this.f19907d.add(this.f19905b);
        this.f19913j.clear();
    }

    /* renamed from: u */
    public float m8223u() {
        C5123b c5123b = this.f19905b;
        if (c5123b == null) {
            return 0.0f;
        }
        return c5123b.m8235s();
    }
}
