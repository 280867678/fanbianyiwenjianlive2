package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.a;
import java.util.Map;

/* compiled from: ITFReader.java */
/* loaded from: classes.dex */
public final class m extends q {

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f11228b = {6, 8, 10, 12, 14};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f11229c = {1, 1, 1, 1};

    /* renamed from: d  reason: collision with root package name */
    public static final int[][] f11230d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: e  reason: collision with root package name */
    public static final int[][] f11231e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a  reason: collision with root package name */
    public int f11232a = -1;

    public static int c(a aVar) throws NotFoundException {
        int c2 = aVar.c();
        int c3 = aVar.c(0);
        if (c3 != c2) {
            return c3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        boolean z;
        int[] b2 = b(aVar);
        int[] a2 = a(aVar);
        StringBuilder sb = new StringBuilder(20);
        a(aVar, b2[1], a2[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f11228b;
        }
        int length = sb2.length();
        int length2 = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= length2) {
                z = false;
                break;
            }
            int i5 = iArr[i3];
            if (length == i5) {
                z = true;
                break;
            }
            if (i5 > i4) {
                i4 = i5;
            }
            i3++;
        }
        if (!z && length > i4) {
            z = true;
        }
        if (z) {
            float f2 = i2;
            return new j(sb2, null, new k[]{new k(b2[1], f2), new k(a2[0], f2)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }

    public final int[] b(a aVar) throws NotFoundException {
        int[] c2 = c(aVar, c(aVar), f11229c);
        this.f11232a = (c2[1] - c2[0]) / 4;
        a(aVar, c2[0]);
        return c2;
    }

    public static int[] c(a aVar, int i2, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int c2 = aVar.c();
        int i3 = i2;
        boolean z = false;
        int i4 = 0;
        while (i2 < c2) {
            if (aVar.b(i2) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else if (q.a(iArr2, iArr, 0.5f) < 0.38f) {
                    return new int[]{i3, i2};
                } else {
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = i4 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i4--;
                }
                iArr2[i4] = 1;
                z = !z;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void a(a aVar, int i2, int i3, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i2 < i3) {
            q.a(aVar, i2, iArr);
            for (int i4 = 0; i4 < 5; i4++) {
                int i5 = i4 * 2;
                iArr2[i4] = iArr[i5];
                iArr3[i4] = iArr[i5 + 1];
            }
            sb.append((char) (a(iArr2) + 48));
            sb.append((char) (a(iArr3) + 48));
            for (int i6 = 0; i6 < 10; i6++) {
                i2 += iArr[i6];
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(e.j.b.o.a r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            int r0 = r2.f11232a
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
            boolean r1 = r3.b(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.m.a(e.j.b.o.a, int):void");
    }

    public final int[] a(a aVar) throws NotFoundException {
        int[] iArr;
        int i2;
        aVar.e();
        try {
            try {
                iArr = c(aVar, c(aVar), f11230d[0]);
            } catch (NotFoundException unused) {
                iArr = c(aVar, i2, f11230d[1]);
            }
            a(aVar, iArr[0]);
            int i3 = iArr[0];
            iArr[0] = aVar.c() - iArr[1];
            iArr[1] = aVar.c() - i3;
            return iArr;
        } finally {
            aVar.e();
        }
    }

    public static int a(int[] iArr) throws NotFoundException {
        int length = f11231e.length;
        int i2 = -1;
        float f2 = 0.38f;
        for (int i3 = 0; i3 < length; i3++) {
            float a2 = q.a(iArr, f11231e[i3], 0.5f);
            if (a2 < f2) {
                i2 = i3;
                f2 = a2;
            } else if (a2 == f2) {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            return i2 % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
