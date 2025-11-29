package com.huantansheng.easyphotos.models.puzzle.p332h;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5185a;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a */
/* loaded from: classes.dex */
public class C5201a implements AbstractC5185a {

    /* renamed from: a */
    C5203b f20099a;

    /* renamed from: b */
    C5203b f20100b;

    /* renamed from: c */
    C5203b f20101c;

    /* renamed from: d */
    C5203b f20102d;

    /* renamed from: e */
    private Path f20103e = new Path();

    /* renamed from: f */
    private RectF f20104f = new RectF();

    /* renamed from: g */
    private PointF[] f20105g;

    /* renamed from: h */
    private float f20106h;

    /* renamed from: i */
    private float f20107i;

    /* renamed from: j */
    private float f20108j;

    /* renamed from: k */
    private float f20109k;

    /* renamed from: l */
    private float f20110l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.h.a$a */
    /* loaded from: classes.dex */
    public static class C5202a implements Comparator<C5201a> {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C5201a c5201a, C5201a c5201a2) {
            if (c5201a.mo9105l() < c5201a2.mo9105l()) {
                return -1;
            }
            return (c5201a.mo9105l() != c5201a2.mo9105l() || c5201a.mo9108i() >= c5201a2.mo9108i()) ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5201a() {
        PointF[] pointFArr = new PointF[2];
        this.f20105g = pointFArr;
        pointFArr[0] = new PointF();
        this.f20105g[1] = new PointF();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5201a(C5201a c5201a) {
        PointF[] pointFArr = new PointF[2];
        this.f20105g = pointFArr;
        this.f20099a = c5201a.f20099a;
        this.f20100b = c5201a.f20100b;
        this.f20101c = c5201a.f20101c;
        this.f20102d = c5201a.f20102d;
        pointFArr[0] = new PointF();
        this.f20105g[1] = new PointF();
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: a */
    public void mo9116a(float f) {
        this.f20110l = f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: b */
    public void mo9115b(float f) {
        m9100q(f, f, f, f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: c */
    public List<AbstractC5186b> mo9114c() {
        return Arrays.asList(this.f20099a, this.f20100b, this.f20101c, this.f20102d);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: d */
    public PointF mo9113d() {
        return new PointF(mo9103n(), mo9107j());
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: e */
    public Path mo9112e() {
        this.f20103e.reset();
        Path path = this.f20103e;
        RectF mo9111f = mo9111f();
        float f = this.f20110l;
        path.addRoundRect(mo9111f, f, f, Path.Direction.CCW);
        return this.f20103e;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: f */
    public RectF mo9111f() {
        this.f20104f.set(mo9108i(), mo9105l(), mo9104m(), mo9102o());
        return this.f20104f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: g */
    public boolean mo9110g(AbstractC5186b abstractC5186b) {
        return this.f20099a == abstractC5186b || this.f20100b == abstractC5186b || this.f20101c == abstractC5186b || this.f20102d == abstractC5186b;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: h */
    public PointF[] mo9109h(AbstractC5186b abstractC5186b) {
        PointF pointF;
        float mo9102o;
        if (abstractC5186b != this.f20099a) {
            if (abstractC5186b == this.f20100b) {
                this.f20105g[0].x = mo9108i() + (m9099r() / 4.0f);
                this.f20105g[0].y = mo9105l();
                this.f20105g[1].x = mo9108i() + ((m9099r() / 4.0f) * 3.0f);
                pointF = this.f20105g[1];
                mo9102o = mo9105l();
            } else if (abstractC5186b != this.f20101c) {
                if (abstractC5186b == this.f20102d) {
                    this.f20105g[0].x = mo9108i() + (m9099r() / 4.0f);
                    this.f20105g[0].y = mo9102o();
                    this.f20105g[1].x = mo9108i() + ((m9099r() / 4.0f) * 3.0f);
                    pointF = this.f20105g[1];
                    mo9102o = mo9102o();
                }
                return this.f20105g;
            } else {
                this.f20105g[0].x = mo9104m();
                this.f20105g[0].y = mo9105l() + (m9101p() / 4.0f);
                this.f20105g[1].x = mo9104m();
                pointF = this.f20105g[1];
            }
            pointF.y = mo9102o;
            return this.f20105g;
        }
        this.f20105g[0].x = mo9108i();
        this.f20105g[0].y = mo9105l() + (m9101p() / 4.0f);
        this.f20105g[1].x = mo9108i();
        pointF = this.f20105g[1];
        mo9102o = mo9105l() + ((m9101p() / 4.0f) * 3.0f);
        pointF.y = mo9102o;
        return this.f20105g;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: i */
    public float mo9108i() {
        return this.f20099a.mo9082p() + this.f20106h;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: j */
    public float mo9107j() {
        return (mo9105l() + mo9102o()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: k */
    public boolean mo9106k(float f, float f2) {
        return mo9111f().contains(f, f2);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: l */
    public float mo9105l() {
        return this.f20100b.mo9084n() + this.f20107i;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: m */
    public float mo9104m() {
        return this.f20101c.mo9090h() - this.f20108j;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: n */
    public float mo9103n() {
        return (mo9108i() + mo9104m()) / 2.0f;
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5185a
    /* renamed from: o */
    public float mo9102o() {
        return this.f20102d.mo9093e() - this.f20109k;
    }

    /* renamed from: p */
    public float m9101p() {
        return mo9102o() - mo9105l();
    }

    /* renamed from: q */
    public void m9100q(float f, float f2, float f3, float f4) {
        this.f20106h = f;
        this.f20107i = f2;
        this.f20108j = f3;
        this.f20109k = f4;
    }

    /* renamed from: r */
    public float m9099r() {
        return mo9104m() - mo9108i();
    }
}
