package e.j.a.a.r0.j0;

import e.j.a.a.m0.b;
import e.j.a.a.r0.j0.k.h;

/* compiled from: DashWrappingSegmentIndex.java */
/* loaded from: classes.dex */
public final class g implements f {

    /* renamed from: a  reason: collision with root package name */
    public final b f10012a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10013b;

    public g(b bVar, long j) {
        this.f10012a = bVar;
        this.f10013b = j;
    }

    @Override // e.j.a.a.r0.j0.f
    public long a(long j) {
        return this.f10012a.f9202e[(int) j] - this.f10013b;
    }

    @Override // e.j.a.a.r0.j0.f
    public boolean a() {
        return true;
    }

    @Override // e.j.a.a.r0.j0.f
    public long b() {
        return 0L;
    }

    @Override // e.j.a.a.r0.j0.f
    public h b(long j) {
        b bVar = this.f10012a;
        int i2 = (int) j;
        return new h(null, bVar.f9200c[i2], bVar.f9199b[i2]);
    }

    @Override // e.j.a.a.r0.j0.f
    public int c(long j) {
        return this.f10012a.f9198a;
    }

    @Override // e.j.a.a.r0.j0.f
    public long a(long j, long j2) {
        return this.f10012a.f9201d[(int) j];
    }

    @Override // e.j.a.a.r0.j0.f
    public long b(long j, long j2) {
        return this.f10012a.c(j + this.f10013b);
    }
}
