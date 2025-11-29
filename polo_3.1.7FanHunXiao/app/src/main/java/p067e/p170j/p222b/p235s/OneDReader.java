package p067e.p170j.p222b.p235s;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.q */
/* loaded from: classes.dex */
public abstract class OneDReader implements Reader {
    /* renamed from: a */
    public abstract Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return m5483b(bVar, map);
        } catch (NotFoundException e) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !bVar.m5930d()) {
                throw e;
            }
            bVar.m5929e();
            throw null;
        }
    }

    /* renamed from: b */
    public final Result m5483b(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int c = bVar.m5931c();
        int b = bVar.m5932b();
        BitArray aVar = new BitArray(c);
        char c2 = 0;
        int i = 1;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int max = Math.max(1, b >> (z ? 8 : 5));
        int i2 = z ? b : 15;
        int i3 = b / 2;
        Map<DecodeHintType, ?> map2 = map;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i4 + 1;
            int i6 = i5 / 2;
            if (!((i4 & 1) == 0)) {
                i6 = -i6;
            }
            int i7 = (i6 * max) + i3;
            if (i7 < 0 || i7 >= b) {
                break;
            }
            try {
                aVar = bVar.m5933a(i7, aVar);
                EnumMap enumMap = map2;
                int i8 = 0;
                while (i8 < 2) {
                    if (i8 == i) {
                        aVar.m5826e();
                        if (enumMap != null && enumMap.containsKey(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) {
                            EnumMap enumMap2 = new EnumMap(DecodeHintType.class);
                            enumMap2.putAll(enumMap);
                            enumMap2.remove(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                            enumMap = enumMap2;
                        }
                    }
                    try {
                        Result a = mo5467a(i7, aVar, enumMap);
                        if (i8 == i) {
                            a.m5915a(ResultMetadataType.ORIENTATION, 180);
                            ResultPoint[] d = a.m5910d();
                            if (d != null) {
                                float f = c;
                                c = c;
                                try {
                                    d[0] = new ResultPoint((f - d[c2].m5908a()) - 1.0f, d[c2].m5904b());
                                } catch (ReaderException unused) {
                                    i8++;
                                    c2 = 0;
                                    i = 1;
                                }
                                try {
                                    d[1] = new ResultPoint((f - d[1].m5908a()) - 1.0f, d[1].m5904b());
                                } catch (ReaderException unused2) {
                                    continue;
                                    i8++;
                                    c2 = 0;
                                    i = 1;
                                }
                            }
                        }
                        return a;
                    } catch (ReaderException unused3) {
                        c = c;
                    }
                }
                c = c;
                map2 = enumMap;
            } catch (NotFoundException unused4) {
                c = c;
            }
            i4 = i5;
            c2 = 0;
            i = 1;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }

    /* renamed from: a */
    public static void m5485a(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int c = aVar.m5830c();
        if (i < c) {
            boolean z = !aVar.m5833b(i);
            while (i < c) {
                if (aVar.m5833b(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                } else {
                    iArr[i2] = iArr[i2] + 1;
                }
                i++;
            }
            if (i2 == length) {
                return;
            }
            if (i2 != length - 1 || i != c) {
                throw NotFoundException.getNotFoundInstance();
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static float m5484a(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    /* renamed from: b */
    public static void m5482b(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean b = aVar.m5833b(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.m5833b(i) != b) {
                length--;
                b = !b;
            }
        }
        if (length < 0) {
            m5485a(aVar, i + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
