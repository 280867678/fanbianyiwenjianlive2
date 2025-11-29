package com.huantansheng.easyphotos.models.puzzle.p328h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.b */
/* loaded from: classes.dex */
class C5105b implements AbstractC5088b {

    /* renamed from: a */
    private PointF f19925a;

    /* renamed from: b */
    private PointF f19926b;

    /* renamed from: e */
    public AbstractC5088b.EnumC5089a f19929e;

    /* renamed from: f */
    C5105b f19930f;

    /* renamed from: g */
    C5105b f19931g;

    /* renamed from: h */
    private AbstractC5088b f19932h;

    /* renamed from: i */
    private AbstractC5088b f19933i;

    /* renamed from: c */
    private PointF f19927c = new PointF();

    /* renamed from: d */
    private PointF f19928d = new PointF();

    /* renamed from: j */
    private RectF f19934j = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5105b(PointF pointF, PointF pointF2) {
        AbstractC5088b.EnumC5089a enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
        this.f19929e = enumC5089a;
        this.f19925a = pointF;
        this.f19926b = pointF2;
        if (pointF.x == pointF2.x) {
            this.f19929e = AbstractC5088b.EnumC5089a.VERTICAL;
        } else if (pointF.y == pointF2.y) {
            this.f19929e = enumC5089a;
        } else {
            Log.d("StraightLine", "StraightLine: current only support two direction");
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: a */
    public void mo18555a(AbstractC5088b abstractC5088b) {
        this.f19932h = abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: b */
    public boolean mo18556b(float f, float f2) {
        if (this.f19929e == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            if (this.f19927c.y + f < this.f19933i.mo18559e() + f2 || this.f19927c.y + f > this.f19932h.mo18568n() - f2 || this.f19928d.y + f < this.f19933i.mo18559e() + f2 || this.f19928d.y + f > this.f19932h.mo18568n() - f2) {
                return false;
            }
            this.f19925a.y = this.f19927c.y + f;
            this.f19926b.y = this.f19928d.y + f;
            return true;
        } else if (this.f19927c.x + f < this.f19933i.mo18562h() + f2 || this.f19927c.x + f > this.f19932h.mo18570p() - f2 || this.f19928d.x + f < this.f19933i.mo18562h() + f2 || this.f19928d.x + f > this.f19932h.mo18570p() - f2) {
            return false;
        } else {
            this.f19925a.x = this.f19927c.x + f;
            this.f19926b.x = this.f19928d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: c */
    public AbstractC5088b mo18557c() {
        return this.f19933i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: d */
    public AbstractC5088b mo18558d() {
        return this.f19930f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: e */
    public float mo18559e() {
        return Math.max(this.f19925a.y, this.f19926b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: f */
    public void mo18560f() {
        this.f19927c.set(this.f19925a);
        this.f19928d.set(this.f19926b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: g */
    public void mo18561g(float f, float f2) {
        AbstractC5088b.EnumC5089a enumC5089a = this.f19929e;
        if (enumC5089a == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            C5105b c5105b = this.f19930f;
            if (c5105b != null) {
                this.f19925a.x = c5105b.mo18634r();
            }
            C5105b c5105b2 = this.f19931g;
            if (c5105b2 == null) {
                return;
            }
            this.f19926b.x = c5105b2.mo18634r();
        } else if (enumC5089a != AbstractC5088b.EnumC5089a.VERTICAL) {
        } else {
            C5105b c5105b3 = this.f19930f;
            if (c5105b3 != null) {
                this.f19925a.y = c5105b3.mo18634r();
            }
            C5105b c5105b4 = this.f19931g;
            if (c5105b4 == null) {
                return;
            }
            this.f19926b.y = c5105b4.mo18634r();
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: h */
    public float mo18562h() {
        return Math.max(this.f19925a.x, this.f19926b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: i */
    public PointF mo18563i() {
        return this.f19925a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: j */
    public void mo18564j(AbstractC5088b abstractC5088b) {
        this.f19933i = abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: k */
    public AbstractC5088b.EnumC5089a mo18565k() {
        return this.f19929e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: l */
    public PointF mo18566l() {
        return this.f19926b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: m */
    public AbstractC5088b mo18567m() {
        return this.f19932h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: n */
    public float mo18568n() {
        return Math.min(this.f19925a.y, this.f19926b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: o */
    public boolean mo18569o(float f, float f2, float f3) {
        AbstractC5088b.EnumC5089a enumC5089a = this.f19929e;
        if (enumC5089a == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            RectF rectF = this.f19934j;
            PointF pointF = this.f19925a;
            rectF.left = pointF.x;
            rectF.right = this.f19926b.x;
            float f4 = pointF.y;
            float f5 = f3 / 2.0f;
            rectF.top = f4 - f5;
            rectF.bottom = f4 + f5;
        } else if (enumC5089a == AbstractC5088b.EnumC5089a.VERTICAL) {
            RectF rectF2 = this.f19934j;
            PointF pointF2 = this.f19925a;
            rectF2.top = pointF2.y;
            rectF2.bottom = this.f19926b.y;
            float f6 = pointF2.x;
            float f7 = f3 / 2.0f;
            rectF2.left = f6 - f7;
            rectF2.right = f6 + f7;
        }
        return this.f19934j.contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: p */
    public float mo18570p() {
        return Math.min(this.f19925a.x, this.f19926b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5088b
    /* renamed from: q */
    public AbstractC5088b mo18571q() {
        return this.f19931g;
    }

    /* renamed from: r */
    public float mo18634r() {
        return this.f19929e == AbstractC5088b.EnumC5089a.HORIZONTAL ? this.f19925a.y : this.f19925a.x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo18635s(C5105b c5105b) {
        this.f19931g = c5105b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void mo18636t(C5105b c5105b) {
        this.f19930f = c5105b;
    }

    public String toString() {
        return "start --> " + this.f19925a.toString() + ",end --> " + this.f19926b.toString();
    }
}
