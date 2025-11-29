package com.google.zxing.pdf417.p239a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.pdf417.a.h */
/* loaded from: classes.dex */
final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {

    /* renamed from: a */
    private final boolean f24339a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResultRowIndicatorColumn(BoundingBox cVar, boolean z) {
        super(cVar);
        this.f24339a = z;
    }

    /* renamed from: f */
    private void m12570f() {
        Codeword[] b;
        for (Codeword dVar : m12579b()) {
            if (dVar != null) {
                dVar.m12614b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12576a(BarcodeMetadata aVar) {
        Codeword[] b = m12579b();
        m12570f();
        m12575a(b, aVar);
        BoundingBox a = m12582a();
        ResultPoint e = this.f24339a ? a.m12620e() : a.m12619f();
        ResultPoint g = this.f24339a ? a.m12618g() : a.m12617h();
        int b2 = m12578b((int) e.m12664b());
        int b3 = m12578b((int) g.m12664b());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (b2 < b3) {
            if (b[b2] != null) {
                Codeword dVar = b[b2];
                int h = dVar.m12607h() - i;
                if (h == 0) {
                    i2++;
                } else if (h == 1) {
                    i3 = Math.max(i3, i2);
                    i = dVar.m12607h();
                    i2 = 1;
                } else if (h < 0 || dVar.m12607h() >= aVar.m12657c() || h > b2) {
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
                        i = dVar.m12607h();
                        i2 = 1;
                    }
                }
            }
            b2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int[] m12573c() {
        Codeword[] b;
        int h;
        BarcodeMetadata d = m12572d();
        if (d == null) {
            return null;
        }
        m12574b(d);
        int[] iArr = new int[d.m12657c()];
        for (Codeword dVar : m12579b()) {
            if (dVar != null && (h = dVar.m12607h()) < iArr.length) {
                iArr[h] = iArr[h] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    private void m12574b(BarcodeMetadata aVar) {
        BoundingBox a = m12582a();
        ResultPoint e = this.f24339a ? a.m12620e() : a.m12619f();
        ResultPoint g = this.f24339a ? a.m12618g() : a.m12617h();
        int b = m12578b((int) g.m12664b());
        Codeword[] b2 = m12579b();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int b3 = m12578b((int) e.m12664b()); b3 < b; b3++) {
            if (b2[b3] != null) {
                Codeword dVar = b2[b3];
                dVar.m12614b();
                int h = dVar.m12607h() - i;
                if (h == 0) {
                    i2++;
                } else if (h == 1) {
                    i3 = Math.max(i3, i2);
                    i = dVar.m12607h();
                    i2 = 1;
                } else if (dVar.m12607h() >= aVar.m12657c()) {
                    b2[b3] = null;
                } else {
                    i = dVar.m12607h();
                    i2 = 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BarcodeMetadata m12572d() {
        Codeword[] b = m12579b();
        BarcodeValue bVar = new BarcodeValue();
        BarcodeValue bVar2 = new BarcodeValue();
        BarcodeValue bVar3 = new BarcodeValue();
        BarcodeValue bVar4 = new BarcodeValue();
        for (Codeword dVar : b) {
            if (dVar != null) {
                dVar.m12614b();
                int g = dVar.m12608g() % 30;
                int h = dVar.m12607h();
                if (!this.f24339a) {
                    h += 2;
                }
                switch (h % 3) {
                    case 0:
                        bVar2.m12628a((g * 3) + 1);
                        continue;
                    case 1:
                        bVar4.m12628a(g / 3);
                        bVar3.m12628a(g % 3);
                        continue;
                    case 2:
                        bVar.m12628a(g + 1);
                        continue;
                }
            }
        }
        if (bVar.m12629a().length == 0 || bVar2.m12629a().length == 0 || bVar3.m12629a().length == 0 || bVar4.m12629a().length == 0 || bVar.m12629a()[0] <= 0 || bVar2.m12629a()[0] + bVar3.m12629a()[0] < 3 || bVar2.m12629a()[0] + bVar3.m12629a()[0] > 90) {
            return null;
        }
        BarcodeMetadata aVar = new BarcodeMetadata(bVar.m12629a()[0], bVar2.m12629a()[0], bVar3.m12629a()[0], bVar4.m12629a()[0]);
        m12575a(b, aVar);
        return aVar;
    }

    /* renamed from: a */
    private void m12575a(Codeword[] dVarArr, BarcodeMetadata aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            Codeword dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int g = dVar.m12608g() % 30;
                int h = dVar.m12607h();
                if (h > aVar.m12657c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.f24339a) {
                        h += 2;
                    }
                    switch (h % 3) {
                        case 0:
                            if ((g * 3) + 1 == aVar.m12656d()) {
                                break;
                            } else {
                                dVarArr[i] = null;
                                continue;
                            }
                        case 1:
                            if (g / 3 != aVar.m12658b() || g % 3 != aVar.m12655e()) {
                                dVarArr[i] = null;
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (g + 1 != aVar.m12659a()) {
                                dVarArr[i] = null;
                                break;
                            } else {
                                continue;
                            }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m12571e() {
        return this.f24339a;
    }

    @Override // com.google.zxing.pdf417.p239a.DetectionResultColumn
    public String toString() {
        return "IsLeft: " + this.f24339a + '\n' + super.toString();
    }
}
