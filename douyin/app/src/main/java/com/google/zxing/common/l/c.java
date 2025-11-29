package com.google.zxing.common.l;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;

/* compiled from: WhiteRectangleDetector.java */
/* loaded from: classes.dex */
public final class c {
    private static final int h = 10;
    private static final int i = 1;

    /* renamed from: a  reason: collision with root package name */
    private final b f7373a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7374b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7375c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7376d;
    private final int e;
    private final int f;
    private final int g;

    public c(b bVar) throws NotFoundException {
        this(bVar, 10, bVar.i() / 2, bVar.f() / 2);
    }

    public l[] a() throws NotFoundException {
        boolean z;
        int i2 = this.f7376d;
        int i3 = this.e;
        int i4 = this.g;
        int i5 = this.f;
        boolean z2 = false;
        int i6 = i2;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        for (boolean z8 = true; z8; z8 = z) {
            boolean z9 = true;
            z = false;
            while (true) {
                if ((z9 || !z3) && i3 < this.f7375c) {
                    z9 = a(i4, i5, i3, false);
                    if (z9) {
                        i3++;
                        z3 = true;
                        z = true;
                    } else if (!z3) {
                        i3++;
                    }
                }
            }
            if (i3 < this.f7375c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i5 < this.f7374b) {
                        z10 = a(i6, i3, i5, true);
                        if (z10) {
                            i5++;
                            z4 = true;
                            z = true;
                        } else if (!z4) {
                            i5++;
                        }
                    }
                }
                if (i5 < this.f7374b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i6 >= 0) {
                            z11 = a(i4, i5, i6, false);
                            if (z11) {
                                i6--;
                                z5 = true;
                                z = true;
                            } else if (!z5) {
                                i6--;
                            }
                        }
                    }
                    if (i6 >= 0) {
                        boolean z12 = true;
                        while (true) {
                            if ((z12 || !z7) && i4 >= 0) {
                                z12 = a(i6, i3, i4, true);
                                if (z12) {
                                    i4--;
                                    z7 = true;
                                    z = true;
                                } else if (!z7) {
                                    i4--;
                                }
                            }
                        }
                        if (i4 >= 0) {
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
        int i7 = i3 - i6;
        l lVar = null;
        l lVar2 = null;
        for (int i8 = 1; lVar2 == null && i8 < i7; i8++) {
            lVar2 = a(i6, i5 - i8, i6 + i8, i5);
        }
        if (lVar2 != null) {
            l lVar3 = null;
            for (int i9 = 1; lVar3 == null && i9 < i7; i9++) {
                lVar3 = a(i6, i4 + i9, i6 + i9, i4);
            }
            if (lVar3 != null) {
                l lVar4 = null;
                for (int i10 = 1; lVar4 == null && i10 < i7; i10++) {
                    lVar4 = a(i3, i4 + i10, i3 - i10, i4);
                }
                if (lVar4 != null) {
                    for (int i11 = 1; lVar == null && i11 < i7; i11++) {
                        lVar = a(i3, i5 - i11, i3 - i11, i5);
                    }
                    if (lVar != null) {
                        return a(lVar, lVar2, lVar4, lVar3);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public c(b bVar, int i2, int i3, int i4) throws NotFoundException {
        this.f7373a = bVar;
        this.f7374b = bVar.f();
        this.f7375c = bVar.i();
        int i5 = i2 / 2;
        this.f7376d = i3 - i5;
        this.e = i3 + i5;
        this.g = i4 - i5;
        this.f = i4 + i5;
        if (this.g < 0 || this.f7376d < 0 || this.f >= this.f7374b || this.e >= this.f7375c) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private l a(float f, float f2, float f3, float f4) {
        int a2 = a.a(a.a(f, f2, f3, f4));
        float f5 = a2;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i2 = 0; i2 < a2; i2++) {
            float f8 = i2;
            int a3 = a.a((f8 * f6) + f);
            int a4 = a.a((f8 * f7) + f2);
            if (this.f7373a.b(a3, a4)) {
                return new l(a3, a4);
            }
        }
        return null;
    }

    private l[] a(l lVar, l lVar2, l lVar3, l lVar4) {
        float a2 = lVar.a();
        float b2 = lVar.b();
        float a3 = lVar2.a();
        float b3 = lVar2.b();
        float a4 = lVar3.a();
        float b4 = lVar3.b();
        float a5 = lVar4.a();
        float b5 = lVar4.b();
        return a2 < ((float) this.f7375c) / 2.0f ? new l[]{new l(a5 - 1.0f, b5 + 1.0f), new l(a3 + 1.0f, b3 + 1.0f), new l(a4 - 1.0f, b4 - 1.0f), new l(a2 + 1.0f, b2 - 1.0f)} : new l[]{new l(a5 + 1.0f, b5 + 1.0f), new l(a3 + 1.0f, b3 - 1.0f), new l(a4 - 1.0f, b4 + 1.0f), new l(a2 - 1.0f, b2 - 1.0f)};
    }

    private boolean a(int i2, int i3, int i4, boolean z) {
        if (z) {
            while (i2 <= i3) {
                if (this.f7373a.b(i2, i4)) {
                    return true;
                }
                i2++;
            }
            return false;
        }
        while (i2 <= i3) {
            if (this.f7373a.b(i4, i2)) {
                return true;
            }
            i2++;
        }
        return false;
    }
}
