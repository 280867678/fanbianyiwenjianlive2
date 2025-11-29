package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p421f.C7145r;
import p421f.p423b0.AbstractC7092c;
import p421f.p423b0.C7098i;
import p421f.p424c0.C7123q;
import p421f.p425s.C7168j;
import p421f.p425s.C7169k;
import p421f.p425s.C7170l;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p446h.p447i0.p456k.C7489h;
import p460i.AbstractC7588h;
import p460i.C7594m;
import p460i.C7597p;

/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* renamed from: b */
    private static final List<String> f30719b;

    /* renamed from: e */
    private final AtomicBoolean f30722e = new AtomicBoolean(false);

    /* renamed from: f */
    private final CountDownLatch f30723f = new CountDownLatch(1);

    /* renamed from: g */
    private byte[] f30724g;

    /* renamed from: h */
    private byte[] f30725h;

    /* renamed from: d */
    public static final C7783a f30721d = new C7783a(null);

    /* renamed from: a */
    private static final byte[] f30718a = {(byte) 42};

    /* renamed from: c */
    private static final PublicSuffixDatabase f30720c = new PublicSuffixDatabase();

    /* renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    /* loaded from: classes2.dex */
    public static final class C7783a {
        private C7783a() {
        }

        public /* synthetic */ C7783a(C7256g c7256g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final String m181b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int m1514b;
            int m1514b2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != ((byte) 10)) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        m1514b = 46;
                        z = false;
                    } else {
                        z = z2;
                        m1514b = C7340b.m1514b(bArr2[i8][i9], 255);
                    }
                    m1514b2 = m1514b - C7340b.m1514b(bArr[i5 + i10], 255);
                    if (m1514b2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    } else if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else if (i8 == bArr2.length - 1) {
                        break;
                    } else {
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (m1514b2 >= 0) {
                    if (m1514b2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                C7261l.m1864d(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i5 - 1;
            }
            return null;
        }

        /* renamed from: c */
        public final PublicSuffixDatabase m180c() {
            return PublicSuffixDatabase.f30720c;
        }
    }

    static {
        List<String> m1985b;
        m1985b = C7169k.m1985b("*");
        f30719b = m1985b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
        r4 = p421f.p424c0.C7123q.m2097i0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
        r1 = p421f.p424c0.C7123q.m2097i0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<String> m187b(List<String> list) {
        String str;
        String str2;
        String str3;
        List<String> m1981f;
        List<String> m1981f2;
        List<String> m2097i0;
        if (this.f30722e.get() || !this.f30722e.compareAndSet(false, true)) {
            try {
                this.f30723f.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m184e();
        }
        if (this.f30724g != null) {
            int size = list.size();
            byte[][] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                String str4 = list.get(i);
                Charset charset = StandardCharsets.UTF_8;
                C7261l.m1864d(charset, "UTF_8");
                Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = str4.getBytes(charset);
                C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
                bArr[i] = bytes;
            }
            int i2 = 0;
            while (true) {
                str = null;
                if (i2 >= size) {
                    str2 = null;
                    break;
                }
                C7783a c7783a = f30721d;
                byte[] bArr2 = this.f30724g;
                if (bArr2 == null) {
                    C7261l.m1851q("publicSuffixListBytes");
                }
                str2 = c7783a.m181b(bArr2, bArr, i2);
                if (str2 != null) {
                    break;
                }
                i2++;
            }
            if (size > 1) {
                byte[][] bArr3 = (byte[][]) bArr.clone();
                int length = bArr3.length - 1;
                for (int i3 = 0; i3 < length; i3++) {
                    bArr3[i3] = f30718a;
                    C7783a c7783a2 = f30721d;
                    byte[] bArr4 = this.f30724g;
                    if (bArr4 == null) {
                        C7261l.m1851q("publicSuffixListBytes");
                    }
                    String m181b = c7783a2.m181b(bArr4, bArr3, i3);
                    if (m181b != null) {
                        str3 = m181b;
                        break;
                    }
                }
            }
            str3 = null;
            if (str3 != null) {
                int i4 = size - 1;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        break;
                    }
                    C7783a c7783a3 = f30721d;
                    byte[] bArr5 = this.f30725h;
                    if (bArr5 == null) {
                        C7261l.m1851q("publicSuffixExceptionListBytes");
                    }
                    String m181b2 = c7783a3.m181b(bArr5, bArr, i5);
                    if (m181b2 != null) {
                        str = m181b2;
                        break;
                    }
                    i5++;
                }
            }
            if (str != null) {
                m2097i0 = C7123q.m2097i0('!' + str, new char[]{'.'}, false, 0, 6, null);
                return m2097i0;
            } else if (str2 == null && str3 == null) {
                return f30719b;
            } else {
                if (str2 == null || m1981f == null) {
                    m1981f = C7170l.m1981f();
                }
                if (str3 == null || m1981f2 == null) {
                    m1981f2 = C7170l.m1981f();
                }
                return m1981f.size() > m1981f2.size() ? m1981f : m1981f2;
            }
        }
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
    }

    /* renamed from: d */
    private final void m185d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            AbstractC7588h m568d = C7597p.m568d(new C7594m(C7597p.m561k(resourceAsStream)));
            th = null;
            try {
                byte[] mo513t = m568d.mo513t(m568d.readInt());
                byte[] mo513t2 = m568d.mo513t(m568d.readInt());
                C7145r c7145r = C7145r.f29143a;
                synchronized (this) {
                    C7261l.m1865c(mo513t);
                    this.f30724g = mo513t;
                    C7261l.m1865c(mo513t2);
                    this.f30725h = mo513t2;
                }
                this.f30723f.countDown();
            } finally {
            }
        }
    }

    /* renamed from: e */
    private final void m184e() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m185d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C7489h.f30081c.m908g().m920k("Failed to read public suffix list", 5, e);
                    if (!z) {
                        return;
                    }
                    Thread.currentThread().interrupt();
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

    /* renamed from: f */
    private final List<String> m183f(String str) {
        List<String> m2097i0;
        List<String> m1953u;
        m2097i0 = C7123q.m2097i0(str, new char[]{'.'}, false, 0, 6, null);
        if (C7261l.m1867a((String) C7168j.m2014B(m2097i0), "")) {
            m1953u = C7178t.m1953u(m2097i0, 1);
            return m1953u;
        }
        return m2097i0;
    }

    /* renamed from: c */
    public final String m186c(String str) {
        AbstractC7092c m1954t;
        AbstractC7092c m2213b;
        String m2210e;
        C7261l.m1863e(str, "domain");
        String unicode = IDN.toUnicode(str);
        C7261l.m1864d(unicode, "unicodeDomain");
        List<String> m183f = m183f(unicode);
        List<String> m187b = m187b(m183f);
        if (m183f.size() != m187b.size() || m187b.get(0).charAt(0) == '!') {
            char charAt = m187b.get(0).charAt(0);
            int size = m183f.size();
            int size2 = m187b.size();
            if (charAt != '!') {
                size2++;
            }
            m1954t = C7178t.m1954t(m183f(str));
            m2213b = C7098i.m2213b(m1954t, size - size2);
            m2210e = C7098i.m2210e(m2213b, ".", null, null, 0, null, null, 62, null);
            return m2210e;
        }
        return null;
    }
}
