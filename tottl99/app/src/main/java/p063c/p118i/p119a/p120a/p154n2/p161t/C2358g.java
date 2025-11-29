package p063c.p118i.p119a.p120a.p154n2.p161t;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.t.g */
/* loaded from: classes.dex */
final class C2358g implements AbstractC2301f {

    /* renamed from: a */
    private final C2354c f10120a;

    /* renamed from: b */
    private final long[] f10121b;

    /* renamed from: c */
    private final Map<String, C2357f> f10122c;

    /* renamed from: d */
    private final Map<String, C2355d> f10123d;

    /* renamed from: e */
    private final Map<String, String> f10124e;

    public C2358g(C2354c c2354c, Map<String, C2357f> map, Map<String, C2355d> map2, Map<String, String> map3) {
        this.f10120a = c2354c;
        this.f10123d = map2;
        this.f10124e = map3;
        this.f10122c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f10121b = c2354c.mo8648j();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        int m11952d = C2458p0.m11952d(this.f10121b, j, false, false);
        if (m11952d < this.f10121b.length) {
            return m11952d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        return this.f10121b[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        return this.f10120a.mo8647h(j, this.f10122c, this.f10123d, this.f10124e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return this.f10121b.length;
    }
}
