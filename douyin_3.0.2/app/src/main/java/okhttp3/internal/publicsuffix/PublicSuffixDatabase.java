package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.C6448c;
import okhttp3.internal.p325f.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;

/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a */
    public static final String f33712a = "publicsuffixes.gz";

    /* renamed from: e */
    private static final byte f33716e = 33;

    /* renamed from: g */
    private final AtomicBoolean f33718g = new AtomicBoolean(false);

    /* renamed from: h */
    private final CountDownLatch f33719h = new CountDownLatch(1);

    /* renamed from: i */
    private byte[] f33720i;

    /* renamed from: j */
    private byte[] f33721j;

    /* renamed from: b */
    private static final byte[] f33713b = {42};

    /* renamed from: c */
    private static final String[] f33714c = new String[0];

    /* renamed from: d */
    private static final String[] f33715d = {"*"};

    /* renamed from: f */
    private static final PublicSuffixDatabase f33717f = new PublicSuffixDatabase();

    /* renamed from: a */
    public static PublicSuffixDatabase m1192a() {
        return f33717f;
    }

    /* renamed from: a */
    public String m1191a(String str) {
        int i;
        if (str != null) {
            String[] split = IDN.toUnicode(str).split("\\.");
            String[] a = m1188a(split);
            if (split.length == a.length && a[0].charAt(0) != '!') {
                return null;
            }
            if (a[0].charAt(0) == '!') {
                i = split.length - a.length;
            } else {
                i = split.length - (a.length + 1);
            }
            StringBuilder sb = new StringBuilder();
            String[] split2 = str.split("\\.");
            while (i < split2.length) {
                sb.append(split2[i]);
                sb.append('.');
                i++;
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
        throw new NullPointerException("domain == null");
    }

    /* renamed from: a */
    private String[] m1188a(String[] strArr) {
        String str;
        String str2;
        String str3;
        String[] strArr2;
        String[] strArr3;
        if (this.f33718g.get() || !this.f33718g.compareAndSet(false, true)) {
            try {
                this.f33719h.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m1187b();
        }
        synchronized (this) {
            if (this.f33720i == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] bArr = new byte[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            bArr[i] = strArr[i].getBytes(C6448c.f33231e);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= bArr.length) {
                str = null;
                break;
            }
            str = m1189a(this.f33720i, bArr, i2);
            if (str != null) {
                break;
            }
            i2++;
        }
        if (bArr.length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i3 = 0; i3 < bArr2.length - 1; i3++) {
                bArr2[i3] = f33713b;
                str2 = m1189a(this.f33720i, bArr2, i3);
                if (str2 != null) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 != null) {
            for (int i4 = 0; i4 < bArr.length - 1; i4++) {
                str3 = m1189a(this.f33721j, bArr, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            return ("!" + str3).split("\\.");
        } else if (str == null && str2 == null) {
            return f33715d;
        } else {
            if (str != null) {
                strArr2 = str.split("\\.");
            } else {
                strArr2 = f33714c;
            }
            if (str2 != null) {
                strArr3 = str2.split("\\.");
            } else {
                strArr3 = f33714c;
            }
            return strArr2.length > strArr3.length ? strArr2 : strArr3;
        }
    }

    /* renamed from: a */
    private static String m1189a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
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
            boolean z = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z) {
                    z = false;
                    i3 = 46;
                } else {
                    i3 = bArr2[i10][i11] & 255;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 == 0) {
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    } else if (bArr2[i10].length == i11) {
                        if (i10 == bArr2.length - 1) {
                            break;
                        }
                        i10++;
                        z = true;
                        i11 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i4 < 0) {
                length = i7 - 1;
            } else if (i4 > 0) {
                i5 = i2 + 1;
            } else {
                int i13 = i9 - i12;
                int length2 = bArr2[i10].length - i11;
                while (true) {
                    i10++;
                    if (i10 >= bArr2.length) {
                        break;
                    }
                    length2 += bArr2[i10].length;
                }
                if (length2 < i13) {
                    length = i7 - 1;
                } else if (length2 <= i13) {
                    return new String(bArr, i7, i9, C6448c.f33231e);
                } else {
                    i5 = i2 + 1;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m1187b() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m1186c();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    Platform.m1446c().mo1462a(5, "Failed to read public suffix list", e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: c */
    private void m1186c() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(f33712a);
        if (resourceAsStream != null) {
            BufferedSource a = Okio.m707a(new GzipSource(Okio.m715a(resourceAsStream)));
            try {
                byte[] bArr = new byte[a.mo642l()];
                a.mo654b(bArr);
                byte[] bArr2 = new byte[a.mo642l()];
                a.mo654b(bArr2);
                synchronized (this) {
                    this.f33720i = bArr;
                    this.f33721j = bArr2;
                }
                this.f33719h.countDown();
            } finally {
                C6448c.m1641a(a);
            }
        }
    }

    /* renamed from: a */
    void m1190a(byte[] bArr, byte[] bArr2) {
        this.f33720i = bArr;
        this.f33721j = bArr2;
        this.f33718g.set(true);
        this.f33719h.countDown();
    }
}
