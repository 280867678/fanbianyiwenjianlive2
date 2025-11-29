package com.huantansheng.easyphotos.models.puzzle.p331g;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5185a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b */
/* loaded from: classes.dex */
public class C5196b implements AbstractC5185a {

    /* renamed from: a */
    C5198c f20051a;

    /* renamed from: b */
    C5198c f20052b;

    /* renamed from: c */
    C5198c f20053c;

    /* renamed from: d */
    C5198c f20054d;

    /* renamed from: e */
    C5195a f20055e;

    /* renamed from: f */
    C5195a f20056f;

    /* renamed from: g */
    C5195a f20057g;

    /* renamed from: h */
    C5195a f20058h;

    /* renamed from: i */
    private PointF f20059i;

    /* renamed from: j */
    private float f20060j;

    /* renamed from: k */
    private float f20061k;

    /* renamed from: l */
    private float f20062l;

    /* renamed from: m */
    private float f20063m;

    /* renamed from: n */
    private float f20064n;

    /* renamed from: o */
    private Path f20065o;

    /* renamed from: p */
    private RectF f20066p;

    /* renamed from: q */
    private PointF[] f20067q;

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.g.b$a */
    /* loaded from: classes.dex */
    public static class C5197a implements Comparator<C5196b> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5196b c5196b, C5196b c5196b2) {
            C5195a c5195a = c5196b.f20055e;
            float f = ((PointF) c5195a).y;
            C5195a c5195a2 = c5196b2.f20055e;
            float f2 = ((PointF) c5195a2).y;
            if (f < f2) {
                return -1;
            }
            return (f != f2 || ((PointF) c5195a).x >= ((PointF) c5195a2).x) ? 1 : -1;
        }
    }

    public C5196b() {
        this.f20065o = new Path();
        this.f20066p = new RectF();
        PointF[] pointFArr = new PointF[2];
        this.f20067q = pointFArr;
        pointFArr[0] = new PointF();
        this.f20067q[1] = new PointF();
        this.f20055e = new C5195a();
        this.f20056f = new C5195a();
        this.f20057g = new C5195a();
        this.f20058h = new C5195a();
        this.f20059i = new PointF();
    }

    public C5196b(C5196b c5196b) {
        this();
        this.f20051a = c5196b.f20051a;
        this.f20052b = c5196b.f20052b;
        this.f20053c = c5196b.f20053c;
        this.f20054d = c5196b.f20054d;
        this.f20055e = c5196b.f20055e;
        this.f20056f = c5196b.f20056f;
        this.f20057g = c5196b.f20057g;
        this.f20058h = c5196b.f20058h;
        m9146r();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: a */
    public void mo9116a(float f) {
        this.f20064n = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: b */
    public void mo9115b(float f) {
        m9147q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: c */
    public List<AbstractC5186b> mo9114c() {
        return Arrays.asList(this.f20051a, this.f20052b, this.f20053c, this.f20054d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: d */
    public PointF mo9113d() {
        return new PointF(mo9103n(), mo9107j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: e */
    public Path mo9112e() {
        Path path;
        float f;
        float f2;
        this.f20065o.reset();
        float f3 = this.f20064n;
        if (f3 > 0.0f) {
            float m9123j = f3 / C5200e.m9123j(this.f20055e, this.f20056f);
            PointF pointF = this.f20059i;
            C5195a c5195a = this.f20055e;
            C5195a c5195a2 = this.f20056f;
            AbstractC5186b.EnumC5187a enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
            C5200e.m9121l(pointF, c5195a, c5195a2, enumC5187a, m9123j);
            this.f20059i.offset(this.f20060j, this.f20061k);
            Path path2 = this.f20065o;
            PointF pointF2 = this.f20059i;
            path2.moveTo(pointF2.x, pointF2.y);
            float m9123j2 = this.f20064n / C5200e.m9123j(this.f20055e, this.f20057g);
            PointF pointF3 = this.f20059i;
            C5195a c5195a3 = this.f20055e;
            C5195a c5195a4 = this.f20057g;
            AbstractC5186b.EnumC5187a enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
            C5200e.m9121l(pointF3, c5195a3, c5195a4, enumC5187a2, m9123j2);
            this.f20059i.offset(this.f20060j, this.f20061k);
            Path path3 = this.f20065o;
            C5195a c5195a5 = this.f20055e;
            float f4 = ((PointF) c5195a5).x + this.f20060j;
            float f5 = ((PointF) c5195a5).y + this.f20061k;
            PointF pointF4 = this.f20059i;
            path3.quadTo(f4, f5, pointF4.x, pointF4.y);
            C5200e.m9121l(this.f20059i, this.f20055e, this.f20057g, enumC5187a2, 1.0f - m9123j2);
            this.f20059i.offset(-this.f20062l, this.f20061k);
            Path path4 = this.f20065o;
            PointF pointF5 = this.f20059i;
            path4.lineTo(pointF5.x, pointF5.y);
            float m9123j3 = this.f20064n / C5200e.m9123j(this.f20057g, this.f20058h);
            C5200e.m9121l(this.f20059i, this.f20057g, this.f20058h, enumC5187a, m9123j3);
            this.f20059i.offset(-this.f20062l, this.f20061k);
            Path path5 = this.f20065o;
            C5195a c5195a6 = this.f20057g;
            float f6 = ((PointF) c5195a6).x - this.f20060j;
            float f7 = ((PointF) c5195a6).y + this.f20061k;
            PointF pointF6 = this.f20059i;
            path5.quadTo(f6, f7, pointF6.x, pointF6.y);
            C5200e.m9121l(this.f20059i, this.f20057g, this.f20058h, enumC5187a, 1.0f - m9123j3);
            this.f20059i.offset(-this.f20062l, -this.f20063m);
            Path path6 = this.f20065o;
            PointF pointF7 = this.f20059i;
            path6.lineTo(pointF7.x, pointF7.y);
            float m9123j4 = 1.0f - (this.f20064n / C5200e.m9123j(this.f20056f, this.f20058h));
            C5200e.m9121l(this.f20059i, this.f20056f, this.f20058h, enumC5187a2, m9123j4);
            this.f20059i.offset(-this.f20062l, -this.f20063m);
            Path path7 = this.f20065o;
            C5195a c5195a7 = this.f20058h;
            float f8 = ((PointF) c5195a7).x - this.f20062l;
            float f9 = ((PointF) c5195a7).y - this.f20061k;
            PointF pointF8 = this.f20059i;
            path7.quadTo(f8, f9, pointF8.x, pointF8.y);
            C5200e.m9121l(this.f20059i, this.f20056f, this.f20058h, enumC5187a2, 1.0f - m9123j4);
            this.f20059i.offset(this.f20060j, -this.f20063m);
            Path path8 = this.f20065o;
            PointF pointF9 = this.f20059i;
            path8.lineTo(pointF9.x, pointF9.y);
            float m9123j5 = 1.0f - (this.f20064n / C5200e.m9123j(this.f20055e, this.f20056f));
            C5200e.m9121l(this.f20059i, this.f20055e, this.f20056f, enumC5187a, m9123j5);
            this.f20059i.offset(this.f20060j, -this.f20063m);
            Path path9 = this.f20065o;
            C5195a c5195a8 = this.f20056f;
            float f10 = ((PointF) c5195a8).x + this.f20060j;
            float f11 = ((PointF) c5195a8).y - this.f20063m;
            PointF pointF10 = this.f20059i;
            path9.quadTo(f10, f11, pointF10.x, pointF10.y);
            C5200e.m9121l(this.f20059i, this.f20055e, this.f20056f, enumC5187a, 1.0f - m9123j5);
            this.f20059i.offset(this.f20060j, this.f20061k);
            path = this.f20065o;
            PointF pointF11 = this.f20059i;
            f = pointF11.x;
            f2 = pointF11.y;
        } else {
            Path path10 = this.f20065o;
            C5195a c5195a9 = this.f20055e;
            path10.moveTo(((PointF) c5195a9).x + this.f20060j, ((PointF) c5195a9).y + this.f20061k);
            Path path11 = this.f20065o;
            C5195a c5195a10 = this.f20057g;
            path11.lineTo(((PointF) c5195a10).x - this.f20062l, ((PointF) c5195a10).y + this.f20061k);
            Path path12 = this.f20065o;
            C5195a c5195a11 = this.f20058h;
            path12.lineTo(((PointF) c5195a11).x - this.f20062l, ((PointF) c5195a11).y - this.f20063m);
            Path path13 = this.f20065o;
            C5195a c5195a12 = this.f20056f;
            path13.lineTo(((PointF) c5195a12).x + this.f20060j, ((PointF) c5195a12).y - this.f20063m);
            path = this.f20065o;
            C5195a c5195a13 = this.f20055e;
            f = ((PointF) c5195a13).x + this.f20060j;
            f2 = ((PointF) c5195a13).y + this.f20061k;
        }
        path.lineTo(f, f2);
        return this.f20065o;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: f */
    public RectF mo9111f() {
        this.f20066p.set(mo9108i(), mo9105l(), mo9104m(), mo9102o());
        return this.f20066p;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: g */
    public boolean mo9110g(AbstractC5186b abstractC5186b) {
        return this.f20051a == abstractC5186b || this.f20052b == abstractC5186b || this.f20053c == abstractC5186b || this.f20054d == abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: h */
    public PointF[] mo9109h(AbstractC5186b abstractC5186b) {
        PointF pointF;
        float f;
        PointF pointF2;
        float f2;
        if (abstractC5186b != this.f20051a) {
            if (abstractC5186b == this.f20052b) {
                C5200e.m9121l(this.f20067q[0], this.f20055e, this.f20057g, abstractC5186b.mo9087k(), 0.25f);
                C5200e.m9121l(this.f20067q[1], this.f20055e, this.f20057g, abstractC5186b.mo9087k(), 0.75f);
                this.f20067q[0].offset(0.0f, this.f20061k);
                pointF = this.f20067q[1];
                f = this.f20061k;
            } else if (abstractC5186b != this.f20053c) {
                if (abstractC5186b == this.f20054d) {
                    C5200e.m9121l(this.f20067q[0], this.f20056f, this.f20058h, abstractC5186b.mo9087k(), 0.25f);
                    C5200e.m9121l(this.f20067q[1], this.f20056f, this.f20058h, abstractC5186b.mo9087k(), 0.75f);
                    this.f20067q[0].offset(0.0f, -this.f20063m);
                    pointF = this.f20067q[1];
                    f = -this.f20063m;
                }
                return this.f20067q;
            } else {
                C5200e.m9121l(this.f20067q[0], this.f20057g, this.f20058h, abstractC5186b.mo9087k(), 0.25f);
                C5200e.m9121l(this.f20067q[1], this.f20057g, this.f20058h, abstractC5186b.mo9087k(), 0.75f);
                this.f20067q[0].offset(-this.f20062l, 0.0f);
                pointF2 = this.f20067q[1];
                f2 = -this.f20062l;
            }
            pointF.offset(0.0f, f);
            return this.f20067q;
        }
        C5200e.m9121l(this.f20067q[0], this.f20055e, this.f20056f, abstractC5186b.mo9087k(), 0.25f);
        C5200e.m9121l(this.f20067q[1], this.f20055e, this.f20056f, abstractC5186b.mo9087k(), 0.75f);
        this.f20067q[0].offset(this.f20060j, 0.0f);
        pointF2 = this.f20067q[1];
        f2 = this.f20060j;
        pointF2.offset(f2, 0.0f);
        return this.f20067q;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: i */
    public float mo9108i() {
        return Math.min(((PointF) this.f20055e).x, ((PointF) this.f20056f).x) + this.f20060j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: j */
    public float mo9107j() {
        return (mo9105l() + mo9102o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: k */
    public boolean mo9106k(float f, float f2) {
        return C5200e.m9130c(this, f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: l */
    public float mo9105l() {
        return Math.min(((PointF) this.f20055e).y, ((PointF) this.f20057g).y) + this.f20061k;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: m */
    public float mo9104m() {
        return Math.max(((PointF) this.f20057g).x, ((PointF) this.f20058h).x) - this.f20062l;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: n */
    public float mo9103n() {
        return (mo9108i() + mo9104m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: o */
    public float mo9102o() {
        return Math.max(((PointF) this.f20056f).y, ((PointF) this.f20058h).y) - this.f20063m;
    }

    /* renamed from: p */
    public float m9148p() {
        return mo9102o() - mo9105l();
    }

    /* renamed from: q */
    public void m9147q(float f, float f2, float f3, float f4) {
        this.f20060j = f;
        this.f20061k = f2;
        this.f20062l = f3;
        this.f20063m = f4;
    }

    /* renamed from: r */
    public void m9146r() {
        C5200e.m9120m(this.f20055e, this.f20051a, this.f20052b);
        C5200e.m9120m(this.f20056f, this.f20051a, this.f20054d);
        C5200e.m9120m(this.f20057g, this.f20053c, this.f20052b);
        C5200e.m9120m(this.f20058h, this.f20053c, this.f20054d);
    }

    /* renamed from: s */
    public float m9145s() {
        return mo9104m() - mo9108i();
    }
}
