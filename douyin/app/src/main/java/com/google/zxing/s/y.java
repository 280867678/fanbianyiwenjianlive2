package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.m;
import java.util.Arrays;
import java.util.Map;

/* compiled from: UPCEANReader.java */
/* loaded from: classes2.dex */
public abstract class y extends r {

    /* renamed from: d  reason: collision with root package name */
    private static final float f7642d = 0.48f;
    private static final float e = 0.7f;
    static final int[] f = {1, 1, 1};
    static final int[] g = {1, 1, 1, 1, 1};
    static final int[] h = {1, 1, 1, 1, 1, 1};
    static final int[][] i = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
    static final int[][] j = new int[20];

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f7643a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private final x f7644b = new x();

    /* renamed from: c  reason: collision with root package name */
    private final m f7645c = new m();

    static {
        System.arraycopy(i, 0, j, 0, 10);
        for (int i2 = 10; i2 < 20; i2++) {
            int[] iArr = i[i2 - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr2[i3] = iArr[(iArr.length - i3) - 1];
            }
            j[i2] = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] a(a aVar) throws NotFoundException {
        int[] iArr = new int[f.length];
        int[] iArr2 = null;
        boolean z = false;
        int i2 = 0;
        while (!z) {
            Arrays.fill(iArr, 0, f.length, 0);
            iArr2 = a(aVar, i2, false, f, iArr);
            int i3 = iArr2[0];
            int i4 = iArr2[1];
            int i5 = i3 - (i4 - i3);
            if (i5 >= 0) {
                z = aVar.a(i5, i3, false);
            }
            i2 = i4;
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i2 = 0;
        for (int i3 = length - 1; i3 >= 0; i3 -= 2) {
            int charAt = charSequence.charAt(i3) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i2 += charAt;
        }
        int i4 = i2 * 3;
        for (int i5 = length - 2; i5 >= 0; i5 -= 2) {
            int charAt2 = charSequence.charAt(i5) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i4 += charAt2;
        }
        return (1000 - i4) % 10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    abstract BarcodeFormat b();

    @Override // com.google.zxing.s.r
    public k a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return a(i2, aVar, a(aVar), map);
    }

    public k a(int i2, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        m mVar;
        int i3;
        String a2;
        int[] iArr2 = null;
        if (map == null) {
            mVar = null;
        } else {
            mVar = (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z = true;
        if (mVar != null) {
            mVar.a(new l((iArr[0] + iArr[1]) / 2.0f, i2));
        }
        StringBuilder sb = this.f7643a;
        sb.setLength(0);
        int a3 = a(aVar, iArr, sb);
        if (mVar != null) {
            mVar.a(new l(a3, i2));
        }
        int[] a4 = a(aVar, a3);
        if (mVar != null) {
            mVar.a(new l((a4[0] + a4[1]) / 2.0f, i2));
        }
        int i4 = a4[1];
        int i5 = (i4 - a4[0]) + i4;
        if (i5 >= aVar.e() || !aVar.a(i4, i5, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (a(sb2)) {
            BarcodeFormat b2 = b();
            float f2 = i2;
            k kVar = new k(sb2, null, new l[]{new l((iArr[1] + iArr[0]) / 2.0f, f2), new l((a4[1] + a4[0]) / 2.0f, f2)}, b2);
            try {
                k a5 = this.f7644b.a(i2, aVar, a4[1]);
                kVar.a(ResultMetadataType.UPC_EAN_EXTENSION, a5.f());
                kVar.a(a5.d());
                kVar.a(a5.e());
                i3 = a5.f().length();
            } catch (ReaderException unused) {
                i3 = 0;
            }
            if (map != null) {
                iArr2 = (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
            }
            if (iArr2 != null) {
                int length = iArr2.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        z = false;
                        break;
                    } else if (i3 == iArr2[i6]) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (!z) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            if ((b2 == BarcodeFormat.EAN_13 || b2 == BarcodeFormat.UPC_A) && (a2 = this.f7645c.a(sb2)) != null) {
                kVar.a(ResultMetadataType.POSSIBLE_COUNTRY, a2);
            }
            return kVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str) throws FormatException {
        return a((CharSequence) str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i2 = length - 1;
        return b(charSequence.subSequence(0, i2)) == Character.digit(charSequence.charAt(i2), 10);
    }

    int[] a(a aVar, int i2) throws NotFoundException {
        return a(aVar, i2, false, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] a(a aVar, int i2, boolean z, int[] iArr) throws NotFoundException {
        return a(aVar, i2, z, iArr, new int[iArr.length]);
    }

    private static int[] a(a aVar, int i2, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int e2 = aVar.e();
        int d2 = z ? aVar.d(i2) : aVar.c(i2);
        int length = iArr.length;
        int i3 = d2;
        int i4 = 0;
        while (d2 < e2) {
            if (aVar.b(d2) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else if (r.a(iArr2, iArr, (float) e) < f7642d) {
                    return new int[]{i3, d2};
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
            d2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(a aVar, int[] iArr, int i2, int[][] iArr2) throws NotFoundException {
        r.a(aVar, i2, iArr);
        int length = iArr2.length;
        float f2 = f7642d;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            float a2 = r.a(iArr, iArr2[i4], (float) e);
            if (a2 < f2) {
                i3 = i4;
                f2 = a2;
            }
        }
        if (i3 >= 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
