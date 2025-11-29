package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.C20026c;
import okhttp3.internal.p532g.C20075f;
import okio.AbstractC20178e;
import okio.C20184k;
import okio.C20188o;

/* loaded from: classes3.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a */
    public static final String f62179a = "publicsuffixes.gz";

    /* renamed from: e */
    private static final byte f62183e = 33;

    /* renamed from: g */
    private final AtomicBoolean f62185g = new AtomicBoolean(false);

    /* renamed from: h */
    private final CountDownLatch f62186h = new CountDownLatch(1);

    /* renamed from: i */
    private byte[] f62187i;

    /* renamed from: j */
    private byte[] f62188j;

    /* renamed from: b */
    private static final byte[] f62180b = {42};

    /* renamed from: c */
    private static final String[] f62181c = new String[0];

    /* renamed from: d */
    private static final String[] f62182d = {"*"};

    /* renamed from: f */
    private static final PublicSuffixDatabase f62184f = new PublicSuffixDatabase();

    /* renamed from: a */
    public static PublicSuffixDatabase m7882a() {
        return f62184f;
    }

    /* renamed from: a */
    public String m7881a(String str) {
        int i;
        int i2;
        if (str != null) {
            String[] split = IDN.toUnicode(str).split("\\.");
            String[] a = m7878a(split);
            if (split.length == a.length && a[0].charAt(0) != '!') {
                return null;
            }
            if (a[0].charAt(0) == '!') {
                i2 = split.length;
                i = a.length;
            } else {
                i2 = split.length;
                i = a.length + 1;
            }
            StringBuilder sb = new StringBuilder();
            String[] split2 = str.split("\\.");
            for (int i3 = i2 - i; i3 < split2.length; i3++) {
                sb.append(split2[i3]);
                sb.append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
        throw new NullPointerException("domain == null");
    }

    /* renamed from: a */
    private String[] m7878a(String[] strArr) {
        String str;
        String str2;
        String str3;
        String[] strArr2;
        String[] strArr3;
        if (this.f62185g.get() || !this.f62185g.compareAndSet(false, true)) {
            try {
                this.f62186h.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m7877b();
        }
        synchronized (this) {
            if (this.f62187i == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] bArr = new byte[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            bArr[i] = strArr[i].getBytes(C20026c.f61678e);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= bArr.length) {
                str = null;
                break;
            }
            str = m7879a(this.f62187i, bArr, i2);
            if (str != null) {
                break;
            }
            i2++;
        }
        if (bArr.length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i3 = 0; i3 < bArr2.length - 1; i3++) {
                bArr2[i3] = f62180b;
                str2 = m7879a(this.f62187i, bArr2, i3);
                if (str2 != null) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 != null) {
            for (int i4 = 0; i4 < bArr.length - 1; i4++) {
                str3 = m7879a(this.f62188j, bArr, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            return ("!" + str3).split("\\.");
        } else if (str == null && str2 == null) {
            return f62182d;
        } else {
            if (str != null) {
                strArr2 = str.split("\\.");
            } else {
                strArr2 = f62181c;
            }
            if (str2 != null) {
                strArr3 = str2.split("\\.");
            } else {
                strArr3 = f62181c;
            }
            return strArr2.length > strArr3.length ? strArr2 : strArr3;
        }
    }

    /* renamed from: a */
    private static String m7879a(byte[] bArr, byte[][] bArr2, int i) {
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
                            return new String(bArr, i7, i9, C20026c.f61678e);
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
    private void m7877b() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m7876c();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C20075f.m8134c().mo8150a(5, "Failed to read public suffix list", e);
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
    private void m7876c() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(f62179a);
        if (resourceAsStream != null) {
            AbstractC20178e a = C20188o.m7401a(new C20184k(C20188o.m7409a(resourceAsStream)));
            try {
                byte[] bArr = new byte[a.mo7336k()];
                a.mo7347b(bArr);
                byte[] bArr2 = new byte[a.mo7336k()];
                a.mo7347b(bArr2);
                synchronized (this) {
                    this.f62187i = bArr;
                    this.f62188j = bArr2;
                }
                this.f62186h.countDown();
            } finally {
                C20026c.m8336a(a);
            }
        }
    }

    /* renamed from: a */
    void m7880a(byte[] bArr, byte[] bArr2) {
        this.f62187i = bArr;
        this.f62188j = bArr2;
        this.f62185g.set(true);
        this.f62186h.countDown();
    }
}
