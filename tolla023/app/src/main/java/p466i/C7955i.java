package p466i;

import com.umeng.analytics.pro.C6879cb;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Objects;
import p426f.p429c0.C7464p;
import p426f.p430s.C7505g;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p466i.p467e0.C7947b;

/* renamed from: i.i */
/* loaded from: classes2.dex */
public class C7955i implements Serializable, Comparable<C7955i> {

    /* renamed from: c */
    private transient int f31123c;

    /* renamed from: d */
    private transient String f31124d;

    /* renamed from: e */
    private final byte[] f31125e;

    /* renamed from: b */
    public static final C7956a f31122b = new C7956a(null);

    /* renamed from: a */
    public static final C7955i f31121a = new C7955i(new byte[0]);

    /* renamed from: i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7956a {
        private C7956a() {
        }

        public /* synthetic */ C7956a(C7598g c7598g) {
            this();
        }

        /* renamed from: f */
        public static /* synthetic */ C7955i m627f(C7956a c7956a, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            return c7956a.m628e(bArr, i, i2);
        }

        /* renamed from: a */
        public final C7955i m632a(String str) {
            C7603l.m1980e(str, "$this$decodeBase64");
            byte[] m735a = C7931a.m735a(str);
            if (m735a != null) {
                return new C7955i(m735a);
            }
            return null;
        }

        /* renamed from: b */
        public final C7955i m631b(String str) {
            int m693e;
            int m693e2;
            C7603l.m1980e(str, "$this$decodeHex");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                m693e = C7947b.m693e(str.charAt(i2));
                m693e2 = C7947b.m693e(str.charAt(i2 + 1));
                bArr[i] = (byte) ((m693e << 4) + m693e2);
            }
            return new C7955i(bArr);
        }

        /* renamed from: c */
        public final C7955i m630c(String str, Charset charset) {
            C7603l.m1980e(str, "$this$encode");
            C7603l.m1980e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
            return new C7955i(bytes);
        }

        /* renamed from: d */
        public final C7955i m629d(String str) {
            C7603l.m1980e(str, "$this$encodeUtf8");
            C7955i c7955i = new C7955i(C7933b.m732a(str));
            c7955i.m638p(str);
            return c7955i;
        }

        /* renamed from: e */
        public final C7955i m628e(byte[] bArr, int i, int i2) {
            byte[] m2155e;
            C7603l.m1980e(bArr, "$this$toByteString");
            C7935c.m729b(bArr.length, i, i2);
            m2155e = C7505g.m2155e(bArr, i, i2 + i);
            return new C7955i(m2155e);
        }
    }

    public C7955i(byte[] bArr) {
        C7603l.m1980e(bArr, "data");
        this.f31125e = bArr;
    }

    /* renamed from: a */
    public String mo528a() {
        return C7931a.m733c(m643e(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(C7955i c7955i) {
        C7603l.m1980e(c7955i, "other");
        int m635s = m635s();
        int m635s2 = c7955i.m635s();
        int min = Math.min(m635s, m635s2);
        for (int i = 0; i < min; i++) {
            int m644d = m644d(i) & 255;
            int m644d2 = c7955i.m644d(i) & 255;
            if (m644d != m644d2) {
                return m644d < m644d2 ? -1 : 1;
            }
        }
        if (m635s == m635s2) {
            return 0;
        }
        if (m635s < m635s2) {
        }
    }

    /* renamed from: c */
    public C7955i mo527c(String str) {
        C7603l.m1980e(str, "algorithm");
        byte[] digest = MessageDigest.getInstance(str).digest(this.f31125e);
        C7603l.m1981d(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new C7955i(digest);
    }

    /* renamed from: d */
    public final byte m644d(int i) {
        return mo523k(i);
    }

    /* renamed from: e */
    public final byte[] m643e() {
        return this.f31125e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7955i) {
            C7955i c7955i = (C7955i) obj;
            if (c7955i.m635s() == m643e().length && c7955i.mo521n(0, m643e(), 0, m643e().length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final int m642f() {
        return this.f31123c;
    }

    /* renamed from: g */
    public int mo526g() {
        return m643e().length;
    }

    /* renamed from: h */
    public final String m641h() {
        return this.f31124d;
    }

    public int hashCode() {
        int m642f = m642f();
        if (m642f != 0) {
            return m642f;
        }
        int hashCode = Arrays.hashCode(m643e());
        m639o(hashCode);
        return hashCode;
    }

    /* renamed from: i */
    public String mo525i() {
        byte[] m643e;
        char[] cArr = new char[m643e().length * 2];
        int i = 0;
        for (byte b : m643e()) {
            int i2 = i + 1;
            cArr[i] = C7947b.m692f()[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = C7947b.m692f()[b & C6879cb.f27188m];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    public byte[] mo524j() {
        return m643e();
    }

    /* renamed from: k */
    public byte mo523k(int i) {
        return m643e()[i];
    }

    /* renamed from: l */
    public C7955i m640l() {
        return mo527c("MD5");
    }

    /* renamed from: m */
    public boolean mo522m(int i, C7955i c7955i, int i2, int i3) {
        C7603l.m1980e(c7955i, "other");
        return c7955i.mo521n(i2, m643e(), i, i3);
    }

    /* renamed from: n */
    public boolean mo521n(int i, byte[] bArr, int i2, int i3) {
        C7603l.m1980e(bArr, "other");
        return i >= 0 && i <= m643e().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C7935c.m730a(m643e(), i, bArr, i2, i3);
    }

    /* renamed from: o */
    public final void m639o(int i) {
        this.f31123c = i;
    }

    /* renamed from: p */
    public final void m638p(String str) {
        this.f31124d = str;
    }

    /* renamed from: q */
    public C7955i m637q() {
        return mo527c("SHA-1");
    }

    /* renamed from: r */
    public C7955i m636r() {
        return mo527c("SHA-256");
    }

    /* renamed from: s */
    public final int m635s() {
        return mo526g();
    }

    /* renamed from: t */
    public final boolean m634t(C7955i c7955i) {
        C7603l.m1980e(c7955i, "prefix");
        return mo522m(0, c7955i, 0, c7955i.m635s());
    }

    public String toString() {
        int m695c;
        String m2261w;
        String m2261w2;
        String m2261w3;
        StringBuilder sb;
        C7955i c7955i;
        byte[] m2155e;
        boolean z = true;
        if (m643e().length == 0) {
            return "[size=0]";
        }
        m695c = C7947b.m695c(m643e(), 64);
        if (m695c != -1) {
            String m633v = m633v();
            Objects.requireNonNull(m633v, "null cannot be cast to non-null type java.lang.String");
            String substring = m633v.substring(0, m695c);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            m2261w = C7464p.m2261w(substring, "\\", "\\\\", false, 4, null);
            m2261w2 = C7464p.m2261w(m2261w, "\n", "\\n", false, 4, null);
            m2261w3 = C7464p.m2261w(m2261w2, "\r", "\\r", false, 4, null);
            if (m695c < m633v.length()) {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(m643e().length);
                sb.append(" text=");
                sb.append(m2261w3);
                sb.append("…]");
            } else {
                sb = new StringBuilder();
                sb.append("[text=");
                sb.append(m2261w3);
                sb.append(']');
            }
        } else if (m643e().length <= 64) {
            sb = new StringBuilder();
            sb.append("[hex=");
            sb.append(mo525i());
            sb.append(']');
        } else {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(m643e().length);
            sb.append(" hex=");
            if (64 > m643e().length) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("endIndex > length(" + m643e().length + ')').toString());
            }
            if (64 == m643e().length) {
                c7955i = this;
            } else {
                m2155e = C7505g.m2155e(m643e(), 0, 64);
                c7955i = new C7955i(m2155e);
            }
            sb.append(c7955i.mo525i());
            sb.append("…]");
        }
        return sb.toString();
    }

    /* renamed from: u */
    public C7955i mo520u() {
        byte b;
        for (int i = 0; i < m643e().length; i++) {
            byte b2 = m643e()[i];
            byte b3 = (byte) 65;
            if (b2 >= b3 && b2 <= (b = (byte) 90)) {
                byte[] m643e = m643e();
                byte[] copyOf = Arrays.copyOf(m643e, m643e.length);
                C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b4 = copyOf[i2];
                    if (b4 >= b3 && b4 <= b) {
                        copyOf[i2] = (byte) (b4 + 32);
                    }
                }
                return new C7955i(copyOf);
            }
        }
        return this;
    }

    /* renamed from: v */
    public String m633v() {
        String m641h = m641h();
        if (m641h == null) {
            String m731b = C7933b.m731b(mo524j());
            m638p(m731b);
            return m731b;
        }
        return m641h;
    }

    /* renamed from: w */
    public void mo519w(C7949f c7949f, int i, int i2) {
        C7603l.m1980e(c7949f, "buffer");
        C7947b.m694d(this, c7949f, i, i2);
    }
}
