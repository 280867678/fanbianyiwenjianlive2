package okio;

import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class PushableTimeout extends Timeout {

    /* renamed from: e */
    public Timeout f42233e;

    /* renamed from: f */
    public boolean f42234f;

    /* renamed from: g */
    public long f42235g;

    /* renamed from: h */
    public long f42236h;

    /* renamed from: a */
    public void m2487a(Timeout timeout) {
        this.f42233e = timeout;
        this.f42234f = timeout.mo2422d();
        this.f42235g = this.f42234f ? timeout.mo2423c() : -1L;
        this.f42236h = timeout.mo2421f();
        timeout.mo2419a(Timeout.m2426a(this.f42236h, mo2421f()), TimeUnit.NANOSECONDS);
        if (this.f42234f && mo2422d()) {
            timeout.mo2420a(Math.min(mo2423c(), this.f42235g));
        } else if (mo2422d()) {
            timeout.mo2420a(mo2423c());
        }
    }

    /* renamed from: g */
    public void m2486g() {
        this.f42233e.mo2419a(this.f42236h, TimeUnit.NANOSECONDS);
        if (this.f42234f) {
            this.f42233e.mo2420a(this.f42235g);
        } else {
            this.f42233e.mo2427a();
        }
    }
}
