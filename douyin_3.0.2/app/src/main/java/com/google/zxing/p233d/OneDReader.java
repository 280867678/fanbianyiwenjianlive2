package com.google.zxing.p233d;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.google.zxing.d.r */
/* loaded from: classes.dex */
public abstract class OneDReader implements Reader {
    /* renamed from: a */
    public abstract Result mo12844a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException, FormatException {
        return mo12456a(bVar, null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return m12860b(bVar, map);
        } catch (NotFoundException e) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !bVar.m13332e()) {
                throw e;
            }
            BinaryBitmap f = bVar.m13331f();
            Result b = m12860b(f, map);
            Map<ResultMetadataType, Object> f2 = b.m12670f();
            int i = 270;
            if (f2 != null && f2.containsKey(ResultMetadataType.ORIENTATION)) {
                i = (((Integer) f2.get(ResultMetadataType.ORIENTATION)).intValue() + 270) % 360;
            }
            b.m12677a(ResultMetadataType.ORIENTATION, Integer.valueOf(i));
            ResultPoint[] d = b.m12672d();
            if (d != null) {
                int b2 = f.m13335b();
                for (int i2 = 0; i2 < d.length; i2++) {
                    d[i2] = new ResultPoint((b2 - d[i2].m12664b()) - 1.0f, d[i2].m12668a());
                }
            }
            return b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0081 A[Catch: ReaderException -> 0x00c8, TryCatch #2 {ReaderException -> 0x00c8, blocks: (B:38:0x007b, B:40:0x0081, B:42:0x0092), top: B:64:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.zxing.Result m12860b(com.google.zxing.BinaryBitmap r20, java.util.Map<com.google.zxing.DecodeHintType, ?> r21) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p233d.OneDReader.m12860b(com.google.zxing.b, java.util.Map):com.google.zxing.k");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m12862a(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        Arrays.fill(iArr, 0, length, 0);
        int a = aVar.m13137a();
        if (i < a) {
            boolean z = !aVar.m13136a(i);
            int i2 = 0;
            while (i < a) {
                if (aVar.m13136a(i) == z) {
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
    public static void m12859b(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean a = aVar.m13136a(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.m13136a(i) != a) {
                length--;
                a = !a;
            }
        }
        if (length < 0) {
            m12862a(aVar, i + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static float m12861a(int[] iArr, int[] iArr2, float f) {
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
