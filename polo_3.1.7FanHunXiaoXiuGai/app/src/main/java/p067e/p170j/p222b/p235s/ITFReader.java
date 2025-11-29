package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.m */
/* loaded from: classes.dex */
public final class ITFReader extends OneDReader {

    /* renamed from: b */
    public static final int[] f16870b = {6, 8, 10, 12, 14};

    /* renamed from: c */
    public static final int[] f16871c = {1, 1, 1, 1};

    /* renamed from: d */
    public static final int[][] f16872d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: e */
    public static final int[][] f16873e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a */
    public int f16874a = -1;

    /* renamed from: c */
    public static int m5487c(BitArray aVar) throws NotFoundException {
        int c = aVar.m5830c();
        int c2 = aVar.m5829c(0);
        if (c2 != c) {
            return c2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        boolean z;
        int[] b = m5488b(aVar);
        int[] a = m5492a(aVar);
        StringBuilder sb = new StringBuilder(20);
        m5490a(aVar, b[1], a[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f16870b;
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
            return new Result(sb2, null, new ResultPoint[]{new ResultPoint(b[1], f), new ResultPoint(a[0], f)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: b */
    public final int[] m5488b(BitArray aVar) throws NotFoundException {
        int[] c = m5486c(aVar, m5487c(aVar), f16871c);
        this.f16874a = (c[1] - c[0]) / 4;
        m5491a(aVar, c[0]);
        return c;
    }

    /* renamed from: c */
    public static int[] m5486c(BitArray aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int c = aVar.m5830c();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < c) {
            if (aVar.m5833b(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (OneDReader.m5484a(iArr2, iArr, 0.5f) < 0.38f) {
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
    public static void m5490a(BitArray aVar, int i, int i2, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            OneDReader.m5485a(aVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m5489a(iArr2) + 48));
            sb.append((char) (m5489a(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5491a(p067e.p170j.p222b.p226o.BitArray r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            int r0 = r2.f16874a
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
            boolean r1 = r3.m5833b(r4)
            if (r1 != 0) goto L_0x0019
            int r0 = r0 + (-1)
            int r4 = r4 + (-1)
            goto L_0x000a
        L_0x0019:
            if (r0 != 0) goto L_0x001c
            return
        L_0x001c:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            goto L_0x0022
        L_0x0021:
            throw r3
        L_0x0022:
            goto L_0x0021
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p235s.ITFReader.m5491a(e.j.b.o.a, int):void");
    }

    /* renamed from: a */
    public final int[] m5492a(BitArray aVar) throws NotFoundException {
        int[] iArr;
        int i;
        aVar.m5826e();
        try {
            try {
                iArr = m5486c(aVar, m5487c(aVar), f16872d[0]);
            } catch (NotFoundException unused) {
                iArr = m5486c(aVar, i, f16872d[1]);
            }
            m5491a(aVar, iArr[0]);
            int i2 = iArr[0];
            iArr[0] = aVar.m5830c() - iArr[1];
            iArr[1] = aVar.m5830c() - i2;
            return iArr;
        } finally {
            aVar.m5826e();
        }
    }

    /* renamed from: a */
    public static int m5489a(int[] iArr) throws NotFoundException {
        int length = f16873e.length;
        int i = -1;
        float f = 0.38f;
        for (int i2 = 0; i2 < length; i2++) {
            float a = OneDReader.m5484a(iArr, f16873e[i2], 0.5f);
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
