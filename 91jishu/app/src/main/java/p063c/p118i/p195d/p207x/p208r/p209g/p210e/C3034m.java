package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

/* renamed from: c.i.d.x.r.g.e.m */
/* loaded from: classes.dex */
final class C3034m {

    /* renamed from: a */
    private int f12702a = 0;

    /* renamed from: b */
    private EnumC3035a f12703b = EnumC3035a.NUMERIC;

    /* renamed from: c.i.d.x.r.g.e.m$a */
    /* loaded from: classes.dex */
    private enum EnumC3035a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15400a() {
        return this.f12702a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15399b(int i) {
        this.f12702a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m15398c() {
        return this.f12703b == EnumC3035a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m15397d() {
        return this.f12703b == EnumC3035a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m15396e() {
        this.f12703b = EnumC3035a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m15395f() {
        this.f12703b = EnumC3035a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m15394g() {
        this.f12703b = EnumC3035a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m15393h(int i) {
        this.f12702a = i;
    }
}
