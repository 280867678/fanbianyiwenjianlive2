package p067e.p170j.p222b.p226o.p227l;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.o.l.b */
/* loaded from: classes.dex */
public final class WhiteRectangleDetector {

    /* renamed from: a */
    public final BitMatrix f16706a;

    /* renamed from: b */
    public final int f16707b;

    /* renamed from: c */
    public final int f16708c;

    /* renamed from: d */
    public final int f16709d;

    /* renamed from: e */
    public final int f16710e;

    /* renamed from: f */
    public final int f16711f;

    /* renamed from: g */
    public final int f16712g;

    public WhiteRectangleDetector(BitMatrix bVar) throws NotFoundException {
        this(bVar, 10, bVar.m5810f() / 2, bVar.m5812d() / 2);
    }

    /* renamed from: a */
    public ResultPoint[] m5766a() throws NotFoundException {
        boolean z;
        int i = this.f16709d;
        int i2 = this.f16710e;
        int i3 = this.f16712g;
        int i4 = this.f16711f;
        boolean z2 = false;
        int i5 = i;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        for (boolean z8 = true; z8; z8 = z) {
            boolean z9 = true;
            z = false;
            while (true) {
                if ((z9 || !z3) && i2 < this.f16708c) {
                    z9 = m5764a(i3, i4, i2, false);
                    if (z9) {
                        i2++;
                        z3 = true;
                        z = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.f16708c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i4 < this.f16707b) {
                        z10 = m5764a(i5, i2, i4, true);
                        if (z10) {
                            i4++;
                            z4 = true;
                            z = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.f16707b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i5 >= 0) {
                            z11 = m5764a(i3, i4, i5, false);
                            if (z11) {
                                i5--;
                                z5 = true;
                                z = true;
                            } else if (!z5) {
                                i5--;
                            }
                        }
                    }
                    if (i5 >= 0) {
                        boolean z12 = true;
                        while (true) {
                            if ((z12 || !z7) && i3 >= 0) {
                                z12 = m5764a(i5, i2, i3, true);
                                if (z12) {
                                    i3--;
                                    z7 = true;
                                    z = true;
                                } else if (!z7) {
                                    i3--;
                                }
                            }
                        }
                        if (i3 >= 0) {
                            if (z) {
                                z6 = true;
                            }
                        }
                    }
                }
            }
            z2 = true;
            break;
        }
        if (z2 || !z6) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = i2 - i5;
        ResultPoint kVar = null;
        ResultPoint kVar2 = null;
        for (int i7 = 1; kVar2 == null && i7 < i6; i7++) {
            kVar2 = m5765a(i5, i4 - i7, i5 + i7, i4);
        }
        if (kVar2 != null) {
            ResultPoint kVar3 = null;
            for (int i8 = 1; kVar3 == null && i8 < i6; i8++) {
                kVar3 = m5765a(i5, i3 + i8, i5 + i8, i3);
            }
            if (kVar3 != null) {
                ResultPoint kVar4 = null;
                for (int i9 = 1; kVar4 == null && i9 < i6; i9++) {
                    kVar4 = m5765a(i2, i3 + i9, i2 - i9, i3);
                }
                if (kVar4 != null) {
                    for (int i10 = 1; kVar == null && i10 < i6; i10++) {
                        kVar = m5765a(i2, i4 - i10, i2 - i10, i4);
                    }
                    if (kVar != null) {
                        return m5763a(kVar, kVar2, kVar4, kVar3);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public WhiteRectangleDetector(BitMatrix bVar, int i, int i2, int i3) throws NotFoundException {
        this.f16706a = bVar;
        this.f16707b = bVar.m5812d();
        this.f16708c = bVar.m5810f();
        int i4 = i / 2;
        this.f16709d = i2 - i4;
        this.f16710e = i2 + i4;
        this.f16712g = i3 - i4;
        this.f16711f = i3 + i4;
        if (this.f16712g < 0 || this.f16709d < 0 || this.f16711f >= this.f16707b || this.f16710e >= this.f16708c) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public final ResultPoint m5765a(float f, float f2, float f3, float f4) {
        int a = MathUtils.m5770a(MathUtils.m5769a(f, f2, f3, f4));
        float f5 = a;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < a; i++) {
            float f8 = i;
            int a2 = MathUtils.m5770a((f8 * f6) + f);
            int a3 = MathUtils.m5770a((f8 * f7) + f2);
            if (this.f16706a.m5816b(a2, a3)) {
                return new ResultPoint(a2, a3);
            }
        }
        return null;
    }

    /* renamed from: a */
    public final ResultPoint[] m5763a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4) {
        float a = kVar.m5908a();
        float b = kVar.m5904b();
        float a2 = kVar2.m5908a();
        float b2 = kVar2.m5904b();
        float a3 = kVar3.m5908a();
        float b3 = kVar3.m5904b();
        float a4 = kVar4.m5908a();
        float b4 = kVar4.m5904b();
        return a < ((float) this.f16708c) / 2.0f ? new ResultPoint[]{new ResultPoint(a4 - 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 + 1.0f), new ResultPoint(a3 - 1.0f, b3 - 1.0f), new ResultPoint(a + 1.0f, b - 1.0f)} : new ResultPoint[]{new ResultPoint(a4 + 1.0f, b4 + 1.0f), new ResultPoint(a2 + 1.0f, b2 - 1.0f), new ResultPoint(a3 - 1.0f, b3 + 1.0f), new ResultPoint(a - 1.0f, b - 1.0f)};
    }

    /* renamed from: a */
    public final boolean m5764a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f16706a.m5816b(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f16706a.m5816b(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}
