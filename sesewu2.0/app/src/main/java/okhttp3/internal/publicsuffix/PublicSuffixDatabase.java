package okhttp3.internal.publicsuffix;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p704vt.GzipSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSource;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e */
    public static final byte[] f5102e = {42};

    /* renamed from: f */
    public static final String[] f5103f = new String[0];

    /* renamed from: g */
    public static final String[] f5104g = {"*"};

    /* renamed from: h */
    public static final PublicSuffixDatabase f5105h = new PublicSuffixDatabase();

    /* renamed from: a */
    public final AtomicBoolean f5106a = new AtomicBoolean(false);

    /* renamed from: b */
    public final CountDownLatch f5107b = new CountDownLatch(1);

    /* renamed from: c */
    public byte[] f5108c;

    /* renamed from: d */
    public byte[] f5109d;

    /* renamed from: a */
    public static String m9970a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    i3 = bArr2[i10][i11] & 255;
                    z = z2;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 == 0) {
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    } else if (bArr2[i10].length != i11) {
                        z2 = z;
                    } else if (i10 == bArr2.length - 1) {
                        break;
                    } else {
                        i10++;
                        i11 = -1;
                        z2 = true;
                    }
                } else {
                    break;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, StandardCharsets.UTF_8);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i7 - 1;
        }
        return null;
    }

    /* renamed from: b */
    public final void m9969b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            RealBufferedSource tVar = new RealBufferedSource(new GzipSource(Okio.m2096f(resourceAsStream)));
            try {
                byte[] bArr = new byte[tVar.readInt()];
                tVar.m2067q(bArr);
                byte[] bArr2 = new byte[tVar.readInt()];
                tVar.m2067q(bArr2);
                tVar.close();
                synchronized (this) {
                    this.f5108c = bArr;
                    this.f5109d = bArr2;
                }
                this.f5107b.countDown();
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                    try {
                        tVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
        }
    }
}
