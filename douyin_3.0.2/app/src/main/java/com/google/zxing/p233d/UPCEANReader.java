package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.google.zxing.d.y */
/* loaded from: classes.dex */
public abstract class UPCEANReader extends OneDReader {

    /* renamed from: a */
    private static final float f24130a = 0.48f;

    /* renamed from: b */
    static final int[] f24131b = {1, 1, 1};

    /* renamed from: c */
    static final int[] f24132c = {1, 1, 1, 1, 1};

    /* renamed from: d */
    static final int[] f24133d = {1, 1, 1, 1, 1, 1};

    /* renamed from: e */
    static final int[][] f24134e = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};

    /* renamed from: f */
    static final int[][] f24135f = new int[20];

    /* renamed from: g */
    private static final float f24136g = 0.7f;

    /* renamed from: h */
    private final StringBuilder f24137h = new StringBuilder(20);

    /* renamed from: i */
    private final UPCEANExtensionSupport f24138i = new UPCEANExtensionSupport();

    /* renamed from: j */
    private final EANManufacturerOrgSupport f24139j = new EANManufacturerOrgSupport();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract int mo12837a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    /* renamed from: b */
    abstract BarcodeFormat mo12834b();

    static {
        System.arraycopy(f24134e, 0, f24135f, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr = f24134e[i - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                iArr2[i2] = iArr[(iArr.length - i2) - 1];
            }
            f24135f[i] = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int[] m12842a(BitArray aVar) throws NotFoundException {
        int[] iArr = new int[f24131b.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            Arrays.fill(iArr, 0, f24131b.length, 0);
            iArr2 = m12839a(aVar, i, false, f24131b, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = aVar.m13134a(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    @Override // com.google.zxing.p233d.OneDReader
    /* renamed from: a */
    public Result mo12844a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return mo12843a(i, aVar, m12842a(aVar), map);
    }

    /* renamed from: a */
    public Result mo12843a(int i, BitArray aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPointCallback mVar;
        int i2;
        String a;
        int[] iArr2 = null;
        if (map == null) {
            mVar = null;
        } else {
            mVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z = true;
        if (mVar != null) {
            mVar.m12663a(new ResultPoint((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f24137h;
        sb.setLength(0);
        int a2 = mo12837a(aVar, iArr, sb);
        if (mVar != null) {
            mVar.m12663a(new ResultPoint(a2, i));
        }
        int[] a3 = mo12841a(aVar, a2);
        if (mVar != null) {
            mVar.m12663a(new ResultPoint((a3[0] + a3[1]) / 2.0f, i));
        }
        int i3 = a3[1];
        int i4 = (i3 - a3[0]) + i3;
        if (i4 >= aVar.m13137a() || !aVar.m13134a(i3, i4, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (mo12835a(sb2)) {
            BarcodeFormat b = mo12834b();
            float f = i;
            Result kVar = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[1] + iArr[0]) / 2.0f, f), new ResultPoint((a3[1] + a3[0]) / 2.0f, f)}, b);
            try {
                Result a4 = this.f24138i.m12845a(i, aVar, a3[1]);
                kVar.m12677a(ResultMetadataType.UPC_EAN_EXTENSION, a4.m12678a());
                kVar.m12676a(a4.m12670f());
                kVar.m12675a(a4.m12672d());
                i2 = a4.m12678a().length();
            } catch (ReaderException unused) {
                i2 = 0;
            }
            if (map != null) {
                iArr2 = (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
            }
            if (iArr2 != null) {
                int length = iArr2.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        z = false;
                        break;
                    } else if (i2 == iArr2[i5]) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (!z) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            if ((b == BarcodeFormat.EAN_13 || b == BarcodeFormat.UPC_A) && (a = this.f24139j.m12871a(sb2)) != null) {
                kVar.m12677a(ResultMetadataType.POSSIBLE_COUNTRY, a);
            }
            return kVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo12835a(String str) throws FormatException {
        return m12836a((CharSequence) str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12836a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m12833b(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m12833b(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    /* renamed from: a */
    int[] mo12841a(BitArray aVar, int i) throws NotFoundException {
        return m12840a(aVar, i, false, f24131b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int[] m12840a(BitArray aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        return m12839a(aVar, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: a */
    private static int[] m12839a(BitArray aVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int a = aVar.m13137a();
        int e = z ? aVar.m13120e(i) : aVar.m13122d(i);
        int length = iArr.length;
        int i2 = e;
        int i3 = 0;
        while (e < a) {
            z = true;
            if (aVar.m13136a(e) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (m12861a(iArr2, iArr, 0.7f) < f24130a) {
                    return new int[]{i2, e};
                } else {
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                if (z) {
                    z = false;
                }
            }
            e++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12838a(BitArray aVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        m12862a(aVar, i, iArr);
        int length = iArr2.length;
        float f = f24130a;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float a = m12861a(iArr, iArr2[i3], 0.7f);
            if (a < f) {
                i2 = i3;
                f = a;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
