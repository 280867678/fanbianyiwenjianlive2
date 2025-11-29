package e.j.a.a.w0;

import e.j.a.a.d;
import e.j.a.a.u;

/* compiled from: StandaloneMediaClock.java */
/* loaded from: classes.dex */
public final class b0 implements q {

    /* renamed from: b  reason: collision with root package name */
    public final g f10833b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f10834c;

    /* renamed from: d  reason: collision with root package name */
    public long f10835d;

    /* renamed from: e  reason: collision with root package name */
    public long f10836e;

    /* renamed from: f  reason: collision with root package name */
    public u f10837f = u.f10620e;

    public b0(g gVar) {
        this.f10833b = gVar;
    }

    public void a() {
        if (!this.f10834c) {
            this.f10836e = this.f10833b.b();
            this.f10834c = true;
        }
    }

    @Override // e.j.a.a.w0.q
    public u b() {
        return this.f10837f;
    }

    public void c() {
        if (this.f10834c) {
            a(d());
            this.f10834c = false;
        }
    }

    @Override // e.j.a.a.w0.q
    public long d() {
        long j;
        long j2 = this.f10835d;
        if (!this.f10834c) {
            return j2;
        }
        long b2 = this.f10833b.b() - this.f10836e;
        u uVar = this.f10837f;
        if (uVar.f10621a == 1.0f) {
            j = d.a(b2);
        } else {
            j = uVar.a(b2);
        }
        return j2 + j;
    }

    public void a(long j) {
        this.f10835d = j;
        if (this.f10834c) {
            this.f10836e = this.f10833b.b();
        }
    }

    @Override // e.j.a.a.w0.q
    public u a(u uVar) {
        if (this.f10834c) {
            a(d());
        }
        this.f10837f = uVar;
        return uVar;
    }
}
