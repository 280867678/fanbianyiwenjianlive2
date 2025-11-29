package p054c.p055a.p063h;

import java.io.IOException;
import java.io.InputStream;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.slf4j.Marker;
import p054c.p055a.Util;
import p054c.p055a.p062g.Platform;
import p462d.BufferedSource;
import p462d.GzipSource;
import p462d.Okio;

/* renamed from: c.a.h.a */
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a */
    private static final byte[] f4785a = {42};

    /* renamed from: b */
    private static final String[] f4786b = new String[0];

    /* renamed from: c */
    private static final String[] f4787c = {Marker.ANY_MARKER};

    /* renamed from: d */
    private static final PublicSuffixDatabase f4788d = new PublicSuffixDatabase();

    /* renamed from: e */
    private final AtomicBoolean f4789e = new AtomicBoolean(false);

    /* renamed from: f */
    private final CountDownLatch f4790f = new CountDownLatch(1);

    /* renamed from: g */
    private byte[] f4791g;

    /* renamed from: h */
    private byte[] f4792h;

    /* renamed from: a */
    public static PublicSuffixDatabase m21221a() {
        return f4788d;
    }

    /* renamed from: a */
    public String m21220a(String str) {
        int i;
        if (str != null) {
            String[] split = IDN.toUnicode(str).split("\\.");
            String[] a = m21218a(split);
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
    private String[] m21218a(String[] strArr) {
        String str;
        String str2;
        String str3;
        String[] strArr2;
        String[] strArr3;
        if (this.f4789e.get() || !this.f4789e.compareAndSet(false, true)) {
            try {
                this.f4790f.await();
            } catch (InterruptedException unused) {
            }
        } else {
            m21217b();
        }
        synchronized (this) {
            if (this.f4791g == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] bArr = new byte[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            bArr[i] = strArr[i].getBytes(Util.f4520e);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= bArr.length) {
                str = null;
                break;
            }
            str = m21219a(this.f4791g, bArr, i2);
            if (str != null) {
                break;
            }
            i2++;
        }
        if (bArr.length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i3 = 0; i3 < bArr2.length - 1; i3++) {
                bArr2[i3] = f4785a;
                str2 = m21219a(this.f4791g, bArr2, i3);
                if (str2 != null) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 != null) {
            for (int i4 = 0; i4 < bArr.length - 1; i4++) {
                str3 = m21219a(this.f4792h, bArr, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            return ("!" + str3).split("\\.");
        } else if (str == null && str2 == null) {
            return f4787c;
        } else {
            if (str != null) {
                strArr2 = str.split("\\.");
            } else {
                strArr2 = f4786b;
            }
            if (str2 != null) {
                strArr3 = str2.split("\\.");
            } else {
                strArr3 = f4786b;
            }
            return strArr2.length > strArr3.length ? strArr2 : strArr3;
        }
    }

    /* renamed from: a */
    private static String m21219a(byte[] bArr, byte[][] bArr2, int i) {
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
                    i3 = bArr2[i10][i11] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                }
                i4 = i3 - (bArr[i7 + i12] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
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
                    return new String(bArr, i7, i9, Util.f4520e);
                } else {
                    i5 = i2 + 1;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m21217b() {
        byte[] bArr;
        InputStream resourceAsStream = PublicSuffixDatabase.class.getClassLoader().getResourceAsStream("publicsuffixes.gz");
        byte[] bArr2 = null;
        if (resourceAsStream != null) {
            BufferedSource a = Okio.m259a(new GzipSource(Okio.m257a(resourceAsStream)));
            try {
                try {
                    byte[] bArr3 = new byte[a.mo214i()];
                    a.mo225a(bArr3);
                    bArr = new byte[a.mo214i()];
                    a.mo225a(bArr);
                    Util.m21479a(a);
                    bArr2 = bArr3;
                } catch (IOException e) {
                    Platform.m21225b().mo21233a(5, "Failed to read public suffix list", e);
                    Util.m21479a(a);
                    bArr = null;
                }
            } catch (Throwable th) {
                Util.m21479a(a);
                throw th;
            }
        } else {
            bArr = null;
        }
        synchronized (this) {
            this.f4791g = bArr2;
            this.f4792h = bArr;
        }
        this.f4790f.countDown();
    }
}
