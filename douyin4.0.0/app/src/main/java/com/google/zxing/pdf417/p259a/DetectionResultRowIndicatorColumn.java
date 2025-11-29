package com.google.zxing.pdf417.p259a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.pdf417.a.h */
/* loaded from: classes2.dex */
final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {

    /* renamed from: a */
    private final boolean f26365a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResultRowIndicatorColumn(BoundingBox cVar, boolean z) {
        super(cVar);
        this.f26365a = z;
    }

    /* renamed from: f */
    private void m15155f() {
        Codeword[] b;
        for (Codeword dVar : m15164b()) {
            if (dVar != null) {
                dVar.m15199b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15161a(BarcodeMetadata aVar) {
        Codeword[] b = m15164b();
        m15155f();
        m15160a(b, aVar);
        BoundingBox a = m15167a();
        ResultPoint e = this.f26365a ? a.m15205e() : a.m15204f();
        ResultPoint g = this.f26365a ? a.m15203g() : a.m15202h();
        int b2 = m15163b((int) e.m15249b());
        int b3 = m15163b((int) g.m15249b());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (b2 < b3) {
            if (b[b2] != null) {
                Codeword dVar = b[b2];
                int h = dVar.m15192h() - i;
                if (h == 0) {
                    i2++;
                } else if (h == 1) {
                    i3 = Math.max(i3, i2);
                    i = dVar.m15192h();
                    i2 = 1;
                } else if (h < 0 || dVar.m15192h() >= aVar.m15242c() || h > b2) {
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
                        i = dVar.m15192h();
                        i2 = 1;
                    }
                }
            }
            b2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int[] m15158c() {
        Codeword[] b;
        int h;
        BarcodeMetadata d = m15157d();
        if (d == null) {
            return null;
        }
        m15159b(d);
        int[] iArr = new int[d.m15242c()];
        for (Codeword dVar : m15164b()) {
            if (dVar != null && (h = dVar.m15192h()) < iArr.length) {
                iArr[h] = iArr[h] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    private void m15159b(BarcodeMetadata aVar) {
        BoundingBox a = m15167a();
        ResultPoint e = this.f26365a ? a.m15205e() : a.m15204f();
        ResultPoint g = this.f26365a ? a.m15203g() : a.m15202h();
        int b = m15163b((int) g.m15249b());
        Codeword[] b2 = m15164b();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int b3 = m15163b((int) e.m15249b()); b3 < b; b3++) {
            if (b2[b3] != null) {
                Codeword dVar = b2[b3];
                dVar.m15199b();
                int h = dVar.m15192h() - i;
                if (h == 0) {
                    i2++;
                } else if (h == 1) {
                    i3 = Math.max(i3, i2);
                    i = dVar.m15192h();
                    i2 = 1;
                } else if (dVar.m15192h() >= aVar.m15242c()) {
                    b2[b3] = null;
                } else {
                    i = dVar.m15192h();
                    i2 = 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BarcodeMetadata m15157d() {
        Codeword[] b = m15164b();
        BarcodeValue bVar = new BarcodeValue();
        BarcodeValue bVar2 = new BarcodeValue();
        BarcodeValue bVar3 = new BarcodeValue();
        BarcodeValue bVar4 = new BarcodeValue();
        for (Codeword dVar : b) {
            if (dVar != null) {
                dVar.m15199b();
                int g = dVar.m15193g() % 30;
                int h = dVar.m15192h();
                if (!this.f26365a) {
                    h += 2;
                }
                switch (h % 3) {
                    case 0:
                        bVar2.m15213a((g * 3) + 1);
                        continue;
                    case 1:
                        bVar4.m15213a(g / 3);
                        bVar3.m15213a(g % 3);
                        continue;
                    case 2:
                        bVar.m15213a(g + 1);
                        continue;
                }
            }
        }
        if (bVar.m15214a().length == 0 || bVar2.m15214a().length == 0 || bVar3.m15214a().length == 0 || bVar4.m15214a().length == 0 || bVar.m15214a()[0] <= 0 || bVar2.m15214a()[0] + bVar3.m15214a()[0] < 3 || bVar2.m15214a()[0] + bVar3.m15214a()[0] > 90) {
            return null;
        }
        BarcodeMetadata aVar = new BarcodeMetadata(bVar.m15214a()[0], bVar2.m15214a()[0], bVar3.m15214a()[0], bVar4.m15214a()[0]);
        m15160a(b, aVar);
        return aVar;
    }

    /* renamed from: a */
    private void m15160a(Codeword[] dVarArr, BarcodeMetadata aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            Codeword dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int g = dVar.m15193g() % 30;
                int h = dVar.m15192h();
                if (h > aVar.m15242c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.f26365a) {
                        h += 2;
                    }
                    switch (h % 3) {
                        case 0:
                            if ((g * 3) + 1 == aVar.m15241d()) {
                                break;
                            } else {
                                dVarArr[i] = null;
                                continue;
                            }
                        case 1:
                            if (g / 3 != aVar.m15243b() || g % 3 != aVar.m15240e()) {
                                dVarArr[i] = null;
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (g + 1 != aVar.m15244a()) {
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
    public boolean m15156e() {
        return this.f26365a;
    }

    @Override // com.google.zxing.pdf417.p259a.DetectionResultColumn
    public String toString() {
        return "IsLeft: " + this.f26365a + '\n' + super.toString();
    }
}
