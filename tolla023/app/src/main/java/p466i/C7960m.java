package p466i;

import java.util.concurrent.TimeUnit;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.m */
/* loaded from: classes2.dex */
public class C7960m extends C7942d0 {

    /* renamed from: f */
    private C7942d0 f31131f;

    public C7960m(C7942d0 c7942d0) {
        C7603l.m1980e(c7942d0, "delegate");
        this.f31131f = c7942d0;
    }

    @Override // p466i.C7942d0
    /* renamed from: a */
    public C7942d0 mo623a() {
        return this.f31131f.mo623a();
    }

    @Override // p466i.C7942d0
    /* renamed from: b */
    public C7942d0 mo622b() {
        return this.f31131f.mo622b();
    }

    @Override // p466i.C7942d0
    /* renamed from: c */
    public long mo621c() {
        return this.f31131f.mo621c();
    }

    @Override // p466i.C7942d0
    /* renamed from: d */
    public C7942d0 mo620d(long j) {
        return this.f31131f.mo620d(j);
    }

    @Override // p466i.C7942d0
    /* renamed from: e */
    public boolean mo619e() {
        return this.f31131f.mo619e();
    }

    @Override // p466i.C7942d0
    /* renamed from: f */
    public void mo618f() {
        this.f31131f.mo618f();
    }

    @Override // p466i.C7942d0
    /* renamed from: g */
    public C7942d0 mo617g(long j, TimeUnit timeUnit) {
        C7603l.m1980e(timeUnit, "unit");
        return this.f31131f.mo617g(j, timeUnit);
    }

    @Override // p466i.C7942d0
    /* renamed from: h */
    public long mo616h() {
        return this.f31131f.mo616h();
    }

    /* renamed from: i */
    public final C7942d0 m615i() {
        return this.f31131f;
    }

    /* renamed from: j */
    public final C7960m m614j(C7942d0 c7942d0) {
        C7603l.m1980e(c7942d0, "delegate");
        this.f31131f = c7942d0;
        return this;
    }
}
