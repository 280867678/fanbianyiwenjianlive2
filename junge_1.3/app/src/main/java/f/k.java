package f;

import d.j.b.d;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class k extends z {

    /* renamed from: e  reason: collision with root package name */
    public z f3444e;

    public k(z zVar) {
        d.d(zVar, "delegate");
        this.f3444e = zVar;
    }

    @Override // f.z
    public z a() {
        return this.f3444e.a();
    }

    @Override // f.z
    public z b() {
        return this.f3444e.b();
    }

    @Override // f.z
    public long c() {
        return this.f3444e.c();
    }

    @Override // f.z
    public z d(long j) {
        return this.f3444e.d(j);
    }

    @Override // f.z
    public boolean e() {
        return this.f3444e.e();
    }

    @Override // f.z
    public void f() {
        this.f3444e.f();
    }

    @Override // f.z
    public z g(long j, TimeUnit timeUnit) {
        d.d(timeUnit, "unit");
        return this.f3444e.g(j, timeUnit);
    }
}
