package com.huantansheng.easyphotos.models.puzzle.p327g;

import android.graphics.PointF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.c */
/* loaded from: classes.dex */
public class C5100c implements AbstractC5088b {

    /* renamed from: a */
    C5097a f19882a;

    /* renamed from: b */
    C5097a f19883b;

    /* renamed from: c */
    private PointF f19884c = new PointF();

    /* renamed from: d */
    private PointF f19885d = new PointF();

    /* renamed from: e */
    public final AbstractC5088b.EnumC5089a f19886e;

    /* renamed from: f */
    C5100c f19887f;

    /* renamed from: g */
    C5100c f19888g;

    /* renamed from: h */
    AbstractC5088b f19889h;

    /* renamed from: i */
    AbstractC5088b f19890i;

    public C5100c(AbstractC5088b.EnumC5089a enumC5089a) {
        this.f19886e = enumC5089a;
    }

    public C5100c(C5097a c5097a, C5097a c5097a2, AbstractC5088b.EnumC5089a enumC5089a) {
        this.f19882a = c5097a;
        this.f19883b = c5097a2;
        this.f19886e = enumC5089a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: a */
    public void mo18555a(AbstractC5088b abstractC5088b) {
        this.f19889h = abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: b */
    public boolean mo18556b(float f, float f2) {
        if (this.f19886e == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            if (this.f19884c.y + f < this.f19890i.mo18559e() + f2 || this.f19884c.y + f > this.f19889h.mo18568n() - f2 || this.f19885d.y + f < this.f19890i.mo18559e() + f2 || this.f19885d.y + f > this.f19889h.mo18568n() - f2) {
                return false;
            }
            ((PointF) this.f19882a).y = this.f19884c.y + f;
            ((PointF) this.f19883b).y = this.f19885d.y + f;
            return true;
        } else if (this.f19884c.x + f < this.f19890i.mo18562h() + f2 || this.f19884c.x + f > this.f19889h.mo18570p() - f2 || this.f19885d.x + f < this.f19890i.mo18562h() + f2 || this.f19885d.x + f > this.f19889h.mo18570p() - f2) {
            return false;
        } else {
            ((PointF) this.f19882a).x = this.f19884c.x + f;
            ((PointF) this.f19883b).x = this.f19885d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: c */
    public AbstractC5088b mo18557c() {
        return this.f19890i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: d */
    public AbstractC5088b mo18558d() {
        return this.f19887f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: e */
    public float mo18559e() {
        return Math.max(((PointF) this.f19882a).y, ((PointF) this.f19883b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: f */
    public void mo18560f() {
        this.f19884c.set(this.f19882a);
        this.f19885d.set(this.f19883b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: g */
    public void mo18561g(float f, float f2) {
        C5102e.m22983m(this.f19882a, this, this.f19887f);
        C5102e.m22983m(this.f19883b, this, this.f19888g);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: h */
    public float mo18562h() {
        return Math.max(((PointF) this.f19882a).x, ((PointF) this.f19883b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: i */
    public PointF mo18563i() {
        return this.f19882a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: j */
    public void mo18564j(AbstractC5088b abstractC5088b) {
        this.f19890i = abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: k */
    public AbstractC5088b.EnumC5089a mo18565k() {
        return this.f19886e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: l */
    public PointF mo18566l() {
        return this.f19883b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: m */
    public AbstractC5088b mo18567m() {
        return this.f19889h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: n */
    public float mo18568n() {
        return Math.min(((PointF) this.f19882a).y, ((PointF) this.f19883b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: o */
    public boolean mo18569o(float f, float f2, float f3) {
        return C5102e.m22974d(this, f, f2, f3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: p */
    public float mo18570p() {
        return Math.min(((PointF) this.f19882a).x, ((PointF) this.f19883b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: q */
    public AbstractC5088b mo18571q() {
        return this.f19888g;
    }

    public String toString() {
        return "start --> " + this.f19882a.toString() + ",end --> " + this.f19883b.toString();
    }
}
