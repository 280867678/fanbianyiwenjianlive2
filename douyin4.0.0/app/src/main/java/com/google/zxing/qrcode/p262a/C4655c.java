package com.google.zxing.qrcode.p262a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.PerspectiveTransform;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.qrcode.decoder.C4675h;
import java.util.Map;

/* compiled from: Detector.java */
/* renamed from: com.google.zxing.qrcode.a.c */
/* loaded from: classes2.dex */
public class C4655c {

    /* renamed from: a */
    private final BitMatrix f26456a;

    /* renamed from: b */
    private ResultPointCallback f26457b;

    public C4655c(BitMatrix bVar) {
        this.f26456a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final BitMatrix m15030a() {
        return this.f26456a;
    }

    /* renamed from: b */
    protected final ResultPointCallback m15021b() {
        return this.f26457b;
    }

    /* renamed from: c */
    public DetectorResult m15018c() throws NotFoundException, FormatException {
        return m15019b(null);
    }

    /* renamed from: b */
    public final DetectorResult m15019b(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f26457b = map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return m15022a(new FinderPatternFinder(this.f26456a, this.f26457b).m15004b(map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final DetectorResult m15022a(FinderPatternInfo fVar) throws NotFoundException, FormatException {
        C4656d b = fVar.m14993b();
        C4656d c = fVar.m14992c();
        C4656d a = fVar.m14994a();
        float a2 = m15025a(b, c, a);
        if (a2 >= 1.0f) {
            int a3 = m15024a(b, c, a, a2);
            C4675h a4 = C4675h.m14882a(a3);
            int d = a4.m14876d() - 7;
            AlignmentPattern aVar = null;
            if (a4.m14880b().length > 0) {
                float a5 = (c.m15253a() - b.m15253a()) + a.m15253a();
                float b2 = (c.m15249b() - b.m15249b()) + a.m15249b();
                float f = 1.0f - (3.0f / d);
                int a6 = (int) (b.m15253a() + ((a5 - b.m15253a()) * f));
                int b3 = (int) (b.m15249b() + (f * (b2 - b.m15249b())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVar = m15029a(a2, a6, b3, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new DetectorResult(m15027a(this.f26456a, m15023a(b, c, a, aVar, a3), a3), aVar == null ? new ResultPoint[]{a, b, c} : new ResultPoint[]{a, b, c, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static PerspectiveTransform m15023a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i) {
        float f;
        float f2;
        float f3;
        float f4 = i - 3.5f;
        if (lVar4 != null) {
            f3 = f4 - 3.0f;
            f2 = lVar4.m15253a();
            f = lVar4.m15249b();
        } else {
            f2 = (lVar2.m15253a() - lVar.m15253a()) + lVar3.m15253a();
            f = (lVar2.m15249b() - lVar.m15249b()) + lVar3.m15249b();
            f3 = f4;
        }
        return PerspectiveTransform.m15631a(3.5f, 3.5f, f4, 3.5f, f3, f3, 3.5f, f4, lVar.m15253a(), lVar.m15249b(), lVar2.m15253a(), lVar2.m15249b(), f2, f, lVar3.m15253a(), lVar3.m15249b());
    }

    /* renamed from: a */
    private static BitMatrix m15027a(BitMatrix bVar, PerspectiveTransform jVar, int i) throws NotFoundException {
        return GridSampler.m15644a().mo15642a(bVar, i, i, jVar);
    }

    /* renamed from: a */
    private static int m15024a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, float f) throws NotFoundException {
        int a = ((C4629a.m15701a(ResultPoint.m15252a(lVar, lVar2) / f) + C4629a.m15701a(ResultPoint.m15252a(lVar, lVar3) / f)) / 2) + 7;
        int i = a & 3;
        if (i == 0) {
            return a + 1;
        }
        switch (i) {
            case 2:
                return a - 1;
            case 3:
                throw NotFoundException.getNotFoundInstance();
            default:
                return a;
        }
    }

    /* renamed from: a */
    protected final float m15025a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3) {
        return (m15026a(lVar, lVar2) + m15026a(lVar, lVar3)) / 2.0f;
    }

    /* renamed from: a */
    private float m15026a(ResultPoint lVar, ResultPoint lVar2) {
        float a = m15028a((int) lVar.m15253a(), (int) lVar.m15249b(), (int) lVar2.m15253a(), (int) lVar2.m15249b());
        float a2 = m15028a((int) lVar2.m15253a(), (int) lVar2.m15249b(), (int) lVar.m15253a(), (int) lVar.m15249b());
        return Float.isNaN(a) ? a2 / 7.0f : Float.isNaN(a2) ? a / 7.0f : (a + a2) / 14.0f;
    }

    /* renamed from: a */
    private float m15028a(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float b = m15020b(i, i2, i3, i4);
        int i6 = i - (i3 - i);
        int i7 = 0;
        if (i6 < 0) {
            f = i / (i - i6);
            i5 = 0;
        } else if (i6 >= this.f26456a.m15672f()) {
            f = ((this.f26456a.m15672f() - 1) - i) / (i6 - i);
            i5 = this.f26456a.m15672f() - 1;
        } else {
            i5 = i6;
            f = 1.0f;
        }
        float f3 = i2;
        int i8 = (int) (f3 - ((i4 - i2) * f));
        if (i8 < 0) {
            f2 = f3 / (i2 - i8);
        } else if (i8 >= this.f26456a.m15671g()) {
            f2 = ((this.f26456a.m15671g() - 1) - i2) / (i8 - i2);
            i7 = this.f26456a.m15671g() - 1;
        } else {
            i7 = i8;
            f2 = 1.0f;
        }
        return (b + m15020b(i, i2, (int) (i + ((i5 - i) * f2)), i7)) - 1.0f;
    }

    /* renamed from: b */
    private float m15020b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C4655c cVar;
        boolean z;
        int i11 = 1;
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
        int i12 = (-abs) / 2;
        int i13 = -1;
        int i14 = i7 < i8 ? 1 : -1;
        if (i5 < i6) {
            i13 = 1;
        }
        int i15 = i8 + i14;
        int i16 = i5;
        int i17 = i12;
        int i18 = 0;
        int i19 = i7;
        while (true) {
            if (i19 == i15) {
                i9 = i15;
                i10 = 2;
                break;
            }
            int i20 = z2 ? i16 : i19;
            int i21 = z2 ? i19 : i16;
            if (i18 == i11) {
                cVar = this;
                z2 = z2;
                i9 = i15;
                z = true;
            } else {
                cVar = this;
                z2 = z2;
                i9 = i15;
                z = false;
            }
            if (z == cVar.f26456a.m15689a(i20, i21)) {
                if (i18 == 2) {
                    return C4629a.m15699a(i19, i16, i7, i5);
                }
                i18++;
            }
            i17 += abs2;
            if (i17 > 0) {
                if (i16 == i6) {
                    i10 = 2;
                    break;
                }
                i16 += i13;
                i17 -= abs;
            }
            i19 += i14;
            i15 = i9;
            i11 = 1;
        }
        if (i18 == i10) {
            return C4629a.m15699a(i9, i6, i7, i5);
        }
        return Float.NaN;
    }

    /* renamed from: a */
    protected final AlignmentPattern m15029a(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f26456a.m15672f() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f26456a.m15671g() - 1, i2 + i3) - max2;
            if (min2 >= f3) {
                return new AlignmentPatternFinder(this.f26456a, max, max2, min, min2, f, this.f26457b).m15035a();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
