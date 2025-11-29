package com.google.zxing.common.p232a;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.common.a.c */
/* loaded from: classes.dex */
public final class WhiteRectangleDetector {

    /* renamed from: a */
    private static final int f23858a = 10;

    /* renamed from: b */
    private static final int f23859b = 1;

    /* renamed from: c */
    private final BitMatrix f23860c;

    /* renamed from: d */
    private final int f23861d;

    /* renamed from: e */
    private final int f23862e;

    /* renamed from: f */
    private final int f23863f;

    /* renamed from: g */
    private final int f23864g;

    /* renamed from: h */
    private final int f23865h;

    /* renamed from: i */
    private final int f23866i;

    public WhiteRectangleDetector(BitMatrix bVar) throws NotFoundException {
        this(bVar, 10, bVar.m13087f() / 2, bVar.m13086g() / 2);
    }

    public WhiteRectangleDetector(BitMatrix bVar, int i, int i2, int i3) throws NotFoundException {
        this.f23860c = bVar;
        this.f23861d = bVar.m13086g();
        this.f23862e = bVar.m13087f();
        int i4 = i / 2;
        this.f23863f = i2 - i4;
        this.f23864g = i2 + i4;
        this.f23866i = i3 - i4;
        this.f23865h = i3 + i4;
        if (this.f23866i < 0 || this.f23863f < 0 || this.f23865h >= this.f23861d || this.f23864g >= this.f23862e) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public ResultPoint[] m13109a() throws NotFoundException {
        int i = this.f23863f;
        int i2 = this.f23864g;
        int i3 = this.f23866i;
        int i4 = this.f23865h;
        boolean z = false;
        int i5 = i;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (true) {
            if (!z2) {
                break;
            }
            boolean z8 = true;
            boolean z9 = false;
            while (true) {
                if ((z8 || !z3) && i2 < this.f23862e) {
                    z8 = m13107a(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 >= this.f23862e) {
                z = true;
                break;
            }
            boolean z10 = true;
            while (true) {
                if ((z10 || !z4) && i4 < this.f23861d) {
                    z10 = m13107a(i5, i2, i4, true);
                    if (z10) {
                        i4++;
                        z4 = true;
                        z9 = true;
                    } else if (!z4) {
                        i4++;
                    }
                }
            }
            if (i4 >= this.f23861d) {
                z = true;
                break;
            }
            boolean z11 = true;
            while (true) {
                if ((z11 || !z5) && i5 >= 0) {
                    z11 = m13107a(i3, i4, i5, false);
                    if (z11) {
                        i5--;
                        z5 = true;
                        z9 = true;
                    } else if (!z5) {
                        i5--;
                    }
                }
            }
            if (i5 < 0) {
                z = true;
                break;
            }
            boolean z12 = true;
            while (true) {
                if ((z12 || !z7) && i3 >= 0) {
                    z12 = m13107a(i5, i2, i3, true);
                    if (z12) {
                        i3--;
                        z7 = true;
                        z9 = true;
                    } else if (!z7) {
                        i3--;
                    }
                }
            }
            if (i3 < 0) {
                z = true;
                break;
            }
            if (z9) {
                z6 = true;
            }
            z2 = z9;
        }
        if (z || !z6) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = i2 - i5;
        ResultPoint lVar = null;
        ResultPoint lVar2 = null;
        for (int i7 = 1; lVar2 == null && i7 < i6; i7++) {
            lVar2 = m13108a(i5, i4 - i7, i5 + i7, i4);
        }
        if (lVar2 != null) {
            ResultPoint lVar3 = null;
            for (int i8 = 1; lVar3 == null && i8 < i6; i8++) {
                lVar3 = m13108a(i5, i3 + i8, i5 + i8, i3);
            }
            if (lVar3 != null) {
                ResultPoint lVar4 = null;
                for (int i9 = 1; lVar4 == null && i9 < i6; i9++) {
                    lVar4 = m13108a(i2, i3 + i9, i2 - i9, i3);
                }
                if (lVar4 != null) {
                    for (int i10 = 1; lVar == null && i10 < i6; i10++) {
                        lVar = m13108a(i2, i4 - i10, i2 - i10, i4);
                    }
                    if (lVar != null) {
                        return m13106a(lVar, lVar2, lVar4, lVar3);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private ResultPoint m13108a(float f, float f2, float f3, float f4) {
        int a = C4266a.m13116a(C4266a.m13115a(f, f2, f3, f4));
        float f5 = a;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < a; i++) {
            float f8 = i;
            int a2 = C4266a.m13116a((f8 * f6) + f);
            int a3 = C4266a.m13116a((f8 * f7) + f2);
            if (this.f23860c.m13104a(a2, a3)) {
                return new ResultPoint(a2, a3);
            }
        }
        return null;
    }

    /* renamed from: a */
    private ResultPoint[] m13106a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) {
        float a = lVar.m12668a();
        float b = lVar.m12664b();
        float a2 = lVar2.m12668a();
        float b2 = lVar2.m12664b();
        float a3 = lVar3.m12668a();
        float b3 = lVar3.m12664b();
        float a4 = lVar4.m12668a();
        float b4 = lVar4.m12664b();
        return a < ((float) this.f23862e) / 2.0f ? new ResultPoint[]{new ResultPoint(a4 - 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 + 1.0f), new ResultPoint(a3 - 1.0f, b3 - 1.0f), new ResultPoint(a + 1.0f, b - 1.0f)} : new ResultPoint[]{new ResultPoint(a4 + 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 - 1.0f), new ResultPoint(a3 - 1.0f, b3 + 1.0f), new ResultPoint(a - 1.0f, b - 1.0f)};
    }

    /* renamed from: a */
    private boolean m13107a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f23860c.m13104a(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f23860c.m13104a(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}
