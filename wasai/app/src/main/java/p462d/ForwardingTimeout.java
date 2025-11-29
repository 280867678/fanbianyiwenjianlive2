package p462d;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: d.i */
/* loaded from: classes2.dex */
public class ForwardingTimeout extends Timeout {

    /* renamed from: a */
    private Timeout f26235a;

    public ForwardingTimeout(Timeout tVar) {
        if (tVar != null) {
            this.f26235a = tVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final Timeout m268a() {
        return this.f26235a;
    }

    /* renamed from: a */
    public final ForwardingTimeout m267a(Timeout tVar) {
        if (tVar != null) {
            this.f26235a = tVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // p462d.Timeout
    /* renamed from: a */
    public Timeout mo177a(long j, TimeUnit timeUnit) {
        return this.f26235a.mo177a(j, timeUnit);
    }

    @Override // p462d.Timeout
    /* renamed from: s_ */
    public long mo181s_() {
        return this.f26235a.mo181s_();
    }

    @Override // p462d.Timeout
    /* renamed from: t_ */
    public boolean mo180t_() {
        return this.f26235a.mo180t_();
    }

    @Override // p462d.Timeout
    /* renamed from: d */
    public long mo183d() {
        return this.f26235a.mo183d();
    }

    @Override // p462d.Timeout
    /* renamed from: a */
    public Timeout mo178a(long j) {
        return this.f26235a.mo178a(j);
    }

    @Override // p462d.Timeout
    /* renamed from: u_ */
    public Timeout mo179u_() {
        return this.f26235a.mo179u_();
    }

    @Override // p462d.Timeout
    /* renamed from: f */
    public Timeout mo182f() {
        return this.f26235a.mo182f();
    }

    @Override // p462d.Timeout
    /* renamed from: g */
    public void mo176g() throws IOException {
        this.f26235a.mo176g();
    }
}
