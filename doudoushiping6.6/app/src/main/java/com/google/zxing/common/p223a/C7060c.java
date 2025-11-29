package com.google.zxing.common.p223a;

import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.common.a.c */
/* loaded from: classes4.dex */
public final class C7060c {

    /* renamed from: a */
    private static final int f23212a = 10;

    /* renamed from: b */
    private static final int f23213b = 1;

    /* renamed from: c */
    private final C7061b f23214c;

    /* renamed from: d */
    private final int f23215d;

    /* renamed from: e */
    private final int f23216e;

    /* renamed from: f */
    private final int f23217f;

    /* renamed from: g */
    private final int f23218g;

    /* renamed from: h */
    private final int f23219h;

    /* renamed from: i */
    private final int f23220i;

    public C7060c(C7061b bVar) throws NotFoundException {
        this(bVar, 10, bVar.m46776f() / 2, bVar.m46775g() / 2);
    }

    public C7060c(C7061b bVar, int i, int i2, int i3) throws NotFoundException {
        this.f23214c = bVar;
        this.f23215d = bVar.m46775g();
        this.f23216e = bVar.m46776f();
        int i4 = i / 2;
        this.f23217f = i2 - i4;
        this.f23218g = i2 + i4;
        this.f23220i = i3 - i4;
        this.f23219h = i3 + i4;
        if (this.f23220i < 0 || this.f23217f < 0 || this.f23219h >= this.f23215d || this.f23218g >= this.f23216e) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public C7108l[] m46798a() throws NotFoundException {
        boolean z;
        int i = this.f23217f;
        int i2 = this.f23218g;
        int i3 = this.f23220i;
        int i4 = this.f23219h;
        boolean z2 = false;
        int i5 = i;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (boolean z7 = true; z7; z7 = z) {
            boolean z8 = true;
            z = false;
            while (true) {
                if ((z8 || !z3) && i2 < this.f23216e) {
                    z8 = m46796a(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.f23216e) {
                boolean z9 = true;
                while (true) {
                    if ((z9 || !z4) && i4 < this.f23215d) {
                        z9 = m46796a(i5, i2, i4, true);
                        if (z9) {
                            i4++;
                            z4 = true;
                            z = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.f23215d) {
                    boolean z10 = true;
                    while (true) {
                        if ((z10 || !z5) && i5 >= 0) {
                            z10 = m46796a(i3, i4, i5, false);
                            if (z10) {
                                i5--;
                                z5 = true;
                                z = true;
                            } else if (!z5) {
                                i5--;
                            }
                        }
                    }
                    if (i5 >= 0) {
                        boolean z11 = true;
                        while (true) {
                            if ((z11 || !z6) && i3 >= 0) {
                                z11 = m46796a(i5, i2, i3, true);
                                if (z11) {
                                    i3--;
                                    z6 = true;
                                    z = true;
                                } else if (!z6) {
                                    i3--;
                                }
                            }
                        }
                        if (i3 >= 0) {
                        }
                    }
                }
            }
            z2 = true;
            break;
        }
        if (!z2) {
            int i6 = i2 - i5;
            C7108l lVar = null;
            C7108l lVar2 = null;
            for (int i7 = 1; lVar2 == null && i7 < i6; i7++) {
                lVar2 = m46797a(i5, i4 - i7, i5 + i7, i4);
            }
            if (lVar2 != null) {
                C7108l lVar3 = null;
                for (int i8 = 1; lVar3 == null && i8 < i6; i8++) {
                    lVar3 = m46797a(i5, i3 + i8, i5 + i8, i3);
                }
                if (lVar3 != null) {
                    C7108l lVar4 = null;
                    for (int i9 = 1; lVar4 == null && i9 < i6; i9++) {
                        lVar4 = m46797a(i2, i3 + i9, i2 - i9, i3);
                    }
                    if (lVar4 != null) {
                        for (int i10 = 1; lVar == null && i10 < i6; i10++) {
                            lVar = m46797a(i2, i4 - i10, i2 - i10, i4);
                        }
                        if (lVar != null) {
                            return m46795a(lVar, lVar2, lVar4, lVar3);
                        }
                        throw NotFoundException.getNotFoundInstance();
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
    private C7108l m46797a(float f, float f2, float f3, float f4) {
        int a = C7058a.m46805a(C7058a.m46804a(f, f2, f3, f4));
        float f5 = a;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < a; i++) {
            float f8 = i;
            int a2 = C7058a.m46805a((f8 * f6) + f);
            int a3 = C7058a.m46805a((f8 * f7) + f2);
            if (this.f23214c.m46793a(a2, a3)) {
                return new C7108l(a2, a3);
            }
        }
        return null;
    }

    /* renamed from: a */
    private C7108l[] m46795a(C7108l lVar, C7108l lVar2, C7108l lVar3, C7108l lVar4) {
        float a = lVar.m46545a();
        float b = lVar.m46541b();
        float a2 = lVar2.m46545a();
        float b2 = lVar2.m46541b();
        float a3 = lVar3.m46545a();
        float b3 = lVar3.m46541b();
        float a4 = lVar4.m46545a();
        float b4 = lVar4.m46541b();
        return a < ((float) this.f23216e) / 2.0f ? new C7108l[]{new C7108l(a4 - 1.0f, b4 + 1.0f), new C7108l(a2 + 1.0f, b2 + 1.0f), new C7108l(a3 - 1.0f, b3 - 1.0f), new C7108l(a + 1.0f, b - 1.0f)} : new C7108l[]{new C7108l(a4 + 1.0f, b4 + 1.0f), new C7108l(a2 + 1.0f, b2 - 1.0f), new C7108l(a3 - 1.0f, b3 + 1.0f), new C7108l(a - 1.0f, b - 1.0f)};
    }

    /* renamed from: a */
    private boolean m46796a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f23214c.m46793a(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f23214c.m46793a(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}
