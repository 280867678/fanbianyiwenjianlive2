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
import p426f.C7487r;
import p426f.p428b0.AbstractC7434c;
import p426f.p428b0.C7440i;
import p426f.p429c0.C7465q;
import p426f.p430s.C7510j;
import p426f.p430s.C7511k;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p451h.p452k0.p461k.C7837h;
import p466i.AbstractC7954h;
import p466i.C7961n;
import p466i.C7964q;

/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* renamed from: b */
    private static final List<String> f31617b;

    /* renamed from: e */
    private final AtomicBoolean f31620e = new AtomicBoolean(false);

    /* renamed from: f */
    private final CountDownLatch f31621f = new CountDownLatch(1);

    /* renamed from: g */
    private byte[] f31622g;

    /* renamed from: h */
    private byte[] f31623h;

    /* renamed from: d */
    public static final C8159a f31619d = new C8159a(null);

    /* renamed from: a */
    private static final byte[] f31616a = {(byte) 42};

    /* renamed from: c */
    private static final PublicSuffixDatabase f31618c = new PublicSuffixDatabase();

    /* renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    /* loaded from: classes2.dex */
    public static final class C8159a {
        private C8159a() {
        }

        public /* synthetic */ C8159a(C7598g c7598g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final String m181b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int m1616b;
            int m1616b2;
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
                        m1616b = 46;
                        z = false;
                    } else {
                        z = z2;
                        m1616b = C7687b.m1616b(bArr2[i8][i9], 255);
                    }
                    m1616b2 = m1616b - C7687b.m1616b(bArr[i5 + i10], 255);
                    if (m1616b2 != 0) {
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
                if (m1616b2 >= 0) {
                    if (m1616b2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                C7603l.m1981d(charset, "UTF_8");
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
            return PublicSuffixDatabase.f31618c;
        }
    }

    static {
        List<String> m2105b;
        m2105b = C7511k.m2105b("*");
        f31617b = m2105b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
        r4 = p426f.p429c0.C7465q.m2221l0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
        r1 = p426f.p429c0.C7465q.m2221l0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<String> m187b(List<String> list) {
        String str;
        String str2;
        String str3;
        List<String> m2100g;
        List<String> m2100g2;
        List<String> m2221l0;
        if (this.f31620e.get() || !this.f31620e.compareAndSet(false, true)) {
            try {
                this.f31621f.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m184e();
        }
        if (this.f31622g != null) {
            int size = list.size();
            byte[][] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                String str4 = list.get(i);
                Charset charset = StandardCharsets.UTF_8;
                C7603l.m1981d(charset, "UTF_8");
                Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = str4.getBytes(charset);
                C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
                bArr[i] = bytes;
            }
            int i2 = 0;
            while (true) {
                str = null;
                if (i2 >= size) {
                    str2 = null;
                    break;
                }
                C8159a c8159a = f31619d;
                byte[] bArr2 = this.f31622g;
                if (bArr2 == null) {
                    C7603l.m1968q("publicSuffixListBytes");
                }
                str2 = c8159a.m181b(bArr2, bArr, i2);
                if (str2 != null) {
                    break;
                }
                i2++;
            }
            if (size > 1) {
                byte[][] bArr3 = (byte[][]) bArr.clone();
                int length = bArr3.length - 1;
                for (int i3 = 0; i3 < length; i3++) {
                    bArr3[i3] = f31616a;
                    C8159a c8159a2 = f31619d;
                    byte[] bArr4 = this.f31622g;
                    if (bArr4 == null) {
                        C7603l.m1968q("publicSuffixListBytes");
                    }
                    String m181b = c8159a2.m181b(bArr4, bArr3, i3);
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
                    C8159a c8159a3 = f31619d;
                    byte[] bArr5 = this.f31623h;
                    if (bArr5 == null) {
                        C7603l.m1968q("publicSuffixExceptionListBytes");
                    }
                    String m181b2 = c8159a3.m181b(bArr5, bArr, i5);
                    if (m181b2 != null) {
                        str = m181b2;
                        break;
                    }
                    i5++;
                }
            }
            if (str != null) {
                m2221l0 = C7465q.m2221l0('!' + str, new char[]{'.'}, false, 0, 6, null);
                return m2221l0;
            } else if (str2 == null && str3 == null) {
                return f31617b;
            } else {
                if (str2 == null || m2100g == null) {
                    m2100g = C7512l.m2100g();
                }
                if (str3 == null || m2100g2 == null) {
                    m2100g2 = C7512l.m2100g();
                }
                return m2100g.size() > m2100g2.size() ? m2100g : m2100g2;
            }
        }
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
    }

    /* renamed from: d */
    private final void m185d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            AbstractC7954h m603d = C7964q.m603d(new C7961n(C7964q.m596k(resourceAsStream)));
            th = null;
            try {
                byte[] mo542v = m603d.mo542v(m603d.readInt());
                byte[] mo542v2 = m603d.mo542v(m603d.readInt());
                C7487r c7487r = C7487r.f29901a;
                synchronized (this) {
                    C7603l.m1982c(mo542v);
                    this.f31622g = mo542v;
                    C7603l.m1982c(mo542v2);
                    this.f31623h = mo542v2;
                }
                this.f31621f.countDown();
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
                    C7837h.f30844c.m1008g().m1020k("Failed to read public suffix list", 5, e);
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
        List<String> m2221l0;
        List<String> m2068w;
        m2221l0 = C7465q.m2221l0(str, new char[]{'.'}, false, 0, 6, null);
        if (C7603l.m1984a((String) C7510j.m2136D(m2221l0), "")) {
            m2068w = C7520t.m2068w(m2221l0, 1);
            return m2068w;
        }
        return m2221l0;
    }

    /* renamed from: c */
    public final String m186c(String str) {
        AbstractC7434c m2069v;
        AbstractC7434c m2342b;
        String m2339e;
        C7603l.m1980e(str, "domain");
        String unicode = IDN.toUnicode(str);
        C7603l.m1981d(unicode, "unicodeDomain");
        List<String> m183f = m183f(unicode);
        List<String> m187b = m187b(m183f);
        if (m183f.size() != m187b.size() || m187b.get(0).charAt(0) == '!') {
            char charAt = m187b.get(0).charAt(0);
            int size = m183f.size();
            int size2 = m187b.size();
            if (charAt != '!') {
                size2++;
            }
            m2069v = C7520t.m2069v(m183f(str));
            m2342b = C7440i.m2342b(m2069v, size - size2);
            m2339e = C7440i.m2339e(m2342b, ".", null, null, 0, null, null, 62, null);
            return m2339e;
        }
        return null;
    }
}
