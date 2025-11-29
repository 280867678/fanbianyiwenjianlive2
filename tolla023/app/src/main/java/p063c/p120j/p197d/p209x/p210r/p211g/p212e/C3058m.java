package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

/* renamed from: c.j.d.x.r.g.e.m */
/* loaded from: classes.dex */
final class C3058m {

    /* renamed from: a */
    private int f12730a = 0;

    /* renamed from: b */
    private EnumC3059a f12731b = EnumC3059a.NUMERIC;

    /* renamed from: c.j.d.x.r.g.e.m$a */
    /* loaded from: classes.dex */
    private enum EnumC3059a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m16407a() {
        return this.f12730a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16406b(int i) {
        this.f12730a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m16405c() {
        return this.f12731b == EnumC3059a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m16404d() {
        return this.f12731b == EnumC3059a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m16403e() {
        this.f12731b = EnumC3059a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m16402f() {
        this.f12731b = EnumC3059a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m16401g() {
        this.f12731b = EnumC3059a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m16400h(int i) {
        this.f12730a = i;
    }
}
