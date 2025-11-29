package com.google.zxing.oned;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.BarcodeFormat;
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
import java.util.Map;

/* renamed from: com.google.zxing.oned.x */
/* loaded from: classes4.dex */
public abstract class AbstractC7169x extends AbstractC7134q {

    /* renamed from: a */
    private static final float f23595a = 0.48f;

    /* renamed from: b */
    static final int[] f23596b = {1, 1, 1};

    /* renamed from: c */
    static final int[] f23597c = {1, 1, 1, 1, 1};

    /* renamed from: d */
    static final int[] f23598d = {1, 1, 1, 1, 1, 1};

    /* renamed from: e */
    static final int[][] f23599e = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};

    /* renamed from: f */
    static final int[][] f23600f = new int[20];

    /* renamed from: g */
    private static final float f23601g = 0.7f;

    /* renamed from: h */
    private final StringBuilder f23602h = new StringBuilder(20);

    /* renamed from: i */
    private final C7168w f23603i = new C7168w();

    /* renamed from: j */
    private final C7129l f23604j = new C7129l();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract int mo46359a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    /* renamed from: b */
    abstract BarcodeFormat mo46356b();

    static {
        System.arraycopy(f23599e, 0, f23600f, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr = f23599e[i - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                iArr2[i2] = iArr[(iArr.length - i2) - 1];
            }
            f23600f[i] = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int[] m46367a(C7057a aVar) throws NotFoundException {
        int[] iArr = new int[f23596b.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            Arrays.fill(iArr, 0, f23596b.length, 0);
            iArr2 = m46365a(aVar, i, false, f23596b, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = aVar.m46823a(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return mo46368a(i, aVar, m46367a(aVar), map);
    }

    /* renamed from: a */
    public C7107k mo46368a(int i, C7057a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        AbstractC7109m mVar;
        int i2;
        String a;
        int[] iArr2 = null;
        if (map == null) {
            mVar = null;
        } else {
            mVar = (AbstractC7109m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z = true;
        if (mVar != null) {
            mVar.mo22313a(new C7108l((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f23602h;
        sb.setLength(0);
        int a2 = mo46359a(aVar, iArr, sb);
        if (mVar != null) {
            mVar.mo22313a(new C7108l(a2, i));
        }
        int[] a3 = mo46360a(aVar, a2);
        if (mVar != null) {
            mVar.mo22313a(new C7108l((a3[0] + a3[1]) / 2.0f, i));
        }
        int i3 = a3[1];
        int i4 = (i3 - a3[0]) + i3;
        if (i4 >= aVar.m46826a() || !aVar.m46823a(i3, i4, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (mo46358a(sb2)) {
            BarcodeFormat b = mo46356b();
            float f = i;
            C7107k kVar = new C7107k(sb2, null, new C7108l[]{new C7108l((iArr[1] + iArr[0]) / 2.0f, f), new C7108l((a3[1] + a3[0]) / 2.0f, f)}, b);
            try {
                C7107k a4 = this.f23603i.m46370a(i, aVar, a3[1]);
                kVar.m46554a(ResultMetadataType.UPC_EAN_EXTENSION, a4.m46555a());
                kVar.m46553a(a4.m46547f());
                kVar.m46552a(a4.m46549d());
                i2 = a4.m46555a().length();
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
            if ((b == BarcodeFormat.EAN_13 || b == BarcodeFormat.UPC_A) && (a = this.f23604j.m46505a(sb2)) != null) {
                kVar.m46554a(ResultMetadataType.POSSIBLE_COUNTRY, a);
            }
            return kVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo46358a(String str) throws FormatException {
        return m46363a((CharSequence) str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m46363a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m46362b(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m46362b(CharSequence charSequence) throws FormatException {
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
    int[] mo46360a(C7057a aVar, int i) throws NotFoundException {
        return m46366a(aVar, i, false, f23596b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int[] m46366a(C7057a aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        return m46365a(aVar, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: a */
    private static int[] m46365a(C7057a aVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int a = aVar.m46826a();
        int e = z ? aVar.m46809e(i) : aVar.m46811d(i);
        int length = iArr.length;
        int i2 = e;
        int i3 = 0;
        while (e < a) {
            boolean z2 = true;
            if (aVar.m46825a(e) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (m46495a(iArr2, iArr, (float) f23601g) < f23595a) {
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
                    z2 = false;
                }
                z = z2;
            }
            e++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m46364a(C7057a aVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        m46496a(aVar, i, iArr);
        int length = iArr2.length;
        float f = f23595a;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float a = m46495a(iArr, iArr2[i3], (float) f23601g);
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
