package e.j.b.u.d;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import e.j.b.k;
import e.j.b.l;
import e.j.b.o.b;
import e.j.b.o.f;
import e.j.b.o.h;
import e.j.b.o.j;
import e.j.b.o.l.a;
import e.j.b.u.c.g;
import java.util.Map;

/* compiled from: Detector.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f11366a;

    /* renamed from: b  reason: collision with root package name */
    public l f11367b;

    public c(b bVar) {
        this.f11366a = bVar;
    }

    public final f a(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f11367b = map == null ? null : (l) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return a(new FinderPatternFinder(this.f11366a, this.f11367b).a(map));
    }

    public final float b(int i2, int i3, int i4, int i5) {
        float f2;
        int i6;
        float f3;
        float a2 = a(i2, i3, i4, i5);
        int i7 = i2 - (i4 - i2);
        int i8 = 0;
        if (i7 < 0) {
            f2 = i2 / (i2 - i7);
            i6 = 0;
        } else if (i7 >= this.f11366a.f()) {
            f2 = ((this.f11366a.f() - 1) - i2) / (i7 - i2);
            i6 = this.f11366a.f() - 1;
        } else {
            i6 = i7;
            f2 = 1.0f;
        }
        float f4 = i3;
        int i9 = (int) (f4 - ((i5 - i3) * f2));
        if (i9 < 0) {
            f3 = f4 / (i3 - i9);
        } else if (i9 >= this.f11366a.d()) {
            f3 = ((this.f11366a.d() - 1) - i3) / (i9 - i3);
            i8 = this.f11366a.d() - 1;
        } else {
            i8 = i9;
            f3 = 1.0f;
        }
        return (a2 + a(i2, i3, (int) (i2 + ((i6 - i2) * f3)), i8)) - 1.0f;
    }

    public final f a(e eVar) throws NotFoundException, FormatException {
        d b2 = eVar.b();
        d c2 = eVar.c();
        d a2 = eVar.a();
        float a3 = a(b2, c2, a2);
        if (a3 >= 1.0f) {
            int a4 = a(b2, c2, a2, a3);
            g b3 = g.b(a4);
            int c3 = b3.c() - 7;
            a aVar = null;
            if (b3.b().length > 0) {
                float a5 = (c2.a() - b2.a()) + a2.a();
                float b4 = (c2.b() - b2.b()) + a2.b();
                float f2 = 1.0f - (3.0f / c3);
                int a6 = (int) (b2.a() + ((a5 - b2.a()) * f2));
                int b5 = (int) (b2.b() + (f2 * (b4 - b2.b())));
                for (int i2 = 4; i2 <= 16; i2 <<= 1) {
                    try {
                        aVar = a(a3, a6, b5, i2);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new f(a(this.f11366a, a(b2, c2, a2, aVar, a4), a4), aVar == null ? new k[]{a2, b2, c2} : new k[]{a2, b2, c2, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static j a(k kVar, k kVar2, k kVar3, k kVar4, int i2) {
        float f2;
        float f3;
        float f4;
        float f5 = i2 - 3.5f;
        if (kVar4 != null) {
            f4 = f5 - 3.0f;
            f3 = kVar4.a();
            f2 = kVar4.b();
        } else {
            f3 = (kVar2.a() - kVar.a()) + kVar3.a();
            f2 = (kVar2.b() - kVar.b()) + kVar3.b();
            f4 = f5;
        }
        return j.a(3.5f, 3.5f, f5, 3.5f, f4, f4, 3.5f, f5, kVar.a(), kVar.b(), kVar2.a(), kVar2.b(), f3, f2, kVar3.a(), kVar3.b());
    }

    public static b a(b bVar, j jVar, int i2) throws NotFoundException {
        return h.a().a(bVar, i2, i2, jVar);
    }

    public static int a(k kVar, k kVar2, k kVar3, float f2) throws NotFoundException {
        int a2 = ((a.a(k.a(kVar, kVar2) / f2) + a.a(k.a(kVar, kVar3) / f2)) / 2) + 7;
        int i2 = a2 & 3;
        if (i2 == 0) {
            return a2 + 1;
        }
        if (i2 == 2) {
            return a2 - 1;
        }
        if (i2 != 3) {
            return a2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float a(k kVar, k kVar2, k kVar3) {
        return (a(kVar, kVar2) + a(kVar, kVar3)) / 2.0f;
    }

    public final float a(k kVar, k kVar2) {
        float b2 = b((int) kVar.a(), (int) kVar.b(), (int) kVar2.a(), (int) kVar2.b());
        float b3 = b((int) kVar2.a(), (int) kVar2.b(), (int) kVar.a(), (int) kVar.b());
        return Float.isNaN(b2) ? b3 / 7.0f : Float.isNaN(b3) ? b2 / 7.0f : (b2 + b3) / 14.0f;
    }

    public final float a(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        c cVar;
        boolean z;
        int i11 = 1;
        boolean z2 = Math.abs(i5 - i3) > Math.abs(i4 - i2);
        if (z2) {
            i6 = i2;
            i8 = i3;
            i7 = i4;
            i9 = i5;
        } else {
            i8 = i2;
            i6 = i3;
            i9 = i4;
            i7 = i5;
        }
        int abs = Math.abs(i9 - i8);
        int abs2 = Math.abs(i7 - i6);
        int i12 = (-abs) / 2;
        int i13 = -1;
        int i14 = i8 < i9 ? 1 : -1;
        if (i6 < i7) {
            i13 = 1;
        }
        int i15 = i9 + i14;
        int i16 = i6;
        int i17 = i12;
        int i18 = 0;
        int i19 = i8;
        while (true) {
            if (i19 == i15) {
                i10 = i15;
                break;
            }
            int i20 = z2 ? i16 : i19;
            int i21 = z2 ? i19 : i16;
            if (i18 == i11) {
                cVar = this;
                z2 = z2;
                i10 = i15;
                z = true;
            } else {
                cVar = this;
                z2 = z2;
                i10 = i15;
                z = false;
            }
            if (z == cVar.f11366a.b(i20, i21)) {
                if (i18 == 2) {
                    return a.a(i19, i16, i8, i6);
                }
                i18++;
            }
            i17 += abs2;
            if (i17 > 0) {
                if (i16 == i7) {
                    break;
                }
                i16 += i13;
                i17 -= abs;
            }
            i19 += i14;
            i15 = i10;
            i11 = 1;
        }
        if (i18 == 2) {
            return a.a(i10, i7, i8, i6);
        }
        return Float.NaN;
    }

    public final a a(float f2, int i2, int i3, float f3) throws NotFoundException {
        int i4 = (int) (f3 * f2);
        int max = Math.max(0, i2 - i4);
        int min = Math.min(this.f11366a.f() - 1, i2 + i4) - max;
        float f4 = 3.0f * f2;
        if (min >= f4) {
            int max2 = Math.max(0, i3 - i4);
            int min2 = Math.min(this.f11366a.d() - 1, i3 + i4) - max2;
            if (min2 >= f4) {
                return new b(this.f11366a, max, max2, min, min2, f2, this.f11367b).a();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
