package p063c.p120j.p121a.p122a.p156n2.p163t;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.t.g */
/* loaded from: classes.dex */
final class C2400g implements AbstractC2343f {

    /* renamed from: a */
    private final C2396c f10154a;

    /* renamed from: b */
    private final long[] f10155b;

    /* renamed from: c */
    private final Map<String, C2399f> f10156c;

    /* renamed from: d */
    private final Map<String, C2397d> f10157d;

    /* renamed from: e */
    private final Map<String, String> f10158e;

    public C2400g(C2396c c2396c, Map<String, C2399f> map, Map<String, C2397d> map2, Map<String, String> map3) {
        this.f10154a = c2396c;
        this.f10157d = map2;
        this.f10158e = map3;
        this.f10156c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f10155b = c2396c.m18931j();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        int m18404d = C2500p0.m18404d(this.f10155b, j, false, false);
        if (m18404d < this.f10155b.length) {
            return m18404d;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        return this.f10155b[i];
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        return this.f10154a.m18933h(j, this.f10156c, this.f10157d, this.f10158e);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return this.f10155b.length;
    }
}
