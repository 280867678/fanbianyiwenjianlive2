package p462i;

import java.util.concurrent.TimeUnit;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.l */
/* loaded from: classes2.dex */
public class C7566l extends C7545c0 {

    /* renamed from: f */
    private C7545c0 f27410f;

    public C7566l(C7545c0 c7545c0) {
        C7234l.m30617e(c7545c0, "delegate");
        this.f27410f = c7545c0;
    }

    @Override // p462i.C7545c0
    /* renamed from: a */
    public C7545c0 mo25950a() {
        return this.f27410f.mo25950a();
    }

    @Override // p462i.C7545c0
    /* renamed from: b */
    public C7545c0 mo25951b() {
        return this.f27410f.mo25951b();
    }

    @Override // p462i.C7545c0
    /* renamed from: c */
    public long mo25952c() {
        return this.f27410f.mo25952c();
    }

    @Override // p462i.C7545c0
    /* renamed from: d */
    public C7545c0 mo25953d(long j) {
        return this.f27410f.mo25953d(j);
    }

    @Override // p462i.C7545c0
    /* renamed from: e */
    public boolean mo25954e() {
        return this.f27410f.mo25954e();
    }

    @Override // p462i.C7545c0
    /* renamed from: f */
    public void mo25955f() {
        this.f27410f.mo25955f();
    }

    @Override // p462i.C7545c0
    /* renamed from: g */
    public C7545c0 mo25956g(long j, TimeUnit timeUnit) {
        C7234l.m30617e(timeUnit, "unit");
        return this.f27410f.mo25956g(j, timeUnit);
    }

    /* renamed from: i */
    public final C7545c0 mo26087i() {
        return this.f27410f;
    }

    /* renamed from: j */
    public final C7566l mo26088j(C7545c0 c7545c0) {
        C7234l.m30617e(c7545c0, "delegate");
        this.f27410f = c7545c0;
        return this;
    }
}
