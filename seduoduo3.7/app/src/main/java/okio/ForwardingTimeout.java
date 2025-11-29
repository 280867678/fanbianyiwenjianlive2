package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class ForwardingTimeout extends Timeout {

    /* renamed from: e */
    public Timeout f42193e;

    public ForwardingTimeout(Timeout timeout) {
        if (timeout != null) {
            this.f42193e = timeout;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final ForwardingTimeout m2517a(Timeout timeout) {
        if (timeout != null) {
            this.f42193e = timeout;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.Timeout
    /* renamed from: b */
    public Timeout mo2424b() {
        return this.f42193e.mo2424b();
    }

    @Override // okio.Timeout
    /* renamed from: c */
    public long mo2423c() {
        return this.f42193e.mo2423c();
    }

    @Override // okio.Timeout
    /* renamed from: d */
    public boolean mo2422d() {
        return this.f42193e.mo2422d();
    }

    @Override // okio.Timeout
    /* renamed from: e */
    public void mo2418e() throws IOException {
        this.f42193e.mo2418e();
    }

    @Override // okio.Timeout
    /* renamed from: f */
    public long mo2421f() {
        return this.f42193e.mo2421f();
    }

    /* renamed from: g */
    public final Timeout m2516g() {
        return this.f42193e;
    }

    @Override // okio.Timeout
    /* renamed from: a */
    public Timeout mo2419a(long j, TimeUnit timeUnit) {
        return this.f42193e.mo2419a(j, timeUnit);
    }

    @Override // okio.Timeout
    /* renamed from: a */
    public Timeout mo2420a(long j) {
        return this.f42193e.mo2420a(j);
    }

    @Override // okio.Timeout
    /* renamed from: a */
    public Timeout mo2427a() {
        return this.f42193e.mo2427a();
    }
}
