package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

/* renamed from: c.i.d.x.r.g.e.m */
/* loaded from: classes.dex */
final class C3016m {

    /* renamed from: a */
    private int f12696a = 0;

    /* renamed from: b */
    private EnumC3017a f12697b = EnumC3017a.NUMERIC;

    /* renamed from: c.i.d.x.r.g.e.m$a */
    /* loaded from: classes.dex */
    private enum EnumC3017a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo10334a() {
        return this.f12696a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo10335b(int i) {
        this.f12696a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo10336c() {
        return this.f12697b == EnumC3017a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo10337d() {
        return this.f12697b == EnumC3017a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo10338e() {
        this.f12697b = EnumC3017a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo10339f() {
        this.f12697b = EnumC3017a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo10340g() {
        this.f12697b = EnumC3017a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo10341h(int i) {
        this.f12696a = i;
    }
}
