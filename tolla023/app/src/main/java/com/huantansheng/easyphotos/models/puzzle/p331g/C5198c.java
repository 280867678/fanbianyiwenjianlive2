package com.huantansheng.easyphotos.models.puzzle.p331g;

import android.graphics.PointF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.c */
/* loaded from: classes.dex */
public class C5198c implements AbstractC5186b {

    /* renamed from: a */
    C5195a f20068a;

    /* renamed from: b */
    C5195a f20069b;

    /* renamed from: c */
    private PointF f20070c = new PointF();

    /* renamed from: d */
    private PointF f20071d = new PointF();

    /* renamed from: e */
    public final AbstractC5186b.EnumC5187a f20072e;

    /* renamed from: f */
    C5198c f20073f;

    /* renamed from: g */
    C5198c f20074g;

    /* renamed from: h */
    AbstractC5186b f20075h;

    /* renamed from: i */
    AbstractC5186b f20076i;

    public C5198c(AbstractC5186b.EnumC5187a enumC5187a) {
        this.f20072e = enumC5187a;
    }

    public C5198c(C5195a c5195a, C5195a c5195a2, AbstractC5186b.EnumC5187a enumC5187a) {
        this.f20068a = c5195a;
        this.f20069b = c5195a2;
        this.f20072e = enumC5187a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: a */
    public void mo9097a(AbstractC5186b abstractC5186b) {
        this.f20075h = abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: b */
    public boolean mo9096b(float f, float f2) {
        if (this.f20072e == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            if (this.f20070c.y + f < this.f20076i.mo9093e() + f2 || this.f20070c.y + f > this.f20075h.mo9084n() - f2 || this.f20071d.y + f < this.f20076i.mo9093e() + f2 || this.f20071d.y + f > this.f20075h.mo9084n() - f2) {
                return false;
            }
            ((PointF) this.f20068a).y = this.f20070c.y + f;
            ((PointF) this.f20069b).y = this.f20071d.y + f;
            return true;
        } else if (this.f20070c.x + f < this.f20076i.mo9090h() + f2 || this.f20070c.x + f > this.f20075h.mo9082p() - f2 || this.f20071d.x + f < this.f20076i.mo9090h() + f2 || this.f20071d.x + f > this.f20075h.mo9082p() - f2) {
            return false;
        } else {
            ((PointF) this.f20068a).x = this.f20070c.x + f;
            ((PointF) this.f20069b).x = this.f20071d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: c */
    public AbstractC5186b mo9095c() {
        return this.f20076i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: d */
    public AbstractC5186b mo9094d() {
        return this.f20073f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: e */
    public float mo9093e() {
        return Math.max(((PointF) this.f20068a).y, ((PointF) this.f20069b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: f */
    public void mo9092f() {
        this.f20070c.set(this.f20068a);
        this.f20071d.set(this.f20069b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: g */
    public void mo9091g(float f, float f2) {
        C5200e.m9120m(this.f20068a, this, this.f20073f);
        C5200e.m9120m(this.f20069b, this, this.f20074g);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: h */
    public float mo9090h() {
        return Math.max(((PointF) this.f20068a).x, ((PointF) this.f20069b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: i */
    public PointF mo9089i() {
        return this.f20068a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: j */
    public void mo9088j(AbstractC5186b abstractC5186b) {
        this.f20076i = abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: k */
    public AbstractC5186b.EnumC5187a mo9087k() {
        return this.f20072e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: l */
    public PointF mo9086l() {
        return this.f20069b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: m */
    public AbstractC5186b mo9085m() {
        return this.f20075h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: n */
    public float mo9084n() {
        return Math.min(((PointF) this.f20068a).y, ((PointF) this.f20069b).y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: o */
    public boolean mo9083o(float f, float f2, float f3) {
        return C5200e.m9129d(this, f, f2, f3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: p */
    public float mo9082p() {
        return Math.min(((PointF) this.f20068a).x, ((PointF) this.f20069b).x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: q */
    public AbstractC5186b mo9081q() {
        return this.f20074g;
    }

    public String toString() {
        return "start --> " + this.f20068a.toString() + ",end --> " + this.f20069b.toString();
    }
}
