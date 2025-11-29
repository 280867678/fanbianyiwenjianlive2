package com.huantansheng.easyphotos.models.puzzle.p327h;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5112a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a */
/* loaded from: classes.dex */
public class C5128a implements AbstractC5112a {

    /* renamed from: a */
    C5130b f19926a;

    /* renamed from: b */
    C5130b f19927b;

    /* renamed from: c */
    C5130b f19928c;

    /* renamed from: d */
    C5130b f19929d;

    /* renamed from: e */
    private Path f19930e = new Path();

    /* renamed from: f */
    private RectF f19931f = new RectF();

    /* renamed from: g */
    private PointF[] f19932g;

    /* renamed from: h */
    private float f19933h;

    /* renamed from: i */
    private float f19934i;

    /* renamed from: j */
    private float f19935j;

    /* renamed from: k */
    private float f19936k;

    /* renamed from: l */
    private float f19937l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a$a */
    /* loaded from: classes.dex */
    public static class C5129a implements Comparator<C5128a> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5128a c5128a, C5128a c5128a2) {
            if (c5128a.mo8195l() < c5128a2.mo8195l()) {
                return -1;
            }
            return (c5128a.mo8195l() != c5128a2.mo8195l() || c5128a.mo8198i() >= c5128a2.mo8198i()) ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5128a() {
        PointF[] pointFArr = new PointF[2];
        this.f19932g = pointFArr;
        pointFArr[0] = new PointF();
        this.f19932g[1] = new PointF();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5128a(C5128a c5128a) {
        PointF[] pointFArr = new PointF[2];
        this.f19932g = pointFArr;
        this.f19926a = c5128a.f19926a;
        this.f19927b = c5128a.f19927b;
        this.f19928c = c5128a.f19928c;
        this.f19929d = c5128a.f19929d;
        pointFArr[0] = new PointF();
        this.f19932g[1] = new PointF();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: a */
    public void mo8206a(float f) {
        this.f19937l = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: b */
    public void mo8205b(float f) {
        m8190q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: c */
    public List<AbstractC5113b> mo8204c() {
        return Arrays.asList(this.f19926a, this.f19927b, this.f19928c, this.f19929d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: d */
    public PointF mo8203d() {
        return new PointF(mo8193n(), mo8197j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: e */
    public Path mo8202e() {
        this.f19930e.reset();
        Path path = this.f19930e;
        RectF mo8201f = mo8201f();
        float f = this.f19937l;
        path.addRoundRect(mo8201f, f, f, Path.Direction.CCW);
        return this.f19930e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: f */
    public RectF mo8201f() {
        this.f19931f.set(mo8198i(), mo8195l(), mo8194m(), mo8192o());
        return this.f19931f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: g */
    public boolean mo8200g(AbstractC5113b abstractC5113b) {
        return this.f19926a == abstractC5113b || this.f19927b == abstractC5113b || this.f19928c == abstractC5113b || this.f19929d == abstractC5113b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: h */
    public PointF[] mo8199h(AbstractC5113b abstractC5113b) {
        PointF pointF;
        float mo8192o;
        if (abstractC5113b != this.f19926a) {
            if (abstractC5113b == this.f19927b) {
                this.f19932g[0].x = mo8198i() + (m8189r() / 4.0f);
                this.f19932g[0].y = mo8195l();
                this.f19932g[1].x = mo8198i() + ((m8189r() / 4.0f) * 3.0f);
                pointF = this.f19932g[1];
                mo8192o = mo8195l();
            } else if (abstractC5113b != this.f19928c) {
                if (abstractC5113b == this.f19929d) {
                    this.f19932g[0].x = mo8198i() + (m8189r() / 4.0f);
                    this.f19932g[0].y = mo8192o();
                    this.f19932g[1].x = mo8198i() + ((m8189r() / 4.0f) * 3.0f);
                    pointF = this.f19932g[1];
                    mo8192o = mo8192o();
                }
                return this.f19932g;
            } else {
                this.f19932g[0].x = mo8194m();
                this.f19932g[0].y = mo8195l() + (m8191p() / 4.0f);
                this.f19932g[1].x = mo8194m();
                pointF = this.f19932g[1];
            }
            pointF.y = mo8192o;
            return this.f19932g;
        }
        this.f19932g[0].x = mo8198i();
        this.f19932g[0].y = mo8195l() + (m8191p() / 4.0f);
        this.f19932g[1].x = mo8198i();
        pointF = this.f19932g[1];
        mo8192o = mo8195l() + ((m8191p() / 4.0f) * 3.0f);
        pointF.y = mo8192o;
        return this.f19932g;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: i */
    public float mo8198i() {
        return this.f19926a.mo8172p() + this.f19933h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: j */
    public float mo8197j() {
        return (mo8195l() + mo8192o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: k */
    public boolean mo8196k(float f, float f2) {
        return mo8201f().contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: l */
    public float mo8195l() {
        return this.f19927b.mo8174n() + this.f19934i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: m */
    public float mo8194m() {
        return this.f19928c.mo8180h() - this.f19935j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: n */
    public float mo8193n() {
        return (mo8198i() + mo8194m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5112a
    /* renamed from: o */
    public float mo8192o() {
        return this.f19929d.mo8183e() - this.f19936k;
    }

    /* renamed from: p */
    public float m8191p() {
        return mo8192o() - mo8195l();
    }

    /* renamed from: q */
    public void m8190q(float f, float f2, float f3, float f4) {
        this.f19933h = f;
        this.f19934i = f2;
        this.f19935j = f3;
        this.f19936k = f4;
    }

    /* renamed from: r */
    public float m8189r() {
        return mo8194m() - mo8198i();
    }
}
