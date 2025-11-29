package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: classes2.dex */
public class i extends y {
    private y e;

    public i(y yVar) {
        if (yVar != null) {
            this.e = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final i a(y yVar) {
        if (yVar != null) {
            this.e = yVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.y
    public y b(long j, TimeUnit timeUnit) {
        return this.e.b(j, timeUnit);
    }

    @Override // okio.y
    public long c() {
        return this.e.c();
    }

    @Override // okio.y
    public boolean d() {
        return this.e.d();
    }

    @Override // okio.y
    public void e() throws IOException {
        this.e.e();
    }

    @Override // okio.y
    public long f() {
        return this.e.f();
    }

    public final y g() {
        return this.e;
    }

    @Override // okio.y
    public y b() {
        return this.e.b();
    }

    @Override // okio.y
    public y a(long j) {
        return this.e.a(j);
    }

    @Override // okio.y
    public y a() {
        return this.e.a();
    }
}
