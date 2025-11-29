package p063c.p118i.p195d.p211y.p212d;

/* renamed from: c.i.d.y.d.d */
/* loaded from: classes.dex */
final class C3030d {

    /* renamed from: a */
    private final int f12742a;

    /* renamed from: b */
    private final int f12743b;

    /* renamed from: c */
    private final int f12744c;

    /* renamed from: d */
    private final int f12745d;

    /* renamed from: e */
    private int f12746e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3030d(int i, int i2, int i3, int i4) {
        this.f12742a = i;
        this.f12743b = i2;
        this.f12744c = i3;
        this.f12745d = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo10383a() {
        return this.f12744c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo10384b() {
        return this.f12743b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10385c() {
        return this.f12746e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo10386d() {
        return this.f12742a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int mo10387e() {
        return this.f12745d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo10388f() {
        return this.f12743b - this.f12742a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean mo10389g() {
        return mo10390h(this.f12746e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean mo10390h(int i) {
        return i != -1 && this.f12744c == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo10391i(int i) {
        this.f12746e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo10392j() {
        this.f12746e = ((this.f12745d / 30) * 3) + (this.f12744c / 3);
    }

    public String toString() {
        return this.f12746e + "|" + this.f12745d;
    }
}
