package p063c.p118i.p119a.p120a.p154n2.p161t;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.t.g */
/* loaded from: classes.dex */
final class C2376g implements AbstractC2319f {

    /* renamed from: a */
    private final C2372c f10126a;

    /* renamed from: b */
    private final long[] f10127b;

    /* renamed from: c */
    private final Map<String, C2375f> f10128c;

    /* renamed from: d */
    private final Map<String, C2373d> f10129d;

    /* renamed from: e */
    private final Map<String, String> f10130e;

    public C2376g(C2372c c2372c, Map<String, C2375f> map, Map<String, C2373d> map2, Map<String, String> map3) {
        this.f10126a = c2372c;
        this.f10129d = map2;
        this.f10130e = map3;
        this.f10128c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f10127b = c2372c.m17924j();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        int m17397d = C2476p0.m17397d(this.f10127b, j, false, false);
        if (m17397d < this.f10127b.length) {
            return m17397d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        return this.f10127b[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        return this.f10126a.m17926h(j, this.f10128c, this.f10129d, this.f10130e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return this.f10127b.length;
    }
}
