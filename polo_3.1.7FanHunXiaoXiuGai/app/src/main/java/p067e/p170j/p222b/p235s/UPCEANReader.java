package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.x */
/* loaded from: classes.dex */
public abstract class UPCEANReader extends OneDReader {

    /* renamed from: d */
    public static final int[] f16890d = {1, 1, 1};

    /* renamed from: e */
    public static final int[] f16891e = {1, 1, 1, 1, 1};

    /* renamed from: f */
    public static final int[] f16892f = {1, 1, 1, 1, 1, 1};

    /* renamed from: g */
    public static final int[][] f16893g = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};

    /* renamed from: h */
    public static final int[][] f16894h = new int[20];

    /* renamed from: a */
    public final StringBuilder f16895a = new StringBuilder(20);

    /* renamed from: b */
    public final UPCEANExtensionSupport f16896b = new UPCEANExtensionSupport();

    /* renamed from: c */
    public final EANManufacturerOrgSupport f16897c = new EANManufacturerOrgSupport();

    static {
        System.arraycopy(f16893g, 0, f16894h, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr = f16893g[i - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                iArr2[i2] = iArr[(iArr.length - i2) - 1];
            }
            f16894h[i] = iArr2;
        }
    }

    /* renamed from: a */
    public static int[] m5465a(BitArray aVar) throws NotFoundException {
        int[] iArr = new int[f16890d.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            Arrays.fill(iArr, 0, f16890d.length, 0);
            iArr2 = m5463a(aVar, i, false, f16890d, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = aVar.m5838a(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    /* renamed from: b */
    public static int m5460b(CharSequence charSequence) throws FormatException {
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
    public abstract int mo5456a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    /* renamed from: a */
    public abstract BarcodeFormat mo5458a();

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return mo5466a(i, aVar, m5465a(aVar), map);
    }

    /* renamed from: a */
    public Result mo5466a(int i, BitArray aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPointCallback lVar;
        int i2;
        String a;
        int[] iArr2 = null;
        if (map == null) {
            lVar = null;
        } else {
            lVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z = true;
        if (lVar != null) {
            lVar.m5903a(new ResultPoint((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f16895a;
        sb.setLength(0);
        int a2 = mo5456a(aVar, iArr, sb);
        if (lVar != null) {
            lVar.m5903a(new ResultPoint(a2, i));
        }
        int[] a3 = mo5457a(aVar, a2);
        if (lVar != null) {
            lVar.m5903a(new ResultPoint((a3[0] + a3[1]) / 2.0f, i));
        }
        int i3 = a3[1];
        int i4 = (i3 - a3[0]) + i3;
        if (i4 >= aVar.m5830c() || !aVar.m5838a(i3, i4, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (mo5455a(sb2)) {
            BarcodeFormat a4 = mo5458a();
            float f = i;
            Result jVar = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[1] + iArr[0]) / 2.0f, f), new ResultPoint((a3[1] + a3[0]) / 2.0f, f)}, a4);
            try {
                Result a5 = this.f16896b.m5468a(i, aVar, a3[1]);
                jVar.m5915a(ResultMetadataType.UPC_EAN_EXTENSION, a5.m5909e());
                jVar.m5914a(a5.m5911c());
                jVar.m5913a(a5.m5910d());
                i2 = a5.m5909e().length();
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
            if ((a4 == BarcodeFormat.EAN_13 || a4 == BarcodeFormat.UPC_A) && (a = this.f16897c.m5494a(sb2)) != null) {
                jVar.m5915a(ResultMetadataType.POSSIBLE_COUNTRY, a);
            }
            return jVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: a */
    public boolean mo5455a(String str) throws FormatException {
        return m5461a((CharSequence) str);
    }

    /* renamed from: a */
    public static boolean m5461a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m5460b(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* renamed from: a */
    public int[] mo5457a(BitArray aVar, int i) throws NotFoundException {
        return m5464a(aVar, i, false, f16890d);
    }

    /* renamed from: a */
    public static int[] m5464a(BitArray aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        return m5463a(aVar, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: a */
    public static int[] m5463a(BitArray aVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int c = aVar.m5830c();
        int d = z ? aVar.m5827d(i) : aVar.m5829c(i);
        int length = iArr.length;
        int i2 = d;
        int i3 = 0;
        while (d < c) {
            if (aVar.m5833b(d) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (OneDReader.m5484a(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i2, d};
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
            d++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static int m5462a(BitArray aVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        OneDReader.m5485a(aVar, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float a = OneDReader.m5484a(iArr, iArr2[i3], 0.7f);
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
