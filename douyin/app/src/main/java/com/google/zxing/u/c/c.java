package com.google.zxing.u.c;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.common.j;
import com.google.zxing.common.l.a;
import com.google.zxing.l;
import com.google.zxing.m;
import com.google.zxing.qrcode.decoder.h;
import java.util.Map;

/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f7708a;

    /* renamed from: b  reason: collision with root package name */
    private m f7709b;

    public c(b bVar) {
        this.f7708a = bVar;
    }

    public f a() throws NotFoundException, FormatException {
        return a((Map<DecodeHintType, ?>) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final b b() {
        return this.f7708a;
    }

    protected final m c() {
        return this.f7709b;
    }

    private float b(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float a2 = a(i, i2, i3, i4);
        int i6 = i - (i3 - i);
        int i7 = 0;
        if (i6 < 0) {
            f = i / (i - i6);
            i5 = 0;
        } else if (i6 >= this.f7708a.i()) {
            f = ((this.f7708a.i() - 1) - i) / (i6 - i);
            i5 = this.f7708a.i() - 1;
        } else {
            i5 = i6;
            f = 1.0f;
        }
        float f3 = i2;
        int i8 = (int) (f3 - ((i4 - i2) * f));
        if (i8 < 0) {
            f2 = f3 / (i2 - i8);
        } else if (i8 >= this.f7708a.f()) {
            f2 = ((this.f7708a.f() - 1) - i2) / (i8 - i2);
            i7 = this.f7708a.f() - 1;
        } else {
            i7 = i8;
            f2 = 1.0f;
        }
        return (a2 + a(i, i2, (int) (i + ((i5 - i) * f2)), i7)) - 1.0f;
    }

    public final f a(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f7709b = map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return a(new e(this.f7708a, this.f7709b).a(map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final f a(f fVar) throws NotFoundException, FormatException {
        d b2 = fVar.b();
        d c2 = fVar.c();
        d a2 = fVar.a();
        float a3 = a(b2, c2, a2);
        if (a3 >= 1.0f) {
            int a4 = a(b2, c2, a2, a3);
            h b3 = h.b(a4);
            int c3 = b3.c() - 7;
            a aVar = null;
            if (b3.b().length > 0) {
                float a5 = (c2.a() - b2.a()) + a2.a();
                float b4 = (c2.b() - b2.b()) + a2.b();
                float f = 1.0f - (3.0f / c3);
                int a6 = (int) (b2.a() + ((a5 - b2.a()) * f));
                int b5 = (int) (b2.b() + (f * (b4 - b2.b())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVar = a(a3, a6, b5, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new f(a(this.f7708a, a(b2, c2, a2, aVar, a4), a4), aVar == null ? new l[]{a2, b2, c2} : new l[]{a2, b2, c2, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static j a(l lVar, l lVar2, l lVar3, l lVar4, int i) {
        float f;
        float f2;
        float f3;
        float f4 = i - 3.5f;
        if (lVar4 != null) {
            f3 = f4 - 3.0f;
            f2 = lVar4.a();
            f = lVar4.b();
        } else {
            f2 = (lVar2.a() - lVar.a()) + lVar3.a();
            f = (lVar2.b() - lVar.b()) + lVar3.b();
            f3 = f4;
        }
        return j.a(3.5f, 3.5f, f4, 3.5f, f3, f3, 3.5f, f4, lVar.a(), lVar.b(), lVar2.a(), lVar2.b(), f2, f, lVar3.a(), lVar3.b());
    }

    private static b a(b bVar, j jVar, int i) throws NotFoundException {
        return com.google.zxing.common.h.a().a(bVar, i, i, jVar);
    }

    private static int a(l lVar, l lVar2, l lVar3, float f) throws NotFoundException {
        int a2 = ((a.a(l.a(lVar, lVar2) / f) + a.a(l.a(lVar, lVar3) / f)) / 2) + 7;
        int i = a2 & 3;
        if (i == 0) {
            return a2 + 1;
        }
        if (i == 2) {
            return a2 - 1;
        }
        if (i != 3) {
            return a2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    protected final float a(l lVar, l lVar2, l lVar3) {
        return (a(lVar, lVar2) + a(lVar, lVar3)) / 2.0f;
    }

    private float a(l lVar, l lVar2) {
        float b2 = b((int) lVar.a(), (int) lVar.b(), (int) lVar2.a(), (int) lVar2.b());
        float b3 = b((int) lVar2.a(), (int) lVar2.b(), (int) lVar.a(), (int) lVar.b());
        return Float.isNaN(b2) ? b3 / 7.0f : Float.isNaN(b3) ? b2 / 7.0f : (b2 + b3) / 14.0f;
    }

    private float a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        c cVar;
        boolean z;
        int i10 = 1;
        boolean z2 = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z2) {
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
            int i19 = z2 ? i15 : i18;
            int i20 = z2 ? i18 : i15;
            if (i17 == i10) {
                cVar = this;
                z2 = z2;
                i9 = i14;
                z = true;
            } else {
                cVar = this;
                z2 = z2;
                i9 = i14;
                z = false;
            }
            if (z == cVar.f7708a.b(i19, i20)) {
                if (i17 == 2) {
                    return a.a(i18, i15, i7, i5);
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
            i10 = 1;
        }
        if (i17 == 2) {
            return a.a(i9, i6, i7, i5);
        }
        return Float.NaN;
    }

    protected final a a(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f7708a.i() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f7708a.f() - 1, i2 + i3) - max2;
            if (min2 >= f3) {
                return new b(this.f7708a, max, max2, min, min2, f, this.f7709b).a();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
