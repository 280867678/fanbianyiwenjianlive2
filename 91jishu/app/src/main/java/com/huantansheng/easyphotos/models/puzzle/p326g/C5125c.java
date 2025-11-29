package com.huantansheng.easyphotos.models.puzzle.p326g;

import android.graphics.PointF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.c */
/* loaded from: classes.dex */
public class C5125c implements AbstractC5113b {

    /* renamed from: a */
    C5122a f19895a;

    /* renamed from: b */
    C5122a f19896b;

    /* renamed from: c */
    private PointF f19897c = new PointF();

    /* renamed from: d */
    private PointF f19898d = new PointF();

    /* renamed from: e */
    public final AbstractC5113b.EnumC5114a f19899e;

    /* renamed from: f */
    C5125c f19900f;

    /* renamed from: g */
    C5125c f19901g;

    /* renamed from: h */
    AbstractC5113b f19902h;

    /* renamed from: i */
    AbstractC5113b f19903i;

    public C5125c(AbstractC5113b.EnumC5114a enumC5114a) {
        this.f19899e = enumC5114a;
    }

    public C5125c(C5122a c5122a, C5122a c5122a2, AbstractC5113b.EnumC5114a enumC5114a) {
        this.f19895a = c5122a;
        this.f19896b = c5122a2;
        this.f19899e = enumC5114a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: a */
    public void mo8187a(AbstractC5113b abstractC5113b) {
        this.f19902h = abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: b */
    public boolean mo8186b(float f, float f2) {
        if (this.f19899e == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            if (this.f19897c.y + f < this.f19903i.mo8183e() + f2 || this.f19897c.y + f > this.f19902h.mo8174n() - f2 || this.f19898d.y + f < this.f19903i.mo8183e() + f2 || this.f19898d.y + f > this.f19902h.mo8174n() - f2) {
                return false;
            }
            ((PointF) this.f19895a).y = this.f19897c.y + f;
            ((PointF) this.f19896b).y = this.f19898d.y + f;
            return true;
        } else if (this.f19897c.x + f < this.f19903i.mo8180h() + f2 || this.f19897c.x + f > this.f19902h.mo8172p() - f2 || this.f19898d.x + f < this.f19903i.mo8180h() + f2 || this.f19898d.x + f > this.f19902h.mo8172p() - f2) {
            return false;
        } else {
            ((PointF) this.f19895a).x = this.f19897c.x + f;
            ((PointF) this.f19896b).x = this.f19898d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: c */
    public AbstractC5113b mo8185c() {
        return this.f19903i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: d */
    public AbstractC5113b mo8184d() {
        return this.f19900f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: e */
    public float mo8183e() {
        return Math.max(((PointF) this.f19895a).y, ((PointF) this.f19896b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: f */
    public void mo8182f() {
        this.f19897c.set(this.f19895a);
        this.f19898d.set(this.f19896b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: g */
    public void mo8181g(float f, float f2) {
        C5127e.m8210m(this.f19895a, this, this.f19900f);
        C5127e.m8210m(this.f19896b, this, this.f19901g);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: h */
    public float mo8180h() {
        return Math.max(((PointF) this.f19895a).x, ((PointF) this.f19896b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: i */
    public PointF mo8179i() {
        return this.f19895a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: j */
    public void mo8178j(AbstractC5113b abstractC5113b) {
        this.f19903i = abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: k */
    public AbstractC5113b.EnumC5114a mo8177k() {
        return this.f19899e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: l */
    public PointF mo8176l() {
        return this.f19896b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: m */
    public AbstractC5113b mo8175m() {
        return this.f19902h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: n */
    public float mo8174n() {
        return Math.min(((PointF) this.f19895a).y, ((PointF) this.f19896b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: o */
    public boolean mo8173o(float f, float f2, float f3) {
        return C5127e.m8219d(this, f, f2, f3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: p */
    public float mo8172p() {
        return Math.min(((PointF) this.f19895a).x, ((PointF) this.f19896b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: q */
    public AbstractC5113b mo8171q() {
        return this.f19901g;
    }

    public String toString() {
        return "start --> " + this.f19895a.toString() + ",end --> " + this.f19896b.toString();
    }
}
