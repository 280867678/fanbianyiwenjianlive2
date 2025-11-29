package p063c.p118i.p195d.p211y.p212d;

import p063c.p118i.p195d.C2929q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.h */
/* loaded from: classes.dex */
public final class C3036h extends C3035g {

    /* renamed from: c */
    private final boolean f12757c;

    public C3036h(C3029c c3029c, boolean z) {
        super(c3029c);
        this.f12757c = z;
    }

    /* renamed from: h */
    private void m14473h(C3027a c3027a) {
        C3029c mo10403a = mo10403a();
        C2929q mo10381h = this.f12757c ? mo10403a.mo10381h() : mo10403a.mo10382i();
        C2929q mo10375b = this.f12757c ? mo10403a.mo10375b() : mo10403a.mo10376c();
        int mo10407e = mo10407e((int) mo10375b.mo10151d());
        C3030d[] mo10406d = mo10406d();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int mo10407e2 = mo10407e((int) mo10381h.mo10151d()); mo10407e2 < mo10407e; mo10407e2++) {
            if (mo10406d[mo10407e2] != null) {
                C3030d c3030d = mo10406d[mo10407e2];
                c3030d.mo10392j();
                int mo10385c = c3030d.mo10385c() - i;
                if (mo10385c == 0) {
                    i2++;
                } else {
                    if (mo10385c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (c3030d.mo10385c() >= c3027a.mo10369c()) {
                        mo10406d[mo10407e2] = null;
                    }
                    i = c3030d.mo10385c();
                    i2 = 1;
                }
            }
        }
    }

    /* renamed from: l */
    private void m14474l(C3030d[] c3030dArr, C3027a c3027a) {
        for (int i = 0; i < c3030dArr.length; i++) {
            C3030d c3030d = c3030dArr[i];
            if (c3030dArr[i] != null) {
                int mo10387e = c3030d.mo10387e() % 30;
                int mo10385c = c3030d.mo10385c();
                if (mo10385c > c3027a.mo10369c()) {
                    c3030dArr[i] = null;
                } else {
                    if (!this.f12757c) {
                        mo10385c += 2;
                    }
                    int i2 = mo10385c % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && mo10387e + 1 != c3027a.mo10367a()) {
                                c3030dArr[i] = null;
                            }
                        } else if (mo10387e / 3 != c3027a.mo10368b() || mo10387e % 3 != c3027a.mo10370d()) {
                            c3030dArr[i] = null;
                        }
                    } else if ((mo10387e * 3) + 1 != c3027a.mo10371e()) {
                        c3030dArr[i] = null;
                    }
                }
            }
        }
    }

    /* renamed from: m */
    private void m14475m() {
        C3030d[] mo10406d;
        for (C3030d c3030d : mo10406d()) {
            if (c3030d != null) {
                c3030d.mo10392j();
            }
        }
    }

    /* renamed from: g */
    public void mo10410g(C3027a c3027a) {
        C3030d[] mo10406d = mo10406d();
        m14475m();
        m14474l(mo10406d, c3027a);
        C3029c mo10403a = mo10403a();
        C2929q mo10381h = this.f12757c ? mo10403a.mo10381h() : mo10403a.mo10382i();
        C2929q mo10375b = this.f12757c ? mo10403a.mo10375b() : mo10403a.mo10376c();
        int mo10407e = mo10407e((int) mo10381h.mo10151d());
        int mo10407e2 = mo10407e((int) mo10375b.mo10151d());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (mo10407e < mo10407e2) {
            if (mo10406d[mo10407e] != null) {
                C3030d c3030d = mo10406d[mo10407e];
                int mo10385c = c3030d.mo10385c() - i;
                if (mo10385c == 0) {
                    i2++;
                } else {
                    if (mo10385c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (mo10385c < 0 || c3030d.mo10385c() >= c3027a.mo10369c() || mo10385c > mo10407e) {
                        mo10406d[mo10407e] = null;
                    } else {
                        if (i3 > 2) {
                            mo10385c *= i3 - 2;
                        }
                        boolean z = mo10385c >= mo10407e;
                        for (int i4 = 1; i4 <= mo10385c && !z; i4++) {
                            z = mo10406d[mo10407e - i4] != null;
                        }
                        if (z) {
                            mo10406d[mo10407e] = null;
                        }
                    }
                    i = c3030d.mo10385c();
                    i2 = 1;
                }
            }
            mo10407e++;
        }
    }

    /* renamed from: i */
    public C3027a mo10411i() {
        C3030d[] mo10406d = mo10406d();
        C3028b c3028b = new C3028b();
        C3028b c3028b2 = new C3028b();
        C3028b c3028b3 = new C3028b();
        C3028b c3028b4 = new C3028b();
        for (C3030d c3030d : mo10406d) {
            if (c3030d != null) {
                c3030d.mo10392j();
                int mo10387e = c3030d.mo10387e() % 30;
                int mo10385c = c3030d.mo10385c();
                if (!this.f12757c) {
                    mo10385c += 2;
                }
                int i = mo10385c % 3;
                if (i == 0) {
                    c3028b2.mo10373b((mo10387e * 3) + 1);
                } else if (i == 1) {
                    c3028b4.mo10373b(mo10387e / 3);
                    c3028b3.mo10373b(mo10387e % 3);
                } else if (i == 2) {
                    c3028b.mo10373b(mo10387e + 1);
                }
            }
        }
        if (c3028b.mo10372a().length == 0 || c3028b2.mo10372a().length == 0 || c3028b3.mo10372a().length == 0 || c3028b4.mo10372a().length == 0 || c3028b.mo10372a()[0] <= 0 || c3028b2.mo10372a()[0] + c3028b3.mo10372a()[0] < 3 || c3028b2.mo10372a()[0] + c3028b3.mo10372a()[0] > 90) {
            return null;
        }
        C3027a c3027a = new C3027a(c3028b.mo10372a()[0], c3028b2.mo10372a()[0], c3028b3.mo10372a()[0], c3028b4.mo10372a()[0]);
        m14474l(mo10406d, c3027a);
        return c3027a;
    }

    /* renamed from: j */
    public int[] mo10412j() {
        C3030d[] mo10406d;
        int mo10385c;
        C3027a mo10411i = mo10411i();
        if (mo10411i == null) {
            return null;
        }
        m14473h(mo10411i);
        int mo10369c = mo10411i.mo10369c();
        int[] iArr = new int[mo10369c];
        for (C3030d c3030d : mo10406d()) {
            if (c3030d != null && (mo10385c = c3030d.mo10385c()) < mo10369c) {
                iArr[mo10385c] = iArr[mo10385c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: k */
    public boolean mo10413k() {
        return this.f12757c;
    }

    @Override // p063c.p118i.p195d.p211y.p212d.C3035g
    public String toString() {
        return "IsLeft: " + this.f12757c + '\n' + super.toString();
    }
}
