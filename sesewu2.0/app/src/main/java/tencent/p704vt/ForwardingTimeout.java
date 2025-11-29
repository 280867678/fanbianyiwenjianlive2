package tencent.p704vt;

import java.util.concurrent.TimeUnit;

/* renamed from: tencent.vt.l */
/* loaded from: classes.dex */
public class ForwardingTimeout extends Timeout {

    /* renamed from: e */
    public Timeout f22798e;

    public ForwardingTimeout(Timeout zVar) {
        if (zVar != null) {
            this.f22798e = zVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: a */
    public Timeout mo2039a() {
        return this.f22798e.mo2039a();
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: b */
    public Timeout mo2038b() {
        return this.f22798e.mo2038b();
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: c */
    public long mo2037c() {
        return this.f22798e.mo2037c();
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: d */
    public Timeout mo2035d(long j) {
        return this.f22798e.mo2035d(j);
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: e */
    public boolean mo2036e() {
        return this.f22798e.mo2036e();
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: f */
    public void mo2034f() {
        this.f22798e.mo2034f();
    }

    @Override // tencent.p704vt.Timeout
    /* renamed from: g */
    public Timeout mo2033g(long j, TimeUnit timeUnit) {
        return this.f22798e.mo2033g(j, timeUnit);
    }
}
