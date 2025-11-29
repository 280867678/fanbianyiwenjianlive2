package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import e.j.b.j;
import e.j.b.k;
import e.j.b.l;
import e.j.b.o.a;
import java.util.Arrays;
import java.util.Map;

/* compiled from: UPCEANReader.java */
/* loaded from: classes.dex */
public abstract class x extends q {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f11248d = {1, 1, 1};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f11249e = {1, 1, 1, 1, 1};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f11250f = {1, 1, 1, 1, 1, 1};

    /* renamed from: g  reason: collision with root package name */
    public static final int[][] f11251g = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};

    /* renamed from: h  reason: collision with root package name */
    public static final int[][] f11252h = new int[20];

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f11253a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    public final w f11254b = new w();

    /* renamed from: c  reason: collision with root package name */
    public final l f11255c = new l();

    static {
        System.arraycopy(f11251g, 0, f11252h, 0, 10);
        for (int i2 = 10; i2 < 20; i2++) {
            int[] iArr = f11251g[i2 - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr2[i3] = iArr[(iArr.length - i3) - 1];
            }
            f11252h[i2] = iArr2;
        }
    }

    public static int[] a(a aVar) throws NotFoundException {
        int[] iArr = new int[f11248d.length];
        int[] iArr2 = null;
        boolean z = false;
        int i2 = 0;
        while (!z) {
            Arrays.fill(iArr, 0, f11248d.length, 0);
            iArr2 = a(aVar, i2, false, f11248d, iArr);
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

    public abstract int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    public abstract BarcodeFormat a();

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return a(i2, aVar, a(aVar), map);
    }

    public j a(int i2, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        l lVar;
        int i3;
        String a2;
        int[] iArr2 = null;
        if (map == null) {
            lVar = null;
        } else {
            lVar = (l) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z = true;
        if (lVar != null) {
            lVar.a(new k((iArr[0] + iArr[1]) / 2.0f, i2));
        }
        StringBuilder sb = this.f11253a;
        sb.setLength(0);
        int a3 = a(aVar, iArr, sb);
        if (lVar != null) {
            lVar.a(new k(a3, i2));
        }
        int[] a4 = a(aVar, a3);
        if (lVar != null) {
            lVar.a(new k((a4[0] + a4[1]) / 2.0f, i2));
        }
        int i4 = a4[1];
        int i5 = (i4 - a4[0]) + i4;
        if (i5 >= aVar.c() || !aVar.a(i4, i5, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (a(sb2)) {
            BarcodeFormat a5 = a();
            float f2 = i2;
            j jVar = new j(sb2, null, new k[]{new k((iArr[1] + iArr[0]) / 2.0f, f2), new k((a4[1] + a4[0]) / 2.0f, f2)}, a5);
            try {
                j a6 = this.f11254b.a(i2, aVar, a4[1]);
                jVar.a(ResultMetadataType.UPC_EAN_EXTENSION, a6.e());
                jVar.a(a6.c());
                jVar.a(a6.d());
                i3 = a6.e().length();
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
            if ((a5 == BarcodeFormat.EAN_13 || a5 == BarcodeFormat.UPC_A) && (a2 = this.f11255c.a(sb2)) != null) {
                jVar.a(ResultMetadataType.POSSIBLE_COUNTRY, a2);
            }
            return jVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public boolean a(String str) throws FormatException {
        return a((CharSequence) str);
    }

    public static boolean a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i2 = length - 1;
        return b(charSequence.subSequence(0, i2)) == Character.digit(charSequence.charAt(i2), 10);
    }

    public int[] a(a aVar, int i2) throws NotFoundException {
        return a(aVar, i2, false, f11248d);
    }

    public static int[] a(a aVar, int i2, boolean z, int[] iArr) throws NotFoundException {
        return a(aVar, i2, z, iArr, new int[iArr.length]);
    }

    public static int[] a(a aVar, int i2, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int c2 = aVar.c();
        int d2 = z ? aVar.d(i2) : aVar.c(i2);
        int length = iArr.length;
        int i3 = d2;
        int i4 = 0;
        while (d2 < c2) {
            if (aVar.b(d2) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else if (q.a(iArr2, iArr, 0.7f) < 0.48f) {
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

    public static int a(a aVar, int[] iArr, int i2, int[][] iArr2) throws NotFoundException {
        q.a(aVar, i2, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            float a2 = q.a(iArr, iArr2[i4], 0.7f);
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
