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
import p423f.C7118r;
import p423f.p425b0.AbstractC7065c;
import p423f.p425b0.C7071i;
import p423f.p426c0.C7096q;
import p423f.p427s.C7141j;
import p423f.p427s.C7142k;
import p423f.p427s.C7143l;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p448h.p449i0.p458k.C7462h;
import p462i.AbstractC7561h;
import p462i.C7567m;
import p462i.C7570p;

/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* renamed from: b */
    private static final List<String> f27870b;

    /* renamed from: e */
    private final AtomicBoolean f27873e = new AtomicBoolean(false);

    /* renamed from: f */
    private final CountDownLatch f27874f = new CountDownLatch(1);

    /* renamed from: g */
    private byte[] f27875g;

    /* renamed from: h */
    private byte[] f27876h;

    /* renamed from: d */
    public static final C7756a f27872d = new C7756a(null);

    /* renamed from: a */
    private static final byte[] f27869a = {(byte) 42};

    /* renamed from: c */
    private static final PublicSuffixDatabase f27871c = new PublicSuffixDatabase();

    /* renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    /* loaded from: classes2.dex */
    public static final class C7756a {
        private C7756a() {
        }

        public /* synthetic */ C7756a(C7229g c7229g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final String m32677b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int m31000b;
            int m31000b2;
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
                        m31000b = 46;
                        z = false;
                    } else {
                        z = z2;
                        m31000b = C7313b.m31000b(bArr2[i8][i9], 255);
                    }
                    m31000b2 = m31000b - C7313b.m31000b(bArr[i5 + i10], 255);
                    if (m31000b2 != 0) {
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
                if (m31000b2 >= 0) {
                    if (m31000b2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                C7234l.m30616d(charset, "UTF_8");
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
        public final PublicSuffixDatabase mo26416c() {
            return PublicSuffixDatabase.f27871c;
        }
    }

    static {
        List<String> m30481b;
        m30481b = C7142k.m30481b("*");
        f27870b = m30481b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
        r4 = p423f.p426c0.C7096q.m30363i0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
        r1 = p423f.p426c0.C7096q.m30363i0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<String> m32671b(List<String> list) {
        String str;
        String str2;
        String str3;
        List<String> m30485f;
        List<String> m30485f2;
        List<String> m30363i0;
        if (this.f27873e.get() || !this.f27873e.compareAndSet(false, true)) {
            try {
                this.f27874f.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m32673e();
        }
        if (this.f27875g != null) {
            int size = list.size();
            byte[][] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                String str4 = list.get(i);
                Charset charset = StandardCharsets.UTF_8;
                C7234l.m30616d(charset, "UTF_8");
                Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = str4.getBytes(charset);
                C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
                bArr[i] = bytes;
            }
            int i2 = 0;
            while (true) {
                str = null;
                if (i2 >= size) {
                    str2 = null;
                    break;
                }
                C7756a c7756a = f27872d;
                byte[] bArr2 = this.f27875g;
                if (bArr2 == null) {
                    C7234l.m30629q("publicSuffixListBytes");
                }
                str2 = c7756a.m32677b(bArr2, bArr, i2);
                if (str2 != null) {
                    break;
                }
                i2++;
            }
            if (size > 1) {
                byte[][] bArr3 = (byte[][]) bArr.clone();
                int length = bArr3.length - 1;
                for (int i3 = 0; i3 < length; i3++) {
                    bArr3[i3] = f27869a;
                    C7756a c7756a2 = f27872d;
                    byte[] bArr4 = this.f27875g;
                    if (bArr4 == null) {
                        C7234l.m30629q("publicSuffixListBytes");
                    }
                    String m32677b = c7756a2.m32677b(bArr4, bArr3, i3);
                    if (m32677b != null) {
                        str3 = m32677b;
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
                    C7756a c7756a3 = f27872d;
                    byte[] bArr5 = this.f27876h;
                    if (bArr5 == null) {
                        C7234l.m30629q("publicSuffixExceptionListBytes");
                    }
                    String m32677b2 = c7756a3.m32677b(bArr5, bArr, i5);
                    if (m32677b2 != null) {
                        str = m32677b2;
                        break;
                    }
                    i5++;
                }
            }
            if (str != null) {
                m30363i0 = C7096q.m30363i0('!' + str, new char[]{'.'}, false, 0, 6, null);
                return m30363i0;
            } else if (str2 == null && str3 == null) {
                return f27870b;
            } else {
                if (str2 == null || m30485f == null) {
                    m30485f = C7143l.m30485f();
                }
                if (str3 == null || m30485f2 == null) {
                    m30485f2 = C7143l.m30485f();
                }
                return m30485f.size() > m30485f2.size() ? m30485f : m30485f2;
            }
        }
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
    }

    /* renamed from: d */
    private final void m32672d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            AbstractC7561h m32194d = C7570p.m32194d(new C7567m(C7570p.m32201k(resourceAsStream)));
            th = null;
            try {
                byte[] mo26028t = m32194d.mo26028t(m32194d.readInt());
                byte[] mo26028t2 = m32194d.mo26028t(m32194d.readInt());
                C7118r c7118r = C7118r.f26294a;
                synchronized (this) {
                    C7234l.m30615c(mo26028t);
                    this.f27875g = mo26028t;
                    C7234l.m30615c(mo26028t2);
                    this.f27876h = mo26028t2;
                }
                this.f27874f.countDown();
            } finally {
            }
        }
    }

    /* renamed from: e */
    private final void m32673e() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m32672d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C7462h.f27232c.mo25766g().mo25762k("Failed to read public suffix list", 5, e);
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
    private final List<String> m32674f(String str) {
        List<String> m30363i0;
        List<String> m30513u;
        m30363i0 = C7096q.m30363i0(str, new char[]{'.'}, false, 0, 6, null);
        if (C7234l.m30613a((String) C7141j.m30452B(m30363i0), "")) {
            m30513u = C7151t.m30513u(m30363i0, 1);
            return m30513u;
        }
        return m30363i0;
    }

    /* renamed from: c */
    public final String mo26415c(String str) {
        AbstractC7065c m30512t;
        AbstractC7065c m30245b;
        String m30248e;
        C7234l.m30617e(str, "domain");
        String unicode = IDN.toUnicode(str);
        C7234l.m30616d(unicode, "unicodeDomain");
        List<String> m32674f = m32674f(unicode);
        List<String> m32671b = m32671b(m32674f);
        if (m32674f.size() != m32671b.size() || m32671b.get(0).charAt(0) == '!') {
            char charAt = m32671b.get(0).charAt(0);
            int size = m32674f.size();
            int size2 = m32671b.size();
            if (charAt != '!') {
                size2++;
            }
            m30512t = C7151t.m30512t(m32674f(str));
            m30245b = C7071i.m30245b(m30512t, size - size2);
            m30248e = C7071i.m30248e(m30245b, ".", null, null, 0, null, null, 62, null);
            return m30248e;
        }
        return null;
    }
}
