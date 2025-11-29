package com.huantansheng.easyphotos.models.puzzle.p326g;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5112a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b */
/* loaded from: classes.dex */
public class C5123b implements AbstractC5112a {

    /* renamed from: a */
    C5125c f19878a;

    /* renamed from: b */
    C5125c f19879b;

    /* renamed from: c */
    C5125c f19880c;

    /* renamed from: d */
    C5125c f19881d;

    /* renamed from: e */
    C5122a f19882e;

    /* renamed from: f */
    C5122a f19883f;

    /* renamed from: g */
    C5122a f19884g;

    /* renamed from: h */
    C5122a f19885h;

    /* renamed from: i */
    private PointF f19886i;

    /* renamed from: j */
    private float f19887j;

    /* renamed from: k */
    private float f19888k;

    /* renamed from: l */
    private float f19889l;

    /* renamed from: m */
    private float f19890m;

    /* renamed from: n */
    private float f19891n;

    /* renamed from: o */
    private Path f19892o;

    /* renamed from: p */
    private RectF f19893p;

    /* renamed from: q */
    private PointF[] f19894q;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b$a */
    /* loaded from: classes.dex */
    public static class C5124a implements Comparator<C5123b> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5123b c5123b, C5123b c5123b2) {
            C5122a c5122a = c5123b.f19882e;
            float f = ((PointF) c5122a).y;
            C5122a c5122a2 = c5123b2.f19882e;
            float f2 = ((PointF) c5122a2).y;
            if (f < f2) {
                return -1;
            }
            return (f != f2 || ((PointF) c5122a).x >= ((PointF) c5122a2).x) ? 1 : -1;
        }
    }

    public C5123b() {
        this.f19892o = new Path();
        this.f19893p = new RectF();
        PointF[] pointFArr = new PointF[2];
        this.f19894q = pointFArr;
        pointFArr[0] = new PointF();
        this.f19894q[1] = new PointF();
        this.f19882e = new C5122a();
        this.f19883f = new C5122a();
        this.f19884g = new C5122a();
        this.f19885h = new C5122a();
        this.f19886i = new PointF();
    }

    public C5123b(C5123b c5123b) {
        this();
        this.f19878a = c5123b.f19878a;
        this.f19879b = c5123b.f19879b;
        this.f19880c = c5123b.f19880c;
        this.f19881d = c5123b.f19881d;
        this.f19882e = c5123b.f19882e;
        this.f19883f = c5123b.f19883f;
        this.f19884g = c5123b.f19884g;
        this.f19885h = c5123b.f19885h;
        m8236r();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: a */
    public void mo8206a(float f) {
        this.f19891n = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: b */
    public void mo8205b(float f) {
        m8237q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: c */
    public List<AbstractC5113b> mo8204c() {
        return Arrays.asList(this.f19878a, this.f19879b, this.f19880c, this.f19881d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: d */
    public PointF mo8203d() {
        return new PointF(mo8193n(), mo8197j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: e */
    public Path mo8202e() {
        Path path;
        float f;
        float f2;
        this.f19892o.reset();
        float f3 = this.f19891n;
        if (f3 > 0.0f) {
            float m8213j = f3 / C5127e.m8213j(this.f19882e, this.f19883f);
            PointF pointF = this.f19886i;
            C5122a c5122a = this.f19882e;
            C5122a c5122a2 = this.f19883f;
            AbstractC5113b.EnumC5114a enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
            C5127e.m8211l(pointF, c5122a, c5122a2, enumC5114a, m8213j);
            this.f19886i.offset(this.f19887j, this.f19888k);
            Path path2 = this.f19892o;
            PointF pointF2 = this.f19886i;
            path2.moveTo(pointF2.x, pointF2.y);
            float m8213j2 = this.f19891n / C5127e.m8213j(this.f19882e, this.f19884g);
            PointF pointF3 = this.f19886i;
            C5122a c5122a3 = this.f19882e;
            C5122a c5122a4 = this.f19884g;
            AbstractC5113b.EnumC5114a enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
            C5127e.m8211l(pointF3, c5122a3, c5122a4, enumC5114a2, m8213j2);
            this.f19886i.offset(this.f19887j, this.f19888k);
            Path path3 = this.f19892o;
            C5122a c5122a5 = this.f19882e;
            float f4 = ((PointF) c5122a5).x + this.f19887j;
            float f5 = ((PointF) c5122a5).y + this.f19888k;
            PointF pointF4 = this.f19886i;
            path3.quadTo(f4, f5, pointF4.x, pointF4.y);
            C5127e.m8211l(this.f19886i, this.f19882e, this.f19884g, enumC5114a2, 1.0f - m8213j2);
            this.f19886i.offset(-this.f19889l, this.f19888k);
            Path path4 = this.f19892o;
            PointF pointF5 = this.f19886i;
            path4.lineTo(pointF5.x, pointF5.y);
            float m8213j3 = this.f19891n / C5127e.m8213j(this.f19884g, this.f19885h);
            C5127e.m8211l(this.f19886i, this.f19884g, this.f19885h, enumC5114a, m8213j3);
            this.f19886i.offset(-this.f19889l, this.f19888k);
            Path path5 = this.f19892o;
            C5122a c5122a6 = this.f19884g;
            float f6 = ((PointF) c5122a6).x - this.f19887j;
            float f7 = ((PointF) c5122a6).y + this.f19888k;
            PointF pointF6 = this.f19886i;
            path5.quadTo(f6, f7, pointF6.x, pointF6.y);
            C5127e.m8211l(this.f19886i, this.f19884g, this.f19885h, enumC5114a, 1.0f - m8213j3);
            this.f19886i.offset(-this.f19889l, -this.f19890m);
            Path path6 = this.f19892o;
            PointF pointF7 = this.f19886i;
            path6.lineTo(pointF7.x, pointF7.y);
            float m8213j4 = 1.0f - (this.f19891n / C5127e.m8213j(this.f19883f, this.f19885h));
            C5127e.m8211l(this.f19886i, this.f19883f, this.f19885h, enumC5114a2, m8213j4);
            this.f19886i.offset(-this.f19889l, -this.f19890m);
            Path path7 = this.f19892o;
            C5122a c5122a7 = this.f19885h;
            float f8 = ((PointF) c5122a7).x - this.f19889l;
            float f9 = ((PointF) c5122a7).y - this.f19888k;
            PointF pointF8 = this.f19886i;
            path7.quadTo(f8, f9, pointF8.x, pointF8.y);
            C5127e.m8211l(this.f19886i, this.f19883f, this.f19885h, enumC5114a2, 1.0f - m8213j4);
            this.f19886i.offset(this.f19887j, -this.f19890m);
            Path path8 = this.f19892o;
            PointF pointF9 = this.f19886i;
            path8.lineTo(pointF9.x, pointF9.y);
            float m8213j5 = 1.0f - (this.f19891n / C5127e.m8213j(this.f19882e, this.f19883f));
            C5127e.m8211l(this.f19886i, this.f19882e, this.f19883f, enumC5114a, m8213j5);
            this.f19886i.offset(this.f19887j, -this.f19890m);
            Path path9 = this.f19892o;
            C5122a c5122a8 = this.f19883f;
            float f10 = ((PointF) c5122a8).x + this.f19887j;
            float f11 = ((PointF) c5122a8).y - this.f19890m;
            PointF pointF10 = this.f19886i;
            path9.quadTo(f10, f11, pointF10.x, pointF10.y);
            C5127e.m8211l(this.f19886i, this.f19882e, this.f19883f, enumC5114a, 1.0f - m8213j5);
            this.f19886i.offset(this.f19887j, this.f19888k);
            path = this.f19892o;
            PointF pointF11 = this.f19886i;
            f = pointF11.x;
            f2 = pointF11.y;
        } else {
            Path path10 = this.f19892o;
            C5122a c5122a9 = this.f19882e;
            path10.moveTo(((PointF) c5122a9).x + this.f19887j, ((PointF) c5122a9).y + this.f19888k);
            Path path11 = this.f19892o;
            C5122a c5122a10 = this.f19884g;
            path11.lineTo(((PointF) c5122a10).x - this.f19889l, ((PointF) c5122a10).y + this.f19888k);
            Path path12 = this.f19892o;
            C5122a c5122a11 = this.f19885h;
            path12.lineTo(((PointF) c5122a11).x - this.f19889l, ((PointF) c5122a11).y - this.f19890m);
            Path path13 = this.f19892o;
            C5122a c5122a12 = this.f19883f;
            path13.lineTo(((PointF) c5122a12).x + this.f19887j, ((PointF) c5122a12).y - this.f19890m);
            path = this.f19892o;
            C5122a c5122a13 = this.f19882e;
            f = ((PointF) c5122a13).x + this.f19887j;
            f2 = ((PointF) c5122a13).y + this.f19888k;
        }
        path.lineTo(f, f2);
        return this.f19892o;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: f */
    public RectF mo8201f() {
        this.f19893p.set(mo8198i(), mo8195l(), mo8194m(), mo8192o());
        return this.f19893p;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: g */
    public boolean mo8200g(AbstractC5113b abstractC5113b) {
        return this.f19878a == abstractC5113b || this.f19879b == abstractC5113b || this.f19880c == abstractC5113b || this.f19881d == abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: h */
    public PointF[] mo8199h(AbstractC5113b abstractC5113b) {
        PointF pointF;
        float f;
        PointF pointF2;
        float f2;
        if (abstractC5113b != this.f19878a) {
            if (abstractC5113b == this.f19879b) {
                C5127e.m8211l(this.f19894q[0], this.f19882e, this.f19884g, abstractC5113b.mo8177k(), 0.25f);
                C5127e.m8211l(this.f19894q[1], this.f19882e, this.f19884g, abstractC5113b.mo8177k(), 0.75f);
                this.f19894q[0].offset(0.0f, this.f19888k);
                pointF = this.f19894q[1];
                f = this.f19888k;
            } else if (abstractC5113b != this.f19880c) {
                if (abstractC5113b == this.f19881d) {
                    C5127e.m8211l(this.f19894q[0], this.f19883f, this.f19885h, abstractC5113b.mo8177k(), 0.25f);
                    C5127e.m8211l(this.f19894q[1], this.f19883f, this.f19885h, abstractC5113b.mo8177k(), 0.75f);
                    this.f19894q[0].offset(0.0f, -this.f19890m);
                    pointF = this.f19894q[1];
                    f = -this.f19890m;
                }
                return this.f19894q;
            } else {
                C5127e.m8211l(this.f19894q[0], this.f19884g, this.f19885h, abstractC5113b.mo8177k(), 0.25f);
                C5127e.m8211l(this.f19894q[1], this.f19884g, this.f19885h, abstractC5113b.mo8177k(), 0.75f);
                this.f19894q[0].offset(-this.f19889l, 0.0f);
                pointF2 = this.f19894q[1];
                f2 = -this.f19889l;
            }
            pointF.offset(0.0f, f);
            return this.f19894q;
        }
        C5127e.m8211l(this.f19894q[0], this.f19882e, this.f19883f, abstractC5113b.mo8177k(), 0.25f);
        C5127e.m8211l(this.f19894q[1], this.f19882e, this.f19883f, abstractC5113b.mo8177k(), 0.75f);
        this.f19894q[0].offset(this.f19887j, 0.0f);
        pointF2 = this.f19894q[1];
        f2 = this.f19887j;
        pointF2.offset(f2, 0.0f);
        return this.f19894q;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: i */
    public float mo8198i() {
        return Math.min(((PointF) this.f19882e).x, ((PointF) this.f19883f).x) + this.f19887j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: j */
    public float mo8197j() {
        return (mo8195l() + mo8192o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: k */
    public boolean mo8196k(float f, float f2) {
        return C5127e.m8220c(this, f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: l */
    public float mo8195l() {
        return Math.min(((PointF) this.f19882e).y, ((PointF) this.f19884g).y) + this.f19888k;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: m */
    public float mo8194m() {
        return Math.max(((PointF) this.f19884g).x, ((PointF) this.f19885h).x) - this.f19889l;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: n */
    public float mo8193n() {
        return (mo8198i() + mo8194m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: o */
    public float mo8192o() {
        return Math.max(((PointF) this.f19883f).y, ((PointF) this.f19885h).y) - this.f19890m;
    }

    /* renamed from: p */
    public float m8238p() {
        return mo8192o() - mo8195l();
    }

    /* renamed from: q */
    public void m8237q(float f, float f2, float f3, float f4) {
        this.f19887j = f;
        this.f19888k = f2;
        this.f19889l = f3;
        this.f19890m = f4;
    }

    /* renamed from: r */
    public void m8236r() {
        C5127e.m8210m(this.f19882e, this.f19878a, this.f19879b);
        C5127e.m8210m(this.f19883f, this.f19878a, this.f19881d);
        C5127e.m8210m(this.f19884g, this.f19880c, this.f19879b);
        C5127e.m8210m(this.f19885h, this.f19880c, this.f19881d);
    }

    /* renamed from: s */
    public float m8235s() {
        return mo8194m() - mo8198i();
    }
}
