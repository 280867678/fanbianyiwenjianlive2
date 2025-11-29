package com.huantansheng.easyphotos.models.puzzle.p327g;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5087a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b */
/* loaded from: classes.dex */
public class C5098b implements AbstractC5087a {

    /* renamed from: a */
    C5100c f19865a;

    /* renamed from: b */
    C5100c f19866b;

    /* renamed from: c */
    C5100c f19867c;

    /* renamed from: d */
    C5100c f19868d;

    /* renamed from: e */
    C5097a f19869e;

    /* renamed from: f */
    C5097a f19870f;

    /* renamed from: g */
    C5097a f19871g;

    /* renamed from: h */
    C5097a f19872h;

    /* renamed from: i */
    private PointF f19873i;

    /* renamed from: j */
    private float f19874j;

    /* renamed from: k */
    private float f19875k;

    /* renamed from: l */
    private float f19876l;

    /* renamed from: m */
    private float f19877m;

    /* renamed from: n */
    private float f19878n;

    /* renamed from: o */
    private Path f19879o;

    /* renamed from: p */
    private RectF f19880p;

    /* renamed from: q */
    private PointF[] f19881q;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b$a */
    /* loaded from: classes.dex */
    public static class C5099a implements Comparator<C5098b> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5098b c5098b, C5098b c5098b2) {
            C5097a c5097a = c5098b.f19869e;
            float f = ((PointF) c5097a).y;
            C5097a c5097a2 = c5098b2.f19869e;
            float f2 = ((PointF) c5097a2).y;
            if (f < f2) {
                return -1;
            }
            return (f != f2 || ((PointF) c5097a).x >= ((PointF) c5097a2).x) ? 1 : -1;
        }
    }

    public C5098b() {
        this.f19879o = new Path();
        this.f19880p = new RectF();
        PointF[] pointFArr = new PointF[2];
        this.f19881q = pointFArr;
        pointFArr[0] = new PointF();
        this.f19881q[1] = new PointF();
        this.f19869e = new C5097a();
        this.f19870f = new C5097a();
        this.f19871g = new C5097a();
        this.f19872h = new C5097a();
        this.f19873i = new PointF();
    }

    public C5098b(C5098b c5098b) {
        this();
        this.f19865a = c5098b.f19865a;
        this.f19866b = c5098b.f19866b;
        this.f19867c = c5098b.f19867c;
        this.f19868d = c5098b.f19868d;
        this.f19869e = c5098b.f19869e;
        this.f19870f = c5098b.f19870f;
        this.f19871g = c5098b.f19871g;
        this.f19872h = c5098b.f19872h;
        mo18617r();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: a */
    public void mo18540a(float f) {
        this.f19878n = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: b */
    public void mo18541b(float f) {
        mo18616q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: c */
    public List<AbstractC5088b> mo18542c() {
        return Arrays.asList(this.f19865a, this.f19866b, this.f19867c, this.f19868d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: d */
    public PointF mo18543d() {
        return new PointF(mo18553n(), mo18549j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: e */
    public Path mo18544e() {
        Path path;
        float f;
        float f2;
        this.f19879o.reset();
        float f3 = this.f19878n;
        if (f3 > 0.0f) {
            float m22980j = f3 / C5102e.m22980j(this.f19869e, this.f19870f);
            PointF pointF = this.f19873i;
            C5097a c5097a = this.f19869e;
            C5097a c5097a2 = this.f19870f;
            AbstractC5088b.EnumC5089a enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
            C5102e.m22982l(pointF, c5097a, c5097a2, enumC5089a, m22980j);
            this.f19873i.offset(this.f19874j, this.f19875k);
            Path path2 = this.f19879o;
            PointF pointF2 = this.f19873i;
            path2.moveTo(pointF2.x, pointF2.y);
            float m22980j2 = this.f19878n / C5102e.m22980j(this.f19869e, this.f19871g);
            PointF pointF3 = this.f19873i;
            C5097a c5097a3 = this.f19869e;
            C5097a c5097a4 = this.f19871g;
            AbstractC5088b.EnumC5089a enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
            C5102e.m22982l(pointF3, c5097a3, c5097a4, enumC5089a2, m22980j2);
            this.f19873i.offset(this.f19874j, this.f19875k);
            Path path3 = this.f19879o;
            C5097a c5097a5 = this.f19869e;
            float f4 = ((PointF) c5097a5).x + this.f19874j;
            float f5 = ((PointF) c5097a5).y + this.f19875k;
            PointF pointF4 = this.f19873i;
            path3.quadTo(f4, f5, pointF4.x, pointF4.y);
            C5102e.m22982l(this.f19873i, this.f19869e, this.f19871g, enumC5089a2, 1.0f - m22980j2);
            this.f19873i.offset(-this.f19876l, this.f19875k);
            Path path4 = this.f19879o;
            PointF pointF5 = this.f19873i;
            path4.lineTo(pointF5.x, pointF5.y);
            float m22980j3 = this.f19878n / C5102e.m22980j(this.f19871g, this.f19872h);
            C5102e.m22982l(this.f19873i, this.f19871g, this.f19872h, enumC5089a, m22980j3);
            this.f19873i.offset(-this.f19876l, this.f19875k);
            Path path5 = this.f19879o;
            C5097a c5097a6 = this.f19871g;
            float f6 = ((PointF) c5097a6).x - this.f19874j;
            float f7 = ((PointF) c5097a6).y + this.f19875k;
            PointF pointF6 = this.f19873i;
            path5.quadTo(f6, f7, pointF6.x, pointF6.y);
            C5102e.m22982l(this.f19873i, this.f19871g, this.f19872h, enumC5089a, 1.0f - m22980j3);
            this.f19873i.offset(-this.f19876l, -this.f19877m);
            Path path6 = this.f19879o;
            PointF pointF7 = this.f19873i;
            path6.lineTo(pointF7.x, pointF7.y);
            float m22980j4 = 1.0f - (this.f19878n / C5102e.m22980j(this.f19870f, this.f19872h));
            C5102e.m22982l(this.f19873i, this.f19870f, this.f19872h, enumC5089a2, m22980j4);
            this.f19873i.offset(-this.f19876l, -this.f19877m);
            Path path7 = this.f19879o;
            C5097a c5097a7 = this.f19872h;
            float f8 = ((PointF) c5097a7).x - this.f19876l;
            float f9 = ((PointF) c5097a7).y - this.f19875k;
            PointF pointF8 = this.f19873i;
            path7.quadTo(f8, f9, pointF8.x, pointF8.y);
            C5102e.m22982l(this.f19873i, this.f19870f, this.f19872h, enumC5089a2, 1.0f - m22980j4);
            this.f19873i.offset(this.f19874j, -this.f19877m);
            Path path8 = this.f19879o;
            PointF pointF9 = this.f19873i;
            path8.lineTo(pointF9.x, pointF9.y);
            float m22980j5 = 1.0f - (this.f19878n / C5102e.m22980j(this.f19869e, this.f19870f));
            C5102e.m22982l(this.f19873i, this.f19869e, this.f19870f, enumC5089a, m22980j5);
            this.f19873i.offset(this.f19874j, -this.f19877m);
            Path path9 = this.f19879o;
            C5097a c5097a8 = this.f19870f;
            float f10 = ((PointF) c5097a8).x + this.f19874j;
            float f11 = ((PointF) c5097a8).y - this.f19877m;
            PointF pointF10 = this.f19873i;
            path9.quadTo(f10, f11, pointF10.x, pointF10.y);
            C5102e.m22982l(this.f19873i, this.f19869e, this.f19870f, enumC5089a, 1.0f - m22980j5);
            this.f19873i.offset(this.f19874j, this.f19875k);
            path = this.f19879o;
            PointF pointF11 = this.f19873i;
            f = pointF11.x;
            f2 = pointF11.y;
        } else {
            Path path10 = this.f19879o;
            C5097a c5097a9 = this.f19869e;
            path10.moveTo(((PointF) c5097a9).x + this.f19874j, ((PointF) c5097a9).y + this.f19875k);
            Path path11 = this.f19879o;
            C5097a c5097a10 = this.f19871g;
            path11.lineTo(((PointF) c5097a10).x - this.f19876l, ((PointF) c5097a10).y + this.f19875k);
            Path path12 = this.f19879o;
            C5097a c5097a11 = this.f19872h;
            path12.lineTo(((PointF) c5097a11).x - this.f19876l, ((PointF) c5097a11).y - this.f19877m);
            Path path13 = this.f19879o;
            C5097a c5097a12 = this.f19870f;
            path13.lineTo(((PointF) c5097a12).x + this.f19874j, ((PointF) c5097a12).y - this.f19877m);
            path = this.f19879o;
            C5097a c5097a13 = this.f19869e;
            f = ((PointF) c5097a13).x + this.f19874j;
            f2 = ((PointF) c5097a13).y + this.f19875k;
        }
        path.lineTo(f, f2);
        return this.f19879o;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: f */
    public RectF mo18545f() {
        this.f19880p.set(mo18548i(), mo18551l(), mo18552m(), mo18554o());
        return this.f19880p;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: g */
    public boolean mo18546g(AbstractC5088b abstractC5088b) {
        return this.f19865a == abstractC5088b || this.f19866b == abstractC5088b || this.f19867c == abstractC5088b || this.f19868d == abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: h */
    public PointF[] mo18547h(AbstractC5088b abstractC5088b) {
        PointF pointF;
        float f;
        PointF pointF2;
        float f2;
        if (abstractC5088b != this.f19865a) {
            if (abstractC5088b == this.f19866b) {
                C5102e.m22982l(this.f19881q[0], this.f19869e, this.f19871g, abstractC5088b.mo18565k(), 0.25f);
                C5102e.m22982l(this.f19881q[1], this.f19869e, this.f19871g, abstractC5088b.mo18565k(), 0.75f);
                this.f19881q[0].offset(0.0f, this.f19875k);
                pointF = this.f19881q[1];
                f = this.f19875k;
            } else if (abstractC5088b != this.f19867c) {
                if (abstractC5088b == this.f19868d) {
                    C5102e.m22982l(this.f19881q[0], this.f19870f, this.f19872h, abstractC5088b.mo18565k(), 0.25f);
                    C5102e.m22982l(this.f19881q[1], this.f19870f, this.f19872h, abstractC5088b.mo18565k(), 0.75f);
                    this.f19881q[0].offset(0.0f, -this.f19877m);
                    pointF = this.f19881q[1];
                    f = -this.f19877m;
                }
                return this.f19881q;
            } else {
                C5102e.m22982l(this.f19881q[0], this.f19871g, this.f19872h, abstractC5088b.mo18565k(), 0.25f);
                C5102e.m22982l(this.f19881q[1], this.f19871g, this.f19872h, abstractC5088b.mo18565k(), 0.75f);
                this.f19881q[0].offset(-this.f19876l, 0.0f);
                pointF2 = this.f19881q[1];
                f2 = -this.f19876l;
            }
            pointF.offset(0.0f, f);
            return this.f19881q;
        }
        C5102e.m22982l(this.f19881q[0], this.f19869e, this.f19870f, abstractC5088b.mo18565k(), 0.25f);
        C5102e.m22982l(this.f19881q[1], this.f19869e, this.f19870f, abstractC5088b.mo18565k(), 0.75f);
        this.f19881q[0].offset(this.f19874j, 0.0f);
        pointF2 = this.f19881q[1];
        f2 = this.f19874j;
        pointF2.offset(f2, 0.0f);
        return this.f19881q;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: i */
    public float mo18548i() {
        return Math.min(((PointF) this.f19869e).x, ((PointF) this.f19870f).x) + this.f19874j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: j */
    public float mo18549j() {
        return (mo18551l() + mo18554o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: k */
    public boolean mo18550k(float f, float f2) {
        return C5102e.m22973c(this, f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: l */
    public float mo18551l() {
        return Math.min(((PointF) this.f19869e).y, ((PointF) this.f19871g).y) + this.f19875k;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: m */
    public float mo18552m() {
        return Math.max(((PointF) this.f19871g).x, ((PointF) this.f19872h).x) - this.f19876l;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: n */
    public float mo18553n() {
        return (mo18548i() + mo18552m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: o */
    public float mo18554o() {
        return Math.max(((PointF) this.f19870f).y, ((PointF) this.f19872h).y) - this.f19877m;
    }

    /* renamed from: p */
    public float mo18615p() {
        return mo18554o() - mo18551l();
    }

    /* renamed from: q */
    public void mo18616q(float f, float f2, float f3, float f4) {
        this.f19874j = f;
        this.f19875k = f2;
        this.f19876l = f3;
        this.f19877m = f4;
    }

    /* renamed from: r */
    public void mo18617r() {
        C5102e.m22983m(this.f19869e, this.f19865a, this.f19866b);
        C5102e.m22983m(this.f19870f, this.f19865a, this.f19868d);
        C5102e.m22983m(this.f19871g, this.f19867c, this.f19866b);
        C5102e.m22983m(this.f19872h, this.f19867c, this.f19868d);
    }

    /* renamed from: s */
    public float mo18618s() {
        return mo18552m() - mo18548i();
    }
}
