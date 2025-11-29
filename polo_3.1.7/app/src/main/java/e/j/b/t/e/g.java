package e.j.b.t.e;

import e.j.b.k;

/* compiled from: DetectionResultRowIndicatorColumn.java */
/* loaded from: classes.dex */
public final class g extends f {

    /* renamed from: c  reason: collision with root package name */
    public final boolean f11287c;

    public g(c cVar, boolean z) {
        super(cVar);
        this.f11287c = z;
    }

    public void a(a aVar) {
        d[] b2 = b();
        f();
        a(b2, aVar);
        c a2 = a();
        k g2 = this.f11287c ? a2.g() : a2.h();
        k a3 = this.f11287c ? a2.a() : a2.b();
        int c2 = c((int) g2.b());
        int c3 = c((int) a3.b());
        int i2 = -1;
        int i3 = 0;
        int i4 = 1;
        while (c2 < c3) {
            if (b2[c2] != null) {
                d dVar = b2[c2];
                int c4 = dVar.c() - i2;
                if (c4 == 0) {
                    i3++;
                } else {
                    if (c4 == 1) {
                        i4 = Math.max(i4, i3);
                        i2 = dVar.c();
                    } else if (c4 < 0 || dVar.c() >= aVar.c() || c4 > c2) {
                        b2[c2] = null;
                    } else {
                        if (i4 > 2) {
                            c4 *= i4 - 2;
                        }
                        boolean z = c4 >= c2;
                        for (int i5 = 1; i5 <= c4 && !z; i5++) {
                            z = b2[c2 - i5] != null;
                        }
                        if (z) {
                            b2[c2] = null;
                        } else {
                            i2 = dVar.c();
                        }
                    }
                    i3 = 1;
                }
            }
            c2++;
        }
    }

    public final void b(a aVar) {
        c a2 = a();
        k g2 = this.f11287c ? a2.g() : a2.h();
        k a3 = this.f11287c ? a2.a() : a2.b();
        int c2 = c((int) a3.b());
        d[] b2 = b();
        int i2 = -1;
        int i3 = 0;
        int i4 = 1;
        for (int c3 = c((int) g2.b()); c3 < c2; c3++) {
            if (b2[c3] != null) {
                d dVar = b2[c3];
                dVar.h();
                int c4 = dVar.c() - i2;
                if (c4 == 0) {
                    i3++;
                } else {
                    if (c4 == 1) {
                        i4 = Math.max(i4, i3);
                        i2 = dVar.c();
                    } else if (dVar.c() >= aVar.c()) {
                        b2[c3] = null;
                    } else {
                        i2 = dVar.c();
                    }
                    i3 = 1;
                }
            }
        }
    }

    public a c() {
        d[] b2 = b();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : b2) {
            if (dVar != null) {
                dVar.h();
                int e2 = dVar.e() % 30;
                int c2 = dVar.c();
                if (!this.f11287c) {
                    c2 += 2;
                }
                int i2 = c2 % 3;
                if (i2 == 0) {
                    bVar2.a((e2 * 3) + 1);
                } else if (i2 == 1) {
                    bVar4.a(e2 / 3);
                    bVar3.a(e2 % 3);
                } else if (i2 == 2) {
                    bVar.a(e2 + 1);
                }
            }
        }
        if (bVar.a().length == 0 || bVar2.a().length == 0 || bVar3.a().length == 0 || bVar4.a().length == 0 || bVar.a()[0] <= 0 || bVar2.a()[0] + bVar3.a()[0] < 3 || bVar2.a()[0] + bVar3.a()[0] > 90) {
            return null;
        }
        a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
        a(b2, aVar);
        return aVar;
    }

    public int[] d() {
        d[] b2;
        int c2;
        a c3 = c();
        if (c3 == null) {
            return null;
        }
        b(c3);
        int[] iArr = new int[c3.c()];
        for (d dVar : b()) {
            if (dVar != null && (c2 = dVar.c()) < iArr.length) {
                iArr[c2] = iArr[c2] + 1;
            }
        }
        return iArr;
    }

    public boolean e() {
        return this.f11287c;
    }

    public final void f() {
        d[] b2;
        for (d dVar : b()) {
            if (dVar != null) {
                dVar.h();
            }
        }
    }

    @Override // e.j.b.t.e.f
    public String toString() {
        return "IsLeft: " + this.f11287c + '\n' + super.toString();
    }

    public final void a(d[] dVarArr, a aVar) {
        for (int i2 = 0; i2 < dVarArr.length; i2++) {
            d dVar = dVarArr[i2];
            if (dVarArr[i2] != null) {
                int e2 = dVar.e() % 30;
                int c2 = dVar.c();
                if (c2 > aVar.c()) {
                    dVarArr[i2] = null;
                } else {
                    if (!this.f11287c) {
                        c2 += 2;
                    }
                    int i3 = c2 % 3;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2 && e2 + 1 != aVar.a()) {
                                dVarArr[i2] = null;
                            }
                        } else if (e2 / 3 != aVar.b() || e2 % 3 != aVar.d()) {
                            dVarArr[i2] = null;
                        }
                    } else if ((e2 * 3) + 1 != aVar.e()) {
                        dVarArr[i2] = null;
                    }
                }
            }
        }
    }
}
