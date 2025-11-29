package p063c.p120j.p121a.p122a.p144k2.p151o;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2144h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: c.j.a.a.k2.o.c */
/* loaded from: classes.dex */
public final class C2202c extends AbstractC2144h {

    /* renamed from: a */
    private final C2461b0 f9348a = new C2461b0();

    /* renamed from: b */
    private final C2459a0 f9349b = new C2459a0();

    /* renamed from: c */
    private C2491m0 f9350c;

    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2144h
    /* renamed from: b */
    protected C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer) {
        C2491m0 c2491m0 = this.f9350c;
        if (c2491m0 == null || c2141e.f9238i != c2491m0.m18491e()) {
            C2491m0 c2491m02 = new C2491m0(c2141e.f7759e);
            this.f9350c = c2491m02;
            c2491m02.m18495a(c2141e.f7759e - c2141e.f9238i);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f9348a.m18618N(array, limit);
        this.f9349b.m18636o(array, limit);
        this.f9349b.m18633r(39);
        long m18643h = (this.f9349b.m18643h(1) << 32) | this.f9349b.m18643h(32);
        this.f9349b.m18633r(20);
        int m18643h2 = this.f9349b.m18643h(12);
        int m18643h3 = this.f9349b.m18643h(8);
        C2134a.AbstractC2136b abstractC2136b = null;
        this.f9348a.m18615Q(14);
        if (m18643h3 == 0) {
            abstractC2136b = new C2206e();
        } else if (m18643h3 == 255) {
            abstractC2136b = C2199a.m19550n(this.f9348a, m18643h2, m18643h);
        } else if (m18643h3 == 4) {
            abstractC2136b = C2208f.m19539n(this.f9348a);
        } else if (m18643h3 == 5) {
            abstractC2136b = C2203d.m19546n(this.f9348a, m18643h, this.f9350c);
        } else if (m18643h3 == 6) {
            abstractC2136b = C2212g.m19525n(this.f9348a, m18643h, this.f9350c);
        }
        return abstractC2136b == null ? new C2134a(new C2134a.AbstractC2136b[0]) : new C2134a(abstractC2136b);
    }
}
