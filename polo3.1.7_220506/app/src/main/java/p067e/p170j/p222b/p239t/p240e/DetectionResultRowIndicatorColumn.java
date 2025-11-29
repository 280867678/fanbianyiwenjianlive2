package p067e.p170j.p222b.p239t.p240e;

import p067e.p170j.p222b.ResultPoint;

/* renamed from: e.j.b.t.e.g */
/* loaded from: classes.dex */
public final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {

    /* renamed from: c */
    public final boolean f16931c;

    public DetectionResultRowIndicatorColumn(BoundingBox cVar, boolean z) {
        super(cVar);
        this.f16931c = z;
    }

    /* renamed from: a */
    public void m5380a(BarcodeMetadata aVar) {
        Codeword[] b = m5383b();
        m5374f();
        m5379a(b, aVar);
        BoundingBox a = m5386a();
        ResultPoint g = this.f16931c ? a.m5415g() : a.m5414h();
        ResultPoint a2 = this.f16931c ? a.m5423a() : a.m5420b();
        int c = m5381c((int) g.m5904b());
        int c2 = m5381c((int) a2.m5904b());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (c < c2) {
            if (b[c] != null) {
                Codeword dVar = b[c];
                int c3 = dVar.m5409c() - i;
                if (c3 == 0) {
                    i2++;
                } else {
                    if (c3 == 1) {
                        i3 = Math.max(i3, i2);
                        i = dVar.m5409c();
                    } else if (c3 < 0 || dVar.m5409c() >= aVar.m5428c() || c3 > c) {
                        b[c] = null;
                    } else {
                        if (i3 > 2) {
                            c3 *= i3 - 2;
                        }
                        boolean z = c3 >= c;
                        for (int i4 = 1; i4 <= c3 && !z; i4++) {
                            z = b[c - i4] != null;
                        }
                        if (z) {
                            b[c] = null;
                        } else {
                            i = dVar.m5409c();
                        }
                    }
                    i2 = 1;
                }
            }
            c++;
        }
    }

    /* renamed from: b */
    public final void m5378b(BarcodeMetadata aVar) {
        BoundingBox a = m5386a();
        ResultPoint g = this.f16931c ? a.m5415g() : a.m5414h();
        ResultPoint a2 = this.f16931c ? a.m5423a() : a.m5420b();
        int c = m5381c((int) a2.m5904b());
        Codeword[] b = m5383b();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int c2 = m5381c((int) g.m5904b()); c2 < c; c2++) {
            if (b[c2] != null) {
                Codeword dVar = b[c2];
                dVar.m5404h();
                int c3 = dVar.m5409c() - i;
                if (c3 == 0) {
                    i2++;
                } else {
                    if (c3 == 1) {
                        i3 = Math.max(i3, i2);
                        i = dVar.m5409c();
                    } else if (dVar.m5409c() >= aVar.m5428c()) {
                        b[c2] = null;
                    } else {
                        i = dVar.m5409c();
                    }
                    i2 = 1;
                }
            }
        }
    }

    /* renamed from: c */
    public BarcodeMetadata m5377c() {
        Codeword[] b = m5383b();
        BarcodeValue bVar = new BarcodeValue();
        BarcodeValue bVar2 = new BarcodeValue();
        BarcodeValue bVar3 = new BarcodeValue();
        BarcodeValue bVar4 = new BarcodeValue();
        for (Codeword dVar : b) {
            if (dVar != null) {
                dVar.m5404h();
                int e = dVar.m5407e() % 30;
                int c = dVar.m5409c();
                if (!this.f16931c) {
                    c += 2;
                }
                int i = c % 3;
                if (i == 0) {
                    bVar2.m5424a((e * 3) + 1);
                } else if (i == 1) {
                    bVar4.m5424a(e / 3);
                    bVar3.m5424a(e % 3);
                } else if (i == 2) {
                    bVar.m5424a(e + 1);
                }
            }
        }
        if (bVar.m5425a().length == 0 || bVar2.m5425a().length == 0 || bVar3.m5425a().length == 0 || bVar4.m5425a().length == 0 || bVar.m5425a()[0] <= 0 || bVar2.m5425a()[0] + bVar3.m5425a()[0] < 3 || bVar2.m5425a()[0] + bVar3.m5425a()[0] > 90) {
            return null;
        }
        BarcodeMetadata aVar = new BarcodeMetadata(bVar.m5425a()[0], bVar2.m5425a()[0], bVar3.m5425a()[0], bVar4.m5425a()[0]);
        m5379a(b, aVar);
        return aVar;
    }

    /* renamed from: d */
    public int[] m5376d() {
        Codeword[] b;
        int c;
        BarcodeMetadata c2 = m5377c();
        if (c2 == null) {
            return null;
        }
        m5378b(c2);
        int[] iArr = new int[c2.m5428c()];
        for (Codeword dVar : m5383b()) {
            if (dVar != null && (c = dVar.m5409c()) < iArr.length) {
                iArr[c] = iArr[c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: e */
    public boolean m5375e() {
        return this.f16931c;
    }

    /* renamed from: f */
    public final void m5374f() {
        Codeword[] b;
        for (Codeword dVar : m5383b()) {
            if (dVar != null) {
                dVar.m5404h();
            }
        }
    }

    @Override // p067e.p170j.p222b.p239t.p240e.DetectionResultColumn
    public String toString() {
        return "IsLeft: " + this.f16931c + '\n' + super.toString();
    }

    /* renamed from: a */
    public final void m5379a(Codeword[] dVarArr, BarcodeMetadata aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            Codeword dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int e = dVar.m5407e() % 30;
                int c = dVar.m5409c();
                if (c > aVar.m5428c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.f16931c) {
                        c += 2;
                    }
                    int i2 = c % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && e + 1 != aVar.m5430a()) {
                                dVarArr[i] = null;
                            }
                        } else if (e / 3 != aVar.m5429b() || e % 3 != aVar.m5427d()) {
                            dVarArr[i] = null;
                        }
                    } else if ((e * 3) + 1 != aVar.m5426e()) {
                        dVarArr[i] = null;
                    }
                }
            }
        }
    }
}
