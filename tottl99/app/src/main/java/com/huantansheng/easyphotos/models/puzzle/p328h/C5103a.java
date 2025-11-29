package com.huantansheng.easyphotos.models.puzzle.p328h;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5087a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a */
/* loaded from: classes.dex */
public class C5103a implements AbstractC5087a {

    /* renamed from: a */
    C5105b f19913a;

    /* renamed from: b */
    C5105b f19914b;

    /* renamed from: c */
    C5105b f19915c;

    /* renamed from: d */
    C5105b f19916d;

    /* renamed from: e */
    private Path f19917e = new Path();

    /* renamed from: f */
    private RectF f19918f = new RectF();

    /* renamed from: g */
    private PointF[] f19919g;

    /* renamed from: h */
    private float f19920h;

    /* renamed from: i */
    private float f19921i;

    /* renamed from: j */
    private float f19922j;

    /* renamed from: k */
    private float f19923k;

    /* renamed from: l */
    private float f19924l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a$a */
    /* loaded from: classes.dex */
    public static class C5104a implements Comparator<C5103a> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5103a c5103a, C5103a c5103a2) {
            if (c5103a.mo18551l() < c5103a2.mo18551l()) {
                return -1;
            }
            return (c5103a.mo18551l() != c5103a2.mo18551l() || c5103a.mo18548i() >= c5103a2.mo18548i()) ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5103a() {
        PointF[] pointFArr = new PointF[2];
        this.f19919g = pointFArr;
        pointFArr[0] = new PointF();
        this.f19919g[1] = new PointF();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5103a(C5103a c5103a) {
        PointF[] pointFArr = new PointF[2];
        this.f19919g = pointFArr;
        this.f19913a = c5103a.f19913a;
        this.f19914b = c5103a.f19914b;
        this.f19915c = c5103a.f19915c;
        this.f19916d = c5103a.f19916d;
        pointFArr[0] = new PointF();
        this.f19919g[1] = new PointF();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: a */
    public void mo18540a(float f) {
        this.f19924l = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: b */
    public void mo18541b(float f) {
        mo18630q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: c */
    public List<AbstractC5088b> mo18542c() {
        return Arrays.asList(this.f19913a, this.f19914b, this.f19915c, this.f19916d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: d */
    public PointF mo18543d() {
        return new PointF(mo18553n(), mo18549j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: e */
    public Path mo18544e() {
        this.f19917e.reset();
        Path path = this.f19917e;
        RectF mo18545f = mo18545f();
        float f = this.f19924l;
        path.addRoundRect(mo18545f, f, f, Path.Direction.CCW);
        return this.f19917e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: f */
    public RectF mo18545f() {
        this.f19918f.set(mo18548i(), mo18551l(), mo18552m(), mo18554o());
        return this.f19918f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: g */
    public boolean mo18546g(AbstractC5088b abstractC5088b) {
        return this.f19913a == abstractC5088b || this.f19914b == abstractC5088b || this.f19915c == abstractC5088b || this.f19916d == abstractC5088b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: h */
    public PointF[] mo18547h(AbstractC5088b abstractC5088b) {
        PointF pointF;
        float mo18554o;
        if (abstractC5088b != this.f19913a) {
            if (abstractC5088b == this.f19914b) {
                this.f19919g[0].x = mo18548i() + (mo18631r() / 4.0f);
                this.f19919g[0].y = mo18551l();
                this.f19919g[1].x = mo18548i() + ((mo18631r() / 4.0f) * 3.0f);
                pointF = this.f19919g[1];
                mo18554o = mo18551l();
            } else if (abstractC5088b != this.f19915c) {
                if (abstractC5088b == this.f19916d) {
                    this.f19919g[0].x = mo18548i() + (mo18631r() / 4.0f);
                    this.f19919g[0].y = mo18554o();
                    this.f19919g[1].x = mo18548i() + ((mo18631r() / 4.0f) * 3.0f);
                    pointF = this.f19919g[1];
                    mo18554o = mo18554o();
                }
                return this.f19919g;
            } else {
                this.f19919g[0].x = mo18552m();
                this.f19919g[0].y = mo18551l() + (mo18629p() / 4.0f);
                this.f19919g[1].x = mo18552m();
                pointF = this.f19919g[1];
            }
            pointF.y = mo18554o;
            return this.f19919g;
        }
        this.f19919g[0].x = mo18548i();
        this.f19919g[0].y = mo18551l() + (mo18629p() / 4.0f);
        this.f19919g[1].x = mo18548i();
        pointF = this.f19919g[1];
        mo18554o = mo18551l() + ((mo18629p() / 4.0f) * 3.0f);
        pointF.y = mo18554o;
        return this.f19919g;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: i */
    public float mo18548i() {
        return this.f19913a.mo18570p() + this.f19920h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: j */
    public float mo18549j() {
        return (mo18551l() + mo18554o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: k */
    public boolean mo18550k(float f, float f2) {
        return mo18545f().contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: l */
    public float mo18551l() {
        return this.f19914b.mo18568n() + this.f19921i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: m */
    public float mo18552m() {
        return this.f19915c.mo18562h() - this.f19922j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: n */
    public float mo18553n() {
        return (mo18548i() + mo18552m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5087a
    /* renamed from: o */
    public float mo18554o() {
        return this.f19916d.mo18559e() - this.f19923k;
    }

    /* renamed from: p */
    public float mo18629p() {
        return mo18554o() - mo18551l();
    }

    /* renamed from: q */
    public void mo18630q(float f, float f2, float f3, float f4) {
        this.f19920h = f;
        this.f19921i = f2;
        this.f19922j = f3;
        this.f19923k = f4;
    }

    /* renamed from: r */
    public float mo18631r() {
        return mo18552m() - mo18548i();
    }
}
