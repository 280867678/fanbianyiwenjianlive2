package e.j.b.o.l;

import com.google.zxing.NotFoundException;
import e.j.b.k;

/* compiled from: WhiteRectangleDetector.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.o.b f11084a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11085b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11086c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11087d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11088e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11089f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11090g;

    public b(e.j.b.o.b bVar) throws NotFoundException {
        this(bVar, 10, bVar.f() / 2, bVar.d() / 2);
    }

    public k[] a() throws NotFoundException {
        boolean z;
        int i2 = this.f11087d;
        int i3 = this.f11088e;
        int i4 = this.f11090g;
        int i5 = this.f11089f;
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
                if ((z9 || !z3) && i3 < this.f11086c) {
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
            if (i3 < this.f11086c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i5 < this.f11085b) {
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
                if (i5 < this.f11085b) {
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
        k kVar = null;
        k kVar2 = null;
        for (int i8 = 1; kVar2 == null && i8 < i7; i8++) {
            kVar2 = a(i6, i5 - i8, i6 + i8, i5);
        }
        if (kVar2 != null) {
            k kVar3 = null;
            for (int i9 = 1; kVar3 == null && i9 < i7; i9++) {
                kVar3 = a(i6, i4 + i9, i6 + i9, i4);
            }
            if (kVar3 != null) {
                k kVar4 = null;
                for (int i10 = 1; kVar4 == null && i10 < i7; i10++) {
                    kVar4 = a(i3, i4 + i10, i3 - i10, i4);
                }
                if (kVar4 != null) {
                    for (int i11 = 1; kVar == null && i11 < i7; i11++) {
                        kVar = a(i3, i5 - i11, i3 - i11, i5);
                    }
                    if (kVar != null) {
                        return a(kVar, kVar2, kVar4, kVar3);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public b(e.j.b.o.b bVar, int i2, int i3, int i4) throws NotFoundException {
        this.f11084a = bVar;
        this.f11085b = bVar.d();
        this.f11086c = bVar.f();
        int i5 = i2 / 2;
        this.f11087d = i3 - i5;
        this.f11088e = i3 + i5;
        this.f11090g = i4 - i5;
        this.f11089f = i4 + i5;
        if (this.f11090g < 0 || this.f11087d < 0 || this.f11089f >= this.f11085b || this.f11088e >= this.f11086c) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public final k a(float f2, float f3, float f4, float f5) {
        int a2 = a.a(a.a(f2, f3, f4, f5));
        float f6 = a2;
        float f7 = (f4 - f2) / f6;
        float f8 = (f5 - f3) / f6;
        for (int i2 = 0; i2 < a2; i2++) {
            float f9 = i2;
            int a3 = a.a((f9 * f7) + f2);
            int a4 = a.a((f9 * f8) + f3);
            if (this.f11084a.b(a3, a4)) {
                return new k(a3, a4);
            }
        }
        return null;
    }

    public final k[] a(k kVar, k kVar2, k kVar3, k kVar4) {
        float a2 = kVar.a();
        float b2 = kVar.b();
        float a3 = kVar2.a();
        float b3 = kVar2.b();
        float a4 = kVar3.a();
        float b4 = kVar3.b();
        float a5 = kVar4.a();
        float b5 = kVar4.b();
        return a2 < ((float) this.f11086c) / 2.0f ? new k[]{new k(a5 - 1.0f, b5 + 1.0f), new k(a3 + 1.0f, b3 + 1.0f), new k(a4 - 1.0f, b4 - 1.0f), new k(a2 + 1.0f, b2 - 1.0f)} : new k[]{new k(a5 + 1.0f, b5 + 1.0f), new k(a3 + 1.0f, b3 - 1.0f), new k(a4 - 1.0f, b4 + 1.0f), new k(a2 - 1.0f, b2 - 1.0f)};
    }

    public final boolean a(int i2, int i3, int i4, boolean z) {
        if (z) {
            while (i2 <= i3) {
                if (this.f11084a.b(i2, i4)) {
                    return true;
                }
                i2++;
            }
            return false;
        }
        while (i2 <= i3) {
            if (this.f11084a.b(i4, i2)) {
                return true;
            }
            i2++;
        }
        return false;
    }
}
