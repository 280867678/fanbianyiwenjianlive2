package com.google.zxing.common.p252a;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.common.a.c */
/* loaded from: classes2.dex */
public final class WhiteRectangleDetector {

    /* renamed from: a */
    private static final int f25884a = 10;

    /* renamed from: b */
    private static final int f25885b = 1;

    /* renamed from: c */
    private final BitMatrix f25886c;

    /* renamed from: d */
    private final int f25887d;

    /* renamed from: e */
    private final int f25888e;

    /* renamed from: f */
    private final int f25889f;

    /* renamed from: g */
    private final int f25890g;

    /* renamed from: h */
    private final int f25891h;

    /* renamed from: i */
    private final int f25892i;

    public WhiteRectangleDetector(BitMatrix bVar) throws NotFoundException {
        this(bVar, 10, bVar.m15672f() / 2, bVar.m15671g() / 2);
    }

    public WhiteRectangleDetector(BitMatrix bVar, int i, int i2, int i3) throws NotFoundException {
        this.f25886c = bVar;
        this.f25887d = bVar.m15671g();
        this.f25888e = bVar.m15672f();
        int i4 = i / 2;
        this.f25889f = i2 - i4;
        this.f25890g = i2 + i4;
        this.f25892i = i3 - i4;
        this.f25891h = i3 + i4;
        if (this.f25892i < 0 || this.f25889f < 0 || this.f25891h >= this.f25887d || this.f25890g >= this.f25888e) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public ResultPoint[] m15694a() throws NotFoundException {
        int i = this.f25889f;
        int i2 = this.f25890g;
        int i3 = this.f25892i;
        int i4 = this.f25891h;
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
                if ((z8 || !z3) && i2 < this.f25888e) {
                    z8 = m15692a(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 >= this.f25888e) {
                z = true;
                break;
            }
            boolean z10 = true;
            while (true) {
                if ((z10 || !z4) && i4 < this.f25887d) {
                    z10 = m15692a(i5, i2, i4, true);
                    if (z10) {
                        i4++;
                        z4 = true;
                        z9 = true;
                    } else if (!z4) {
                        i4++;
                    }
                }
            }
            if (i4 >= this.f25887d) {
                z = true;
                break;
            }
            boolean z11 = true;
            while (true) {
                if ((z11 || !z5) && i5 >= 0) {
                    z11 = m15692a(i3, i4, i5, false);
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
                    z12 = m15692a(i5, i2, i3, true);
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
            lVar2 = m15693a(i5, i4 - i7, i5 + i7, i4);
        }
        if (lVar2 != null) {
            ResultPoint lVar3 = null;
            for (int i8 = 1; lVar3 == null && i8 < i6; i8++) {
                lVar3 = m15693a(i5, i3 + i8, i5 + i8, i3);
            }
            if (lVar3 != null) {
                ResultPoint lVar4 = null;
                for (int i9 = 1; lVar4 == null && i9 < i6; i9++) {
                    lVar4 = m15693a(i2, i3 + i9, i2 - i9, i3);
                }
                if (lVar4 != null) {
                    for (int i10 = 1; lVar == null && i10 < i6; i10++) {
                        lVar = m15693a(i2, i4 - i10, i2 - i10, i4);
                    }
                    if (lVar != null) {
                        return m15691a(lVar, lVar2, lVar4, lVar3);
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
    private ResultPoint m15693a(float f, float f2, float f3, float f4) {
        int a = C4629a.m15701a(C4629a.m15700a(f, f2, f3, f4));
        float f5 = a;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < a; i++) {
            float f8 = i;
            int a2 = C4629a.m15701a((f8 * f6) + f);
            int a3 = C4629a.m15701a((f8 * f7) + f2);
            if (this.f25886c.m15689a(a2, a3)) {
                return new ResultPoint(a2, a3);
            }
        }
        return null;
    }

    /* renamed from: a */
    private ResultPoint[] m15691a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) {
        float a = lVar.m15253a();
        float b = lVar.m15249b();
        float a2 = lVar2.m15253a();
        float b2 = lVar2.m15249b();
        float a3 = lVar3.m15253a();
        float b3 = lVar3.m15249b();
        float a4 = lVar4.m15253a();
        float b4 = lVar4.m15249b();
        return a < ((float) this.f25888e) / 2.0f ? new ResultPoint[]{new ResultPoint(a4 - 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 + 1.0f), new ResultPoint(a3 - 1.0f, b3 - 1.0f), new ResultPoint(a + 1.0f, b - 1.0f)} : new ResultPoint[]{new ResultPoint(a4 + 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 - 1.0f), new ResultPoint(a3 - 1.0f, b3 + 1.0f), new ResultPoint(a - 1.0f, b - 1.0f)};
    }

    /* renamed from: a */
    private boolean m15692a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f25886c.m15689a(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f25886c.m15689a(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}
