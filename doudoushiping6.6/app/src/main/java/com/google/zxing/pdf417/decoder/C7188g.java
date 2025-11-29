package com.google.zxing.pdf417.decoder;

import com.google.zxing.C7108l;

/* renamed from: com.google.zxing.pdf417.decoder.g */
/* loaded from: classes4.dex */
final class C7188g extends C7187f {

    /* renamed from: a */
    private final boolean f23715a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7188g(C7184c cVar, boolean z) {
        super(cVar);
        this.f23715a = z;
    }

    /* renamed from: f */
    private void m46221f() {
        C7185d[] b;
        for (C7185d dVar : m46230b()) {
            if (dVar != null) {
                dVar.m46258b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46227a(C7179a aVar) {
        C7185d[] b = m46230b();
        m46221f();
        m46226a(b, aVar);
        C7184c a = m46233a();
        C7108l e = this.f23715a ? a.m46264e() : a.m46263f();
        C7108l g = this.f23715a ? a.m46262g() : a.m46261h();
        int b2 = m46229b((int) e.m46541b());
        int b3 = m46229b((int) g.m46541b());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (b2 < b3) {
            if (b[b2] != null) {
                C7185d dVar = b[b2];
                int h = dVar.m46251h() - i;
                if (h == 0) {
                    i2++;
                } else {
                    if (h == 1) {
                        i3 = Math.max(i3, i2);
                        i = dVar.m46251h();
                    } else if (h < 0 || dVar.m46251h() >= aVar.m46301c() || h > b2) {
                        b[b2] = null;
                    } else {
                        if (i3 > 2) {
                            h *= i3 - 2;
                        }
                        boolean z = h >= b2;
                        for (int i4 = 1; i4 <= h && !z; i4++) {
                            z = b[b2 - i4] != null;
                        }
                        if (z) {
                            b[b2] = null;
                        } else {
                            i = dVar.m46251h();
                        }
                    }
                    i2 = 1;
                }
            }
            b2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int[] m46224c() {
        C7185d[] b;
        int h;
        C7179a d = m46223d();
        if (d == null) {
            return null;
        }
        m46225b(d);
        int[] iArr = new int[d.m46301c()];
        for (C7185d dVar : m46230b()) {
            if (dVar != null && (h = dVar.m46251h()) < iArr.length) {
                iArr[h] = iArr[h] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    private void m46225b(C7179a aVar) {
        C7184c a = m46233a();
        C7108l e = this.f23715a ? a.m46264e() : a.m46263f();
        C7108l g = this.f23715a ? a.m46262g() : a.m46261h();
        int b = m46229b((int) g.m46541b());
        C7185d[] b2 = m46230b();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int b3 = m46229b((int) e.m46541b()); b3 < b; b3++) {
            if (b2[b3] != null) {
                C7185d dVar = b2[b3];
                dVar.m46258b();
                int h = dVar.m46251h() - i;
                if (h == 0) {
                    i2++;
                } else {
                    if (h == 1) {
                        i3 = Math.max(i3, i2);
                        i = dVar.m46251h();
                    } else if (dVar.m46251h() >= aVar.m46301c()) {
                        b2[b3] = null;
                    } else {
                        i = dVar.m46251h();
                    }
                    i2 = 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C7179a m46223d() {
        C7185d[] b = m46230b();
        C7183b bVar = new C7183b();
        C7183b bVar2 = new C7183b();
        C7183b bVar3 = new C7183b();
        C7183b bVar4 = new C7183b();
        for (C7185d dVar : b) {
            if (dVar != null) {
                dVar.m46258b();
                int g = dVar.m46252g() % 30;
                int h = dVar.m46251h();
                if (!this.f23715a) {
                    h += 2;
                }
                int i = h % 3;
                if (i == 0) {
                    bVar2.m46272a((g * 3) + 1);
                } else if (i == 1) {
                    bVar4.m46272a(g / 3);
                    bVar3.m46272a(g % 3);
                } else if (i == 2) {
                    bVar.m46272a(g + 1);
                }
            }
        }
        if (bVar.m46273a().length == 0 || bVar2.m46273a().length == 0 || bVar3.m46273a().length == 0 || bVar4.m46273a().length == 0 || bVar.m46273a()[0] <= 0 || bVar2.m46273a()[0] + bVar3.m46273a()[0] < 3 || bVar2.m46273a()[0] + bVar3.m46273a()[0] > 90) {
            return null;
        }
        C7179a aVar = new C7179a(bVar.m46273a()[0], bVar2.m46273a()[0], bVar3.m46273a()[0], bVar4.m46273a()[0]);
        m46226a(b, aVar);
        return aVar;
    }

    /* renamed from: a */
    private void m46226a(C7185d[] dVarArr, C7179a aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            C7185d dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int g = dVar.m46252g() % 30;
                int h = dVar.m46251h();
                if (h > aVar.m46301c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.f23715a) {
                        h += 2;
                    }
                    int i2 = h % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && g + 1 != aVar.m46303a()) {
                                dVarArr[i] = null;
                            }
                        } else if (g / 3 != aVar.m46302b() || g % 3 != aVar.m46299e()) {
                            dVarArr[i] = null;
                        }
                    } else if ((g * 3) + 1 != aVar.m46300d()) {
                        dVarArr[i] = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m46222e() {
        return this.f23715a;
    }

    @Override // com.google.zxing.pdf417.decoder.C7187f
    public String toString() {
        return "IsLeft: " + this.f23715a + '\n' + super.toString();
    }
}
