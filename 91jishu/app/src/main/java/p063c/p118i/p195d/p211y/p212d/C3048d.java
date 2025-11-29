package p063c.p118i.p195d.p211y.p212d;

/* renamed from: c.i.d.y.d.d */
/* loaded from: classes.dex */
final class C3048d {

    /* renamed from: a */
    private final int f12748a;

    /* renamed from: b */
    private final int f12749b;

    /* renamed from: c */
    private final int f12750c;

    /* renamed from: d */
    private final int f12751d;

    /* renamed from: e */
    private int f12752e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3048d(int i, int i2, int i3, int i4) {
        this.f12748a = i;
        this.f12749b = i2;
        this.f12750c = i3;
        this.f12751d = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15326a() {
        return this.f12750c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15325b() {
        return this.f12749b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15324c() {
        return this.f12752e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15323d() {
        return this.f12748a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m15322e() {
        return this.f12751d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m15321f() {
        return this.f12749b - this.f12748a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m15320g() {
        return m15319h(this.f12752e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m15319h(int i) {
        return i != -1 && this.f12750c == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m15318i(int i) {
        this.f12752e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m15317j() {
        this.f12752e = ((this.f12751d / 30) * 3) + (this.f12750c / 3);
    }

    public String toString() {
        return this.f12752e + "|" + this.f12751d;
    }
}
