package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Map;

/* renamed from: com.google.zxing.d.n */
/* loaded from: classes2.dex */
public final class ITFReader extends OneDReader {

    /* renamed from: a */
    private static final float f26129a = 0.38f;

    /* renamed from: b */
    private static final float f26130b = 0.5f;

    /* renamed from: c */
    private static final int f26131c = 3;

    /* renamed from: d */
    private static final int f26132d = 2;

    /* renamed from: e */
    private static final int f26133e = 1;

    /* renamed from: f */
    private static final int[] f26134f = {6, 8, 10, 12, 14};

    /* renamed from: h */
    private static final int[] f26135h = {1, 1, 1, 1};

    /* renamed from: i */
    private static final int[][] f26136i = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: j */
    private static final int[][] f26137j = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: g */
    private int f26138g = -1;

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        boolean z;
        int[] a = m15454a(aVar);
        int[] c = m15449c(aVar);
        StringBuilder sb = new StringBuilder(20);
        m15452a(aVar, a[1], c[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f26134f;
        }
        int length = sb2.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (z) {
            float f = i;
            return new Result(sb2, null, new ResultPoint[]{new ResultPoint(a[1], f), new ResultPoint(c[0], f)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static void m15452a(BitArray aVar, int i, int i2, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            m15447a(aVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m15451a(iArr2) + 48));
            sb.append((char) (m15451a(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* renamed from: a */
    private int[] m15454a(BitArray aVar) throws NotFoundException {
        int[] c = m15448c(aVar, m15450b(aVar), f26135h);
        this.f26138g = (c[1] - c[0]) / 4;
        m15453a(aVar, c[0]);
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m15453a(com.google.zxing.common.BitArray r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            int r0 = r2.f26138g
            int r0 = r0 * 10
            if (r0 >= r4) goto L_0x0007
            goto L_0x0008
        L_0x0007:
            r0 = r4
        L_0x0008:
            int r4 = r4 + (-1)
        L_0x000a:
            if (r0 <= 0) goto L_0x0019
            if (r4 < 0) goto L_0x0019
            boolean r1 = r3.m15721a(r4)
            if (r1 != 0) goto L_0x0019
            int r0 = r0 + (-1)
            int r4 = r4 + (-1)
            goto L_0x000a
        L_0x0019:
            if (r0 != 0) goto L_0x001c
            return
        L_0x001c:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p253d.ITFReader.m15453a(com.google.zxing.common.a, int):void");
    }

    /* renamed from: b */
    private static int m15450b(BitArray aVar) throws NotFoundException {
        int a = aVar.m15722a();
        int d = aVar.m15707d(0);
        if (d != a) {
            return d;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private int[] m15449c(BitArray aVar) throws NotFoundException {
        int[] iArr;
        int i;
        aVar.m15706e();
        try {
            try {
                iArr = m15448c(aVar, m15450b(aVar), f26136i[0]);
            } catch (NotFoundException unused) {
                iArr = m15448c(aVar, i, f26136i[1]);
            }
            m15453a(aVar, iArr[0]);
            int i2 = iArr[0];
            iArr[0] = aVar.m15722a() - iArr[1];
            iArr[1] = aVar.m15722a() - i2;
            return iArr;
        } finally {
            aVar.m15706e();
        }
    }

    /* renamed from: c */
    private static int[] m15448c(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int a = aVar.m15722a();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < a) {
            if (aVar.m15721a(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (m15446a(iArr2, iArr, 0.5f) < f26129a) {
                    return new int[]{i2, i};
                } else {
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static int m15451a(int[] iArr) throws NotFoundException {
        int length = f26137j.length;
        int i = -1;
        float f = f26129a;
        for (int i2 = 0; i2 < length; i2++) {
            float a = m15446a(iArr, f26137j[i2], 0.5f);
            if (a < f) {
                i = i2;
                f = a;
            } else if (a == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
