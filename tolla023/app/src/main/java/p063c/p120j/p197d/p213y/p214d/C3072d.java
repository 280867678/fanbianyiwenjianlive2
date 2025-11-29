package p063c.p120j.p197d.p213y.p214d;

/* renamed from: c.j.d.y.d.d */
/* loaded from: classes.dex */
final class C3072d {

    /* renamed from: a */
    private final int f12776a;

    /* renamed from: b */
    private final int f12777b;

    /* renamed from: c */
    private final int f12778c;

    /* renamed from: d */
    private final int f12779d;

    /* renamed from: e */
    private int f12780e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3072d(int i, int i2, int i3, int i4) {
        this.f12776a = i;
        this.f12777b = i2;
        this.f12778c = i3;
        this.f12779d = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m16333a() {
        return this.f12778c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m16332b() {
        return this.f12777b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16331c() {
        return this.f12780e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m16330d() {
        return this.f12776a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m16329e() {
        return this.f12779d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m16328f() {
        return this.f12777b - this.f12776a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m16327g() {
        return m16326h(this.f12780e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m16326h(int i) {
        return i != -1 && this.f12778c == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m16325i(int i) {
        this.f12780e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m16324j() {
        this.f12780e = ((this.f12779d / 30) * 3) + (this.f12778c / 3);
    }

    public String toString() {
        return this.f12780e + "|" + this.f12779d;
    }
}
