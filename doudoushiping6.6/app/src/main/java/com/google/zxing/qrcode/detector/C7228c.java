package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.AbstractC7067h;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7065f;
import com.google.zxing.common.C7069j;
import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.qrcode.decoder.C7222g;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.detector.c */
/* loaded from: classes4.dex */
public class C7228c {

    /* renamed from: a */
    private final C7061b f23848a;

    /* renamed from: b */
    private AbstractC7109m f23849b;

    public C7228c(C7061b bVar) {
        this.f23848a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final C7061b m45997a() {
        return this.f23848a;
    }

    /* renamed from: b */
    protected final AbstractC7109m m45988b() {
        return this.f23849b;
    }

    /* renamed from: c */
    public C7065f m45985c() throws NotFoundException, FormatException {
        return m45986b(null);
    }

    /* renamed from: b */
    public final C7065f m45986b(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f23849b = map == null ? null : (AbstractC7109m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return m45989a(new FinderPatternFinder(this.f23848a, this.f23849b).m46012b(map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final C7065f m45989a(C7230e eVar) throws NotFoundException, FormatException {
        C7229d b = eVar.m45979b();
        C7229d c = eVar.m45978c();
        C7229d a = eVar.m45980a();
        float a2 = m45992a(b, c, a);
        if (a2 >= 1.0f) {
            int a3 = m45991a(b, c, a, a2);
            C7222g a4 = C7222g.m46037a(a3);
            int d = a4.m46031d() - 7;
            C7226a aVar = null;
            if (a4.m46035b().length > 0) {
                float a5 = (c.m46545a() - b.m46545a()) + a.m46545a();
                float b2 = (c.m46541b() - b.m46541b()) + a.m46541b();
                float f = 1.0f - (3.0f / d);
                int a6 = (int) (b.m46545a() + ((a5 - b.m46545a()) * f));
                int b3 = (int) (b.m46541b() + (f * (b2 - b.m46541b())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVar = m45996a(a2, a6, b3, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new C7065f(m45994a(this.f23848a, m45990a(b, c, a, aVar, a3), a3), aVar == null ? new C7108l[]{a, b, c} : new C7108l[]{a, b, c, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static C7069j m45990a(C7108l lVar, C7108l lVar2, C7108l lVar3, C7108l lVar4, int i) {
        float f;
        float f2;
        float f3;
        float f4 = i - 3.5f;
        if (lVar4 != null) {
            f3 = f4 - 3.0f;
            f2 = lVar4.m46545a();
            f = lVar4.m46541b();
        } else {
            f2 = (lVar2.m46545a() - lVar.m46545a()) + lVar3.m46545a();
            f = (lVar2.m46541b() - lVar.m46541b()) + lVar3.m46541b();
            f3 = f4;
        }
        return C7069j.m46735a(3.5f, 3.5f, f4, 3.5f, f3, f3, 3.5f, f4, lVar.m46545a(), lVar.m46541b(), lVar2.m46545a(), lVar2.m46541b(), f2, f, lVar3.m46545a(), lVar3.m46541b());
    }

    /* renamed from: a */
    private static C7061b m45994a(C7061b bVar, C7069j jVar, int i) throws NotFoundException {
        return AbstractC7067h.m46748a().mo46746a(bVar, i, i, jVar);
    }

    /* renamed from: a */
    private static int m45991a(C7108l lVar, C7108l lVar2, C7108l lVar3, float f) throws NotFoundException {
        int a = ((C7058a.m46805a(C7108l.m46544a(lVar, lVar2) / f) + C7058a.m46805a(C7108l.m46544a(lVar, lVar3) / f)) / 2) + 7;
        int i = a & 3;
        if (i == 0) {
            return a + 1;
        }
        if (i == 2) {
            return a - 1;
        }
        if (i != 3) {
            return a;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    protected final float m45992a(C7108l lVar, C7108l lVar2, C7108l lVar3) {
        return (m45993a(lVar, lVar2) + m45993a(lVar, lVar3)) / 2.0f;
    }

    /* renamed from: a */
    private float m45993a(C7108l lVar, C7108l lVar2) {
        float a = m45995a((int) lVar.m46545a(), (int) lVar.m46541b(), (int) lVar2.m46545a(), (int) lVar2.m46541b());
        float a2 = m45995a((int) lVar2.m46545a(), (int) lVar2.m46541b(), (int) lVar.m46545a(), (int) lVar.m46541b());
        return Float.isNaN(a) ? a2 / 7.0f : Float.isNaN(a2) ? a / 7.0f : (a + a2) / 14.0f;
    }

    /* renamed from: a */
    private float m45995a(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float b = m45987b(i, i2, i3, i4);
        int i6 = i - (i3 - i);
        int i7 = 0;
        if (i6 < 0) {
            f = i / (i - i6);
            i5 = 0;
        } else if (i6 >= this.f23848a.m46776f()) {
            f = ((this.f23848a.m46776f() - 1) - i) / (i6 - i);
            i5 = this.f23848a.m46776f() - 1;
        } else {
            i5 = i6;
            f = 1.0f;
        }
        float f3 = i2;
        int i8 = (int) (f3 - ((i4 - i2) * f));
        if (i8 < 0) {
            f2 = f3 / (i2 - i8);
        } else if (i8 >= this.f23848a.m46775g()) {
            f2 = ((this.f23848a.m46775g() - 1) - i2) / (i8 - i2);
            i7 = this.f23848a.m46775g() - 1;
        } else {
            i7 = i8;
            f2 = 1.0f;
        }
        return (b + m45987b(i, i2, (int) (i + ((i5 - i) * f2)), i7)) - 1.0f;
    }

    /* renamed from: b */
    private float m45987b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        C7228c cVar;
        boolean z2;
        int i10 = 1;
        boolean z3 = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z3) {
            i5 = i;
            i7 = i2;
            i6 = i3;
            i8 = i4;
        } else {
            i7 = i;
            i5 = i2;
            i8 = i3;
            i6 = i4;
        }
        int abs = Math.abs(i8 - i7);
        int abs2 = Math.abs(i6 - i5);
        int i11 = (-abs) / 2;
        int i12 = -1;
        int i13 = i7 < i8 ? 1 : -1;
        if (i5 < i6) {
            i12 = 1;
        }
        int i14 = i8 + i13;
        int i15 = i5;
        int i16 = i11;
        int i17 = 0;
        int i18 = i7;
        while (true) {
            if (i18 == i14) {
                i9 = i14;
                break;
            }
            int i19 = z3 ? i15 : i18;
            int i20 = z3 ? i18 : i15;
            if (i17 == i10) {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == cVar.f23848a.m46793a(i19, i20)) {
                if (i17 == 2) {
                    return C7058a.m46803a(i18, i15, i7, i5);
                }
                i17++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i15 == i6) {
                    break;
                }
                i15 += i12;
                i16 -= abs;
            }
            i18 += i13;
            i14 = i9;
            z3 = z;
            i10 = 1;
        }
        if (i17 == 2) {
            return C7058a.m46803a(i9, i6, i7, i5);
        }
        return Float.NaN;
    }

    /* renamed from: a */
    protected final C7226a m45996a(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f23848a.m46776f() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f23848a.m46775g() - 1, i2 + i3) - max2;
            if (min2 >= f3) {
                return new C7227b(this.f23848a, max, max2, min, min2, f, this.f23849b).m46002a();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
