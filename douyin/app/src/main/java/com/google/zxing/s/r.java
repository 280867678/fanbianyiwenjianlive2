package com.google.zxing.s;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.b;
import com.google.zxing.common.a;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: OneDReader.java */
/* loaded from: classes2.dex */
public abstract class r implements j {
    private k b(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int c2 = bVar.c();
        int b2 = bVar.b();
        a aVar = new a(c2);
        char c3 = 0;
        int i = 1;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int max = Math.max(1, b2 >> (z ? 8 : 5));
        int i2 = z ? b2 : 15;
        int i3 = b2 / 2;
        Map<DecodeHintType, ?> map2 = map;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i4 + 1;
            int i6 = i5 / 2;
            if (!((i4 & 1) == 0)) {
                i6 = -i6;
            }
            int i7 = (i6 * max) + i3;
            if (i7 < 0 || i7 >= b2) {
                break;
            }
            try {
                aVar = bVar.a(i7, aVar);
                EnumMap enumMap = map2;
                int i8 = 0;
                while (i8 < 2) {
                    if (i8 == i) {
                        aVar.g();
                        if (enumMap != null && enumMap.containsKey(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) {
                            EnumMap enumMap2 = new EnumMap(DecodeHintType.class);
                            enumMap2.putAll(enumMap);
                            enumMap2.remove(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                            enumMap = enumMap2;
                        }
                    }
                    try {
                        k a2 = a(i7, aVar, enumMap);
                        if (i8 == i) {
                            a2.a(ResultMetadataType.ORIENTATION, 180);
                            l[] e = a2.e();
                            if (e != null) {
                                float f = c2;
                                c2 = c2;
                                try {
                                    e[0] = new l((f - e[c3].a()) - 1.0f, e[c3].b());
                                } catch (ReaderException unused) {
                                    i8++;
                                    c3 = 0;
                                    i = 1;
                                }
                                try {
                                    e[1] = new l((f - e[1].a()) - 1.0f, e[1].b());
                                } catch (ReaderException unused2) {
                                    continue;
                                    i8++;
                                    c3 = 0;
                                    i = 1;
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
            i4 = i5;
            c3 = 0;
            i = 1;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public abstract k a(int i, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // com.google.zxing.j
    public k a(b bVar) throws NotFoundException, FormatException {
        return a(bVar, null);
    }

    @Override // com.google.zxing.j
    public void a() {
    }

    @Override // com.google.zxing.j
    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return b(bVar, map);
        } catch (NotFoundException e) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !bVar.e()) {
                throw e;
            }
            b f = bVar.f();
            k b2 = b(f, map);
            Map<ResultMetadataType, Object> d2 = b2.d();
            int i = 270;
            if (d2 != null && d2.containsKey(ResultMetadataType.ORIENTATION)) {
                i = (((Integer) d2.get(ResultMetadataType.ORIENTATION)).intValue() + 270) % 360;
            }
            b2.a(ResultMetadataType.ORIENTATION, Integer.valueOf(i));
            l[] e2 = b2.e();
            if (e2 != null) {
                int b3 = f.b();
                for (int i2 = 0; i2 < e2.length; i2++) {
                    e2[i2] = new l((b3 - e2[i2].b()) - 1.0f, e2[i2].a());
                }
            }
            return b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int e = aVar.e();
        if (i < e) {
            boolean z = !aVar.b(i);
            while (i < e) {
                if (aVar.b(i) == z) {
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
            if (i2 != length - 1 || i != e) {
                throw NotFoundException.getNotFoundInstance();
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void b(a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean b2 = aVar.b(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.b(i) != b2) {
                length--;
                b2 = !b2;
            }
        }
        if (length < 0) {
            a(aVar, i + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static float a(int[] iArr, int[] iArr2, float f) {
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
}
