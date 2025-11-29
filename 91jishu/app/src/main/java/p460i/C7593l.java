package p460i;

import java.util.concurrent.TimeUnit;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.l */
/* loaded from: classes2.dex */
public class C7593l extends C7572c0 {

    /* renamed from: f */
    private C7572c0 f30259f;

    public C7593l(C7572c0 c7572c0) {
        C7261l.m1863e(c7572c0, "delegate");
        this.f30259f = c7572c0;
    }

    @Override // p460i.C7572c0
    /* renamed from: a */
    public C7572c0 mo587a() {
        return this.f30259f.mo587a();
    }

    @Override // p460i.C7572c0
    /* renamed from: b */
    public C7572c0 mo586b() {
        return this.f30259f.mo586b();
    }

    @Override // p460i.C7572c0
    /* renamed from: c */
    public long mo585c() {
        return this.f30259f.mo585c();
    }

    @Override // p460i.C7572c0
    /* renamed from: d */
    public C7572c0 mo584d(long j) {
        return this.f30259f.mo584d(j);
    }

    @Override // p460i.C7572c0
    /* renamed from: e */
    public boolean mo583e() {
        return this.f30259f.mo583e();
    }

    @Override // p460i.C7572c0
    /* renamed from: f */
    public void mo582f() {
        this.f30259f.mo582f();
    }

    @Override // p460i.C7572c0
    /* renamed from: g */
    public C7572c0 mo581g(long j, TimeUnit timeUnit) {
        C7261l.m1863e(timeUnit, "unit");
        return this.f30259f.mo581g(j, timeUnit);
    }

    /* renamed from: i */
    public final C7572c0 m580i() {
        return this.f30259f;
    }

    /* renamed from: j */
    public final C7593l m579j(C7572c0 c7572c0) {
        C7261l.m1863e(c7572c0, "delegate");
        this.f30259f = c7572c0;
        return this;
    }
}
