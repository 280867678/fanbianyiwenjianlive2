package com.google.zxing.oned;

import com.google.zxing.AbstractC7106j;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7057a;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.zxing.oned.q */
/* loaded from: classes4.dex */
public abstract class AbstractC7134q implements AbstractC7106j {
    /* renamed from: a */
    public abstract C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, FormatException {
        return mo46148a(bVar, null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return m46494b(bVar, map);
        } catch (NotFoundException e) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !bVar.m46997e()) {
                throw e;
            }
            C7019b f = bVar.m46996f();
            C7107k b = m46494b(f, map);
            Map<ResultMetadataType, Object> f2 = b.m46547f();
            int i = 270;
            if (f2 != null && f2.containsKey(ResultMetadataType.ORIENTATION)) {
                i = (((Integer) f2.get(ResultMetadataType.ORIENTATION)).intValue() + 270) % 360;
            }
            b.m46554a(ResultMetadataType.ORIENTATION, Integer.valueOf(i));
            C7108l[] d = b.m46549d();
            if (d != null) {
                int b2 = f.m47000b();
                for (int i2 = 0; i2 < d.length; i2++) {
                    d[i2] = new C7108l((b2 - d[i2].m46541b()) - 1.0f, d[i2].m46545a());
                }
            }
            return b;
        }
    }

    /* renamed from: b */
    private C7107k m46494b(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int i;
        int i2;
        int a = bVar.m47003a();
        int b = bVar.m47000b();
        C7057a aVar = new C7057a(a);
        char c = 0;
        int i3 = 1;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int max = Math.max(1, b >> (z ? 8 : 5));
        int i4 = z ? b : 15;
        int i5 = b / 2;
        Map<DecodeHintType, ?> map2 = map;
        int i6 = 0;
        while (i6 < i4) {
            int i7 = i6 + 1;
            int i8 = i7 / 2;
            if (!((i6 & 1) == 0)) {
                i8 = -i8;
            }
            int i9 = (i8 * max) + i5;
            if (i9 < 0 || i9 >= b) {
                break;
            }
            try {
                aVar = bVar.m47001a(i9, aVar);
                EnumMap enumMap = map2;
                int i10 = 0;
                while (i10 < 2) {
                    if (i10 == i3) {
                        aVar.m46810e();
                        if (enumMap != null && enumMap.containsKey(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) {
                            EnumMap enumMap2 = new EnumMap(DecodeHintType.class);
                            enumMap2.putAll(enumMap);
                            enumMap2.remove(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                            enumMap = enumMap2;
                        }
                    }
                    try {
                        C7107k a2 = mo46369a(i9, aVar, enumMap);
                        if (i10 == i3) {
                            a2.m46554a(ResultMetadataType.ORIENTATION, 180);
                            C7108l[] d = a2.m46549d();
                            if (d != null) {
                                float f = a;
                                i2 = a;
                                try {
                                    d[0] = new C7108l((f - d[c].m46545a()) - 1.0f, d[c].m46541b());
                                } catch (ReaderException unused) {
                                    i10++;
                                    a = i2;
                                    c = 0;
                                    i3 = 1;
                                }
                                try {
                                    d[1] = new C7108l((f - d[1].m46545a()) - 1.0f, d[1].m46541b());
                                } catch (ReaderException unused2) {
                                    continue;
                                    i10++;
                                    a = i2;
                                    c = 0;
                                    i3 = 1;
                                }
                            }
                        }
                        return a2;
                    } catch (ReaderException unused3) {
                        i2 = a;
                    }
                }
                i = a;
                map2 = enumMap;
            } catch (NotFoundException unused4) {
                i = a;
            }
            i6 = i7;
            a = i;
            c = 0;
            i3 = 1;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m46496a(C7057a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        Arrays.fill(iArr, 0, length, 0);
        int a = aVar.m46826a();
        if (i < a) {
            boolean z = !aVar.m46825a(i);
            int i2 = 0;
            while (i < a) {
                if (aVar.m46825a(i) == z) {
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
            if (i2 != length - 1 || i != a) {
                throw NotFoundException.getNotFoundInstance();
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m46493b(C7057a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean a = aVar.m46825a(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.m46825a(i) != a) {
                length--;
                a = !a;
            }
        }
        if (length < 0) {
            m46496a(aVar, i + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static float m46495a(int[] iArr, int[] iArr2, float f) {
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
