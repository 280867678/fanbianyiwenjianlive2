package e.j.b.s;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import e.j.b.b;
import e.j.b.i;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.a;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: OneDReader.java */
/* loaded from: classes.dex */
public abstract class q implements i {
    public abstract j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // e.j.b.i
    public j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return b(bVar, map);
        } catch (NotFoundException e2) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !bVar.d()) {
                throw e2;
            }
            bVar.e();
            throw null;
        }
    }

    public final j b(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int c2 = bVar.c();
        int b2 = bVar.b();
        a aVar = new a(c2);
        char c3 = 0;
        int i2 = 1;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int max = Math.max(1, b2 >> (z ? 8 : 5));
        int i3 = z ? b2 : 15;
        int i4 = b2 / 2;
        Map<DecodeHintType, ?> map2 = map;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if (!((i5 & 1) == 0)) {
                i7 = -i7;
            }
            int i8 = (i7 * max) + i4;
            if (i8 < 0 || i8 >= b2) {
                break;
            }
            try {
                aVar = bVar.a(i8, aVar);
                EnumMap enumMap = map2;
                int i9 = 0;
                while (i9 < 2) {
                    if (i9 == i2) {
                        aVar.e();
                        if (enumMap != null && enumMap.containsKey(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) {
                            EnumMap enumMap2 = new EnumMap(DecodeHintType.class);
                            enumMap2.putAll(enumMap);
                            enumMap2.remove(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                            enumMap = enumMap2;
                        }
                    }
                    try {
                        j a2 = a(i8, aVar, enumMap);
                        if (i9 == i2) {
                            a2.a(ResultMetadataType.ORIENTATION, 180);
                            k[] d2 = a2.d();
                            if (d2 != null) {
                                float f2 = c2;
                                c2 = c2;
                                try {
                                    d2[0] = new k((f2 - d2[c3].a()) - 1.0f, d2[c3].b());
                                } catch (ReaderException unused) {
                                    i9++;
                                    c3 = 0;
                                    i2 = 1;
                                }
                                try {
                                    d2[1] = new k((f2 - d2[1].a()) - 1.0f, d2[1].b());
                                } catch (ReaderException unused2) {
                                    continue;
                                    i9++;
                                    c3 = 0;
                                    i2 = 1;
                                }
                            }
                        }
                        return a2;
                    } catch (ReaderException unused3) {
                        c2 = c2;
                    }
                }
                c2 = c2;
                map2 = enumMap;
            } catch (NotFoundException unused4) {
                c2 = c2;
            }
            i5 = i6;
            c3 = 0;
            i2 = 1;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // e.j.b.i
    public void reset() {
    }

    public static void a(a aVar, int i2, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i3 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int c2 = aVar.c();
        if (i2 < c2) {
            boolean z = !aVar.b(i2);
            while (i2 < c2) {
                if (aVar.b(i2) == z) {
                    i3++;
                    if (i3 == length) {
                        break;
                    }
                    iArr[i3] = 1;
                    z = !z;
                } else {
                    iArr[i3] = iArr[i3] + 1;
                }
                i2++;
            }
            if (i3 == length) {
                return;
            }
            if (i3 != length - 1 || i2 != c2) {
                throw NotFoundException.getNotFoundInstance();
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static float a(int[] iArr, int[] iArr2, float f2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i2 += iArr[i4];
            i3 += iArr2[i4];
        }
        if (i2 < i3) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i2;
        float f4 = f3 / i3;
        float f5 = f2 * f4;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < length; i5++) {
            float f7 = iArr2[i5] * f4;
            float f8 = iArr[i5];
            float f9 = f8 > f7 ? f8 - f7 : f7 - f8;
            if (f9 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f9;
        }
        return f6 / f3;
    }

    public static void b(a aVar, int i2, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean b2 = aVar.b(i2);
        while (i2 > 0 && length >= 0) {
            i2--;
            if (aVar.b(i2) != b2) {
                length--;
                b2 = !b2;
            }
        }
        if (length < 0) {
            a(aVar, i2 + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
