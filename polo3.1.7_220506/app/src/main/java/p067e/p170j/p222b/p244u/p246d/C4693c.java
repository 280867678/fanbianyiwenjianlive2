package p067e.p170j.p222b.p244u.p246d;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.util.Map;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DetectorResult;
import p067e.p170j.p222b.p226o.GridSampler;
import p067e.p170j.p222b.p226o.PerspectiveTransform;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p244u.p245c.C4690g;

/* compiled from: Detector.java */
/* renamed from: e.j.b.u.d.c */
/* loaded from: classes.dex */
public class C4693c {

    /* renamed from: a */
    public final BitMatrix f17010a;

    /* renamed from: b */
    public ResultPointCallback f17011b;

    public C4693c(BitMatrix bVar) {
        this.f17010a = bVar;
    }

    /* renamed from: a */
    public final DetectorResult m5212a(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f17011b = map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return m5213a(new FinderPatternFinder(this.f17010a, this.f17011b).m18805a(map));
    }

    /* renamed from: b */
    public final float m5211b(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float a = m5219a(i, i2, i3, i4);
        int i6 = i - (i3 - i);
        int i7 = 0;
        if (i6 < 0) {
            f = i / (i - i6);
            i5 = 0;
        } else if (i6 >= this.f17010a.m5810f()) {
            f = ((this.f17010a.m5810f() - 1) - i) / (i6 - i);
            i5 = this.f17010a.m5810f() - 1;
        } else {
            i5 = i6;
            f = 1.0f;
        }
        float f3 = i2;
        int i8 = (int) (f3 - ((i4 - i2) * f));
        if (i8 < 0) {
            f2 = f3 / (i2 - i8);
        } else if (i8 >= this.f17010a.m5812d()) {
            f2 = ((this.f17010a.m5812d() - 1) - i2) / (i8 - i2);
            i7 = this.f17010a.m5812d() - 1;
        } else {
            i7 = i8;
            f2 = 1.0f;
        }
        return (a + m5219a(i, i2, (int) (i + ((i5 - i) * f2)), i7)) - 1.0f;
    }

    /* renamed from: a */
    public final DetectorResult m5213a(FinderPatternInfo eVar) throws NotFoundException, FormatException {
        C4694d b = eVar.m5205b();
        C4694d c = eVar.m5204c();
        C4694d a = eVar.m5206a();
        float a2 = m5217a(b, c, a);
        if (a2 >= 1.0f) {
            int a3 = m5216a(b, c, a, a2);
            C4690g b2 = C4690g.m5239b(a3);
            int c2 = b2.m5238c() - 7;
            AlignmentPattern aVar = null;
            if (b2.m5240b().length > 0) {
                float a4 = (c.m5908a() - b.m5908a()) + a.m5908a();
                float b3 = (c.m5904b() - b.m5904b()) + a.m5904b();
                float f = 1.0f - (3.0f / c2);
                int a5 = (int) (b.m5908a() + ((a4 - b.m5908a()) * f));
                int b4 = (int) (b.m5904b() + (f * (b3 - b.m5904b())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVar = m5220a(a2, a5, b4, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new DetectorResult(m5214a(this.f17010a, m5215a(b, c, a, aVar, a3), a3), aVar == null ? new ResultPoint[]{a, b, c} : new ResultPoint[]{a, b, c, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static PerspectiveTransform m5215a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4, int i) {
        float f;
        float f2;
        float f3;
        float f4 = i - 3.5f;
        if (kVar4 != null) {
            f3 = f4 - 3.0f;
            f2 = kVar4.m5908a();
            f = kVar4.m5904b();
        } else {
            f2 = (kVar2.m5908a() - kVar.m5908a()) + kVar3.m5908a();
            f = (kVar2.m5904b() - kVar.m5904b()) + kVar3.m5904b();
            f3 = f4;
        }
        return PerspectiveTransform.m5775a(3.5f, 3.5f, f4, 3.5f, f3, f3, 3.5f, f4, kVar.m5908a(), kVar.m5904b(), kVar2.m5908a(), kVar2.m5904b(), f2, f, kVar3.m5908a(), kVar3.m5904b());
    }

    /* renamed from: a */
    public static BitMatrix m5214a(BitMatrix bVar, PerspectiveTransform jVar, int i) throws NotFoundException {
        return GridSampler.m5786a().mo5784a(bVar, i, i, jVar);
    }

    /* renamed from: a */
    public static int m5216a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, float f) throws NotFoundException {
        int a = ((MathUtils.m5770a(ResultPoint.m5907a(kVar, kVar2) / f) + MathUtils.m5770a(ResultPoint.m5907a(kVar, kVar3) / f)) / 2) + 7;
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
    public final float m5217a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3) {
        return (m5218a(kVar, kVar2) + m5218a(kVar, kVar3)) / 2.0f;
    }

    /* renamed from: a */
    public final float m5218a(ResultPoint kVar, ResultPoint kVar2) {
        float b = m5211b((int) kVar.m5908a(), (int) kVar.m5904b(), (int) kVar2.m5908a(), (int) kVar2.m5904b());
        float b2 = m5211b((int) kVar2.m5908a(), (int) kVar2.m5904b(), (int) kVar.m5908a(), (int) kVar.m5904b());
        return Float.isNaN(b) ? b2 / 7.0f : Float.isNaN(b2) ? b / 7.0f : (b + b2) / 14.0f;
    }

    /* renamed from: a */
    public final float m5219a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        C4693c cVar;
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
            if (z == cVar.f17010a.m5816b(i19, i20)) {
                if (i17 == 2) {
                    return MathUtils.m5768a(i18, i15, i7, i5);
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
            return MathUtils.m5768a(i9, i6, i7, i5);
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final AlignmentPattern m5220a(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f17010a.m5810f() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f17010a.m5812d() - 1, i2 + i3) - max2;
            if (min2 >= f3) {
                return new AlignmentPatternFinder(this.f17010a, max, max2, min, min2, f, this.f17011b).m5225a();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
