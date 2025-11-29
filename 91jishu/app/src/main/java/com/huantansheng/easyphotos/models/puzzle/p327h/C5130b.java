package com.huantansheng.easyphotos.models.puzzle.p327h;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.b */
/* loaded from: classes.dex */
class C5130b implements AbstractC5113b {

    /* renamed from: a */
    private PointF f19938a;

    /* renamed from: b */
    private PointF f19939b;

    /* renamed from: e */
    public AbstractC5113b.EnumC5114a f19942e;

    /* renamed from: f */
    C5130b f19943f;

    /* renamed from: g */
    C5130b f19944g;

    /* renamed from: h */
    private AbstractC5113b f19945h;

    /* renamed from: i */
    private AbstractC5113b f19946i;

    /* renamed from: c */
    private PointF f19940c = new PointF();

    /* renamed from: d */
    private PointF f19941d = new PointF();

    /* renamed from: j */
    private RectF f19947j = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5130b(PointF pointF, PointF pointF2) {
        AbstractC5113b.EnumC5114a enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
        this.f19942e = enumC5114a;
        this.f19938a = pointF;
        this.f19939b = pointF2;
        if (pointF.x == pointF2.x) {
            this.f19942e = AbstractC5113b.EnumC5114a.VERTICAL;
        } else if (pointF.y == pointF2.y) {
            this.f19942e = enumC5114a;
        } else {
            Log.d("StraightLine", "StraightLine: current only support two direction");
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: a */
    public void mo8187a(AbstractC5113b abstractC5113b) {
        this.f19945h = abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: b */
    public boolean mo8186b(float f, float f2) {
        if (this.f19942e == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            if (this.f19940c.y + f < this.f19946i.mo8183e() + f2 || this.f19940c.y + f > this.f19945h.mo8174n() - f2 || this.f19941d.y + f < this.f19946i.mo8183e() + f2 || this.f19941d.y + f > this.f19945h.mo8174n() - f2) {
                return false;
            }
            this.f19938a.y = this.f19940c.y + f;
            this.f19939b.y = this.f19941d.y + f;
            return true;
        } else if (this.f19940c.x + f < this.f19946i.mo8180h() + f2 || this.f19940c.x + f > this.f19945h.mo8172p() - f2 || this.f19941d.x + f < this.f19946i.mo8180h() + f2 || this.f19941d.x + f > this.f19945h.mo8172p() - f2) {
            return false;
        } else {
            this.f19938a.x = this.f19940c.x + f;
            this.f19939b.x = this.f19941d.x + f;
            return true;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: c */
    public AbstractC5113b mo8185c() {
        return this.f19946i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: d */
    public AbstractC5113b mo8184d() {
        return this.f19943f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: e */
    public float mo8183e() {
        return Math.max(this.f19938a.y, this.f19939b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: f */
    public void mo8182f() {
        this.f19940c.set(this.f19938a);
        this.f19941d.set(this.f19939b);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: g */
    public void mo8181g(float f, float f2) {
        AbstractC5113b.EnumC5114a enumC5114a = this.f19942e;
        if (enumC5114a == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            C5130b c5130b = this.f19943f;
            if (c5130b != null) {
                this.f19938a.x = c5130b.m8170r();
            }
            C5130b c5130b2 = this.f19944g;
            if (c5130b2 == null) {
                return;
            }
            this.f19939b.x = c5130b2.m8170r();
        } else if (enumC5114a != AbstractC5113b.EnumC5114a.VERTICAL) {
        } else {
            C5130b c5130b3 = this.f19943f;
            if (c5130b3 != null) {
                this.f19938a.y = c5130b3.m8170r();
            }
            C5130b c5130b4 = this.f19944g;
            if (c5130b4 == null) {
                return;
            }
            this.f19939b.y = c5130b4.m8170r();
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: h */
    public float mo8180h() {
        return Math.max(this.f19938a.x, this.f19939b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: i */
    public PointF mo8179i() {
        return this.f19938a;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: j */
    public void mo8178j(AbstractC5113b abstractC5113b) {
        this.f19946i = abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: k */
    public AbstractC5113b.EnumC5114a mo8177k() {
        return this.f19942e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: l */
    public PointF mo8176l() {
        return this.f19939b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: m */
    public AbstractC5113b mo8175m() {
        return this.f19945h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: n */
    public float mo8174n() {
        return Math.min(this.f19938a.y, this.f19939b.y);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: o */
    public boolean mo8173o(float f, float f2, float f3) {
        AbstractC5113b.EnumC5114a enumC5114a = this.f19942e;
        if (enumC5114a == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            RectF rectF = this.f19947j;
            PointF pointF = this.f19938a;
            rectF.left = pointF.x;
            rectF.right = this.f19939b.x;
            float f4 = pointF.y;
            float f5 = f3 / 2.0f;
            rectF.top = f4 - f5;
            rectF.bottom = f4 + f5;
        } else if (enumC5114a == AbstractC5113b.EnumC5114a.VERTICAL) {
            RectF rectF2 = this.f19947j;
            PointF pointF2 = this.f19938a;
            rectF2.top = pointF2.y;
            rectF2.bottom = this.f19939b.y;
            float f6 = pointF2.x;
            float f7 = f3 / 2.0f;
            rectF2.left = f6 - f7;
            rectF2.right = f6 + f7;
        }
        return this.f19947j.contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: p */
    public float mo8172p() {
        return Math.min(this.f19938a.x, this.f19939b.x);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5113b
    /* renamed from: q */
    public AbstractC5113b mo8171q() {
        return this.f19944g;
    }

    /* renamed from: r */
    public float m8170r() {
        return this.f19942e == AbstractC5113b.EnumC5114a.HORIZONTAL ? this.f19938a.y : this.f19938a.x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m8169s(C5130b c5130b) {
        this.f19944g = c5130b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m8168t(C5130b c5130b) {
        this.f19943f = c5130b;
    }

    public String toString() {
        return "start --> " + this.f19938a.toString() + ",end --> " + this.f19939b.toString();
    }
}
