package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import java.util.Map;

/* renamed from: com.google.zxing.oned.m */
/* loaded from: classes4.dex */
public final class C7130m extends AbstractC7134q {

    /* renamed from: a */
    private static final float f23477a = 0.38f;

    /* renamed from: b */
    private static final float f23478b = 0.5f;

    /* renamed from: c */
    private static final int f23479c = 3;

    /* renamed from: d */
    private static final int f23480d = 2;

    /* renamed from: e */
    private static final int f23481e = 1;

    /* renamed from: f */
    private static final int[] f23482f = {6, 8, 10, 12, 14};

    /* renamed from: h */
    private static final int[] f23483h = {1, 1, 1, 1};

    /* renamed from: i */
    private static final int[][] f23484i = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: j */
    private static final int[][] f23485j = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: g */
    private int f23486g = -1;

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        boolean z;
        int[] a = m46503a(aVar);
        int[] c = m46498c(aVar);
        StringBuilder sb = new StringBuilder(20);
        m46501a(aVar, a[1], c[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f23482f;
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
            return new C7107k(sb2, null, new C7108l[]{new C7108l(a[1], f), new C7108l(c[0], f)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static void m46501a(C7057a aVar, int i, int i2, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            m46496a(aVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m46500a(iArr2) + 48));
            sb.append((char) (m46500a(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* renamed from: a */
    private int[] m46503a(C7057a aVar) throws NotFoundException {
        int[] c = m46497c(aVar, m46499b(aVar), f23483h);
        this.f23486g = (c[1] - c[0]) / 4;
        m46502a(aVar, c[0]);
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
    private void m46502a(com.google.zxing.common.C7057a r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            int r0 = r2.f23486g
            int r0 = r0 * 10
            if (r0 >= r4) goto L7
            goto L8
        L7:
            r0 = r4
        L8:
            int r4 = r4 + (-1)
        La:
            if (r0 <= 0) goto L19
            if (r4 < 0) goto L19
            boolean r1 = r3.m46825a(r4)
            if (r1 != 0) goto L19
            int r0 = r0 + (-1)
            int r4 = r4 + (-1)
            goto La
        L19:
            if (r0 != 0) goto L1c
            return
        L1c:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            goto L22
        L21:
            throw r3
        L22:
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.C7130m.m46502a(com.google.zxing.common.a, int):void");
    }

    /* renamed from: b */
    private static int m46499b(C7057a aVar) throws NotFoundException {
        int a = aVar.m46826a();
        int d = aVar.m46811d(0);
        if (d != a) {
            return d;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private int[] m46498c(C7057a aVar) throws NotFoundException {
        int[] iArr;
        int i;
        aVar.m46810e();
        try {
            try {
                iArr = m46497c(aVar, m46499b(aVar), f23484i[0]);
            } catch (NotFoundException unused) {
                iArr = m46497c(aVar, i, f23484i[1]);
            }
            m46502a(aVar, iArr[0]);
            int i2 = iArr[0];
            iArr[0] = aVar.m46826a() - iArr[1];
            iArr[1] = aVar.m46826a() - i2;
            return iArr;
        } finally {
            aVar.m46810e();
        }
    }

    /* renamed from: c */
    private static int[] m46497c(C7057a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int a = aVar.m46826a();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < a) {
            if (aVar.m46825a(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (m46495a(iArr2, iArr, 0.5f) < f23477a) {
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
    private static int m46500a(int[] iArr) throws NotFoundException {
        int length = f23485j.length;
        int i = -1;
        float f = f23477a;
        for (int i2 = 0; i2 < length; i2++) {
            float a = m46495a(iArr, f23485j[i2], 0.5f);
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
