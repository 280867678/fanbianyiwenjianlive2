package h;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: classes.dex */
public class j extends z {

    /* renamed from: d  reason: collision with root package name */
    private z f12488d;

    public j(z zVar) {
        if (zVar != null) {
            this.f12488d = zVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final j a(z zVar) {
        if (zVar != null) {
            this.f12488d = zVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // h.z
    public z b(long j2, TimeUnit timeUnit) {
        return this.f12488d.b(j2, timeUnit);
    }

    @Override // h.z
    public long c() {
        return this.f12488d.c();
    }

    @Override // h.z
    public boolean d() {
        return this.f12488d.d();
    }

    @Override // h.z
    public void e() throws IOException {
        this.f12488d.e();
    }

    @Override // h.z
    public long f() {
        return this.f12488d.f();
    }

    public final z g() {
        return this.f12488d;
    }

    @Override // h.z
    public z b() {
        return this.f12488d.b();
    }

    @Override // h.z
    public z a(long j2) {
        return this.f12488d.a(j2);
    }

    @Override // h.z
    public z a() {
        return this.f12488d.a();
    }
}
