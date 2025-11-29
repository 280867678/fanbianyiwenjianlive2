package com.huantansheng.easyphotos.models.puzzle.p332h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.b */
/* loaded from: classes.dex */
class C5203b implements AbstractC5186b {

    /* renamed from: a */
    private PointF f20111a;

    /* renamed from: b */
    private PointF f20112b;

    /* renamed from: e */
    public AbstractC5186b.EnumC5187a f20115e;

    /* renamed from: f */
    C5203b f20116f;

    /* renamed from: g */
    C5203b f20117g;

    /* renamed from: h */
    private AbstractC5186b f20118h;

    /* renamed from: i */
    private AbstractC5186b f20119i;

    /* renamed from: c */
    private PointF f20113c = new PointF();

    /* renamed from: d */
    private PointF f20114d = new PointF();

    /* renamed from: j */
    private RectF f20120j = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5203b(PointF pointF, PointF pointF2) {
        AbstractC5186b.EnumC5187a enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
        this.f20115e = enumC5187a;
        this.f20111a = pointF;
        this.f20112b = pointF2;
        if (pointF.x == pointF2.x) {
            this.f20115e = AbstractC5186b.EnumC5187a.VERTICAL;
        } else if (pointF.y == pointF2.y) {
            this.f20115e = enumC5187a;
        } else {
            Log.d("StraightLine", "StraightLine: current only support two direction");
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: a */
    public void mo9097a(AbstractC5186b abstractC5186b) {
        this.f20118h = abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: b */
    public boolean mo9096b(float f, float f2) {
        if (this.f20115e == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            if (this.f20113c.y + f < this.f20119i.mo9093e() + f2 || this.f20113c.y + f > this.f20118h.mo9084n() - f2 || this.f20114d.y + f < this.f20119i.mo9093e() + f2 || this.f20114d.y + f > this.f20118h.mo9084n() - f2) {
                return false;
            }
            this.f20111a.y = this.f20113c.y + f;
            this.f20112b.y = this.f20114d.y + f;
            return true;
        } else if (this.f20113c.x + f < this.f20119i.mo9090h() + f2 || this.f20113c.x + f > this.f20118h.mo9082p() - f2 || this.f20114d.x + f < this.f20119i.mo9090h() + f2 || this.f20114d.x + f > this.f20118h.mo9082p() - f2) {
            return false;
        } else {
            this.f20111a.x = this.f20113c.x + f;
            this.f20112b.x = this.f20114d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: c */
    public AbstractC5186b mo9095c() {
        return this.f20119i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: d */
    public AbstractC5186b mo9094d() {
        return this.f20116f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: e */
    public float mo9093e() {
        return Math.max(this.f20111a.y, this.f20112b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: f */
    public void mo9092f() {
        this.f20113c.set(this.f20111a);
        this.f20114d.set(this.f20112b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: g */
    public void mo9091g(float f, float f2) {
        AbstractC5186b.EnumC5187a enumC5187a = this.f20115e;
        if (enumC5187a == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            C5203b c5203b = this.f20116f;
            if (c5203b != null) {
                this.f20111a.x = c5203b.m9080r();
            }
            C5203b c5203b2 = this.f20117g;
            if (c5203b2 == null) {
                return;
            }
            this.f20112b.x = c5203b2.m9080r();
        } else if (enumC5187a != AbstractC5186b.EnumC5187a.VERTICAL) {
        } else {
            C5203b c5203b3 = this.f20116f;
            if (c5203b3 != null) {
                this.f20111a.y = c5203b3.m9080r();
            }
            C5203b c5203b4 = this.f20117g;
            if (c5203b4 == null) {
                return;
            }
            this.f20112b.y = c5203b4.m9080r();
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: h */
    public float mo9090h() {
        return Math.max(this.f20111a.x, this.f20112b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: i */
    public PointF mo9089i() {
        return this.f20111a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: j */
    public void mo9088j(AbstractC5186b abstractC5186b) {
        this.f20119i = abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: k */
    public AbstractC5186b.EnumC5187a mo9087k() {
        return this.f20115e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: l */
    public PointF mo9086l() {
        return this.f20112b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: m */
    public AbstractC5186b mo9085m() {
        return this.f20118h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: n */
    public float mo9084n() {
        return Math.min(this.f20111a.y, this.f20112b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: o */
    public boolean mo9083o(float f, float f2, float f3) {
        AbstractC5186b.EnumC5187a enumC5187a = this.f20115e;
        if (enumC5187a == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            RectF rectF = this.f20120j;
            PointF pointF = this.f20111a;
            rectF.left = pointF.x;
            rectF.right = this.f20112b.x;
            float f4 = pointF.y;
            float f5 = f3 / 2.0f;
            rectF.top = f4 - f5;
            rectF.bottom = f4 + f5;
        } else if (enumC5187a == AbstractC5186b.EnumC5187a.VERTICAL) {
            RectF rectF2 = this.f20120j;
            PointF pointF2 = this.f20111a;
            rectF2.top = pointF2.y;
            rectF2.bottom = this.f20112b.y;
            float f6 = pointF2.x;
            float f7 = f3 / 2.0f;
            rectF2.left = f6 - f7;
            rectF2.right = f6 + f7;
        }
        return this.f20120j.contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: p */
    public float mo9082p() {
        return Math.min(this.f20111a.x, this.f20112b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5186b
    /* renamed from: q */
    public AbstractC5186b mo9081q() {
        return this.f20117g;
    }

    /* renamed from: r */
    public float m9080r() {
        return this.f20115e == AbstractC5186b.EnumC5187a.HORIZONTAL ? this.f20111a.y : this.f20111a.x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m9079s(C5203b c5203b) {
        this.f20117g = c5203b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m9078t(C5203b c5203b) {
        this.f20116f = c5203b;
    }

    public String toString() {
        return "start --> " + this.f20111a.toString() + ",end --> " + this.f20112b.toString();
    }
}
