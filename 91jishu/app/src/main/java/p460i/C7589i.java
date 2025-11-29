package p460i;

import com.umeng.analytics.pro.C6537cb;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Objects;
import p421f.p424c0.C7122p;
import p421f.p425s.C7163g;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p460i.p461d0.C7581b;

/* renamed from: i.i */
/* loaded from: classes2.dex */
public class C7589i implements Serializable, Comparable<C7589i> {

    /* renamed from: c */
    private transient int f30254c;

    /* renamed from: d */
    private transient String f30255d;

    /* renamed from: e */
    private final byte[] f30256e;

    /* renamed from: b */
    public static final C7590a f30253b = new C7590a(null);

    /* renamed from: a */
    public static final C7589i f30252a = new C7589i(new byte[0]);

    /* renamed from: i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7590a {
        private C7590a() {
        }

        public /* synthetic */ C7590a(C7256g c7256g) {
            this();
        }

        /* renamed from: f */
        public static /* synthetic */ C7589i m589f(C7590a c7590a, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            return c7590a.m590e(bArr, i, i2);
        }

        /* renamed from: a */
        public final C7589i m594a(String str) {
            C7261l.m1863e(str, "$this$decodeBase64");
            byte[] m690a = C7567a.m690a(str);
            if (m690a != null) {
                return new C7589i(m690a);
            }
            return null;
        }

        /* renamed from: b */
        public final C7589i m593b(String str) {
            C7261l.m1863e(str, "$this$decodeHex");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((C7581b.m647e(str.charAt(i2)) << 4) + C7581b.m647e(str.charAt(i2 + 1)));
            }
            return new C7589i(bArr);
        }

        /* renamed from: c */
        public final C7589i m592c(String str, Charset charset) {
            C7261l.m1863e(str, "$this$encode");
            C7261l.m1863e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
            return new C7589i(bytes);
        }

        /* renamed from: d */
        public final C7589i m591d(String str) {
            C7261l.m1863e(str, "$this$encodeUtf8");
            C7589i c7589i = new C7589i(C7569b.m687a(str));
            c7589i.m600p(str);
            return c7589i;
        }

        /* renamed from: e */
        public final C7589i m590e(byte[] bArr, int i, int i2) {
            byte[] m2031e;
            C7261l.m1863e(bArr, "$this$toByteString");
            C7571c.m684b(bArr.length, i, i2);
            m2031e = C7163g.m2031e(bArr, i, i2 + i);
            return new C7589i(m2031e);
        }
    }

    public C7589i(byte[] bArr) {
        C7261l.m1863e(bArr, "data");
        this.f30256e = bArr;
    }

    /* renamed from: a */
    public String mo498a() {
        return C7567a.m688c(m605e(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(C7589i c7589i) {
        C7261l.m1863e(c7589i, "other");
        int m597s = m597s();
        int m597s2 = c7589i.m597s();
        int min = Math.min(m597s, m597s2);
        for (int i = 0; i < min; i++) {
            int m606d = m606d(i) & 255;
            int m606d2 = c7589i.m606d(i) & 255;
            if (m606d != m606d2) {
                return m606d < m606d2 ? -1 : 1;
            }
        }
        if (m597s == m597s2) {
            return 0;
        }
        if (m597s < m597s2) {
        }
    }

    /* renamed from: c */
    public C7589i mo497c(String str) {
        C7261l.m1863e(str, "algorithm");
        byte[] digest = MessageDigest.getInstance(str).digest(this.f30256e);
        C7261l.m1864d(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new C7589i(digest);
    }

    /* renamed from: d */
    public final byte m606d(int i) {
        return mo493k(i);
    }

    /* renamed from: e */
    public final byte[] m605e() {
        return this.f30256e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7589i) {
            C7589i c7589i = (C7589i) obj;
            if (c7589i.m597s() == m605e().length && c7589i.mo491n(0, m605e(), 0, m605e().length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final int m604f() {
        return this.f30254c;
    }

    /* renamed from: g */
    public int mo496g() {
        return m605e().length;
    }

    /* renamed from: h */
    public final String m603h() {
        return this.f30255d;
    }

    public int hashCode() {
        int m604f = m604f();
        if (m604f != 0) {
            return m604f;
        }
        int hashCode = Arrays.hashCode(m605e());
        m601o(hashCode);
        return hashCode;
    }

    /* renamed from: i */
    public String mo495i() {
        byte[] m605e;
        char[] cArr = new char[m605e().length * 2];
        int i = 0;
        for (byte b : m605e()) {
            int i2 = i + 1;
            cArr[i] = C7581b.m646f()[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = C7581b.m646f()[b & C6537cb.f26430m];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    public byte[] mo494j() {
        return m605e();
    }

    /* renamed from: k */
    public byte mo493k(int i) {
        return m605e()[i];
    }

    /* renamed from: l */
    public C7589i m602l() {
        return mo497c("MD5");
    }

    /* renamed from: m */
    public boolean mo492m(int i, C7589i c7589i, int i2, int i3) {
        C7261l.m1863e(c7589i, "other");
        return c7589i.mo491n(i2, m605e(), i, i3);
    }

    /* renamed from: n */
    public boolean mo491n(int i, byte[] bArr, int i2, int i3) {
        C7261l.m1863e(bArr, "other");
        return i >= 0 && i <= m605e().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C7571c.m685a(m605e(), i, bArr, i2, i3);
    }

    /* renamed from: o */
    public final void m601o(int i) {
        this.f30254c = i;
    }

    /* renamed from: p */
    public final void m600p(String str) {
        this.f30255d = str;
    }

    /* renamed from: q */
    public C7589i m599q() {
        return mo497c("SHA-1");
    }

    /* renamed from: r */
    public C7589i m598r() {
        return mo497c("SHA-256");
    }

    /* renamed from: s */
    public final int m597s() {
        return mo496g();
    }

    /* renamed from: t */
    public final boolean m596t(C7589i c7589i) {
        C7261l.m1863e(c7589i, "prefix");
        return mo492m(0, c7589i, 0, c7589i.m597s());
    }

    public String toString() {
        String m2136v;
        String m2136v2;
        String m2136v3;
        StringBuilder sb;
        C7589i c7589i;
        byte[] m2031e;
        boolean z = true;
        if (m605e().length == 0) {
            return "[size=0]";
        }
        int m649c = C7581b.m649c(m605e(), 64);
        if (m649c != -1) {
            String m595v = m595v();
            Objects.requireNonNull(m595v, "null cannot be cast to non-null type java.lang.String");
            String substring = m595v.substring(0, m649c);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            m2136v = C7122p.m2136v(substring, "\\", "\\\\", false, 4, null);
            m2136v2 = C7122p.m2136v(m2136v, "\n", "\\n", false, 4, null);
            m2136v3 = C7122p.m2136v(m2136v2, "\r", "\\r", false, 4, null);
            if (m649c < m595v.length()) {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(m605e().length);
                sb.append(" text=");
                sb.append(m2136v3);
                sb.append("…]");
            } else {
                sb = new StringBuilder();
                sb.append("[text=");
                sb.append(m2136v3);
                sb.append(']');
            }
        } else if (m605e().length <= 64) {
            sb = new StringBuilder();
            sb.append("[hex=");
            sb.append(mo495i());
            sb.append(']');
        } else {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(m605e().length);
            sb.append(" hex=");
            if (64 > m605e().length) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("endIndex > length(" + m605e().length + ')').toString());
            }
            if (64 == m605e().length) {
                c7589i = this;
            } else {
                m2031e = C7163g.m2031e(m605e(), 0, 64);
                c7589i = new C7589i(m2031e);
            }
            sb.append(c7589i.mo495i());
            sb.append("…]");
        }
        return sb.toString();
    }

    /* renamed from: u */
    public C7589i mo490u() {
        byte b;
        for (int i = 0; i < m605e().length; i++) {
            byte b2 = m605e()[i];
            byte b3 = (byte) 65;
            if (b2 >= b3 && b2 <= (b = (byte) 90)) {
                byte[] m605e = m605e();
                byte[] copyOf = Arrays.copyOf(m605e, m605e.length);
                C7261l.m1864d(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b4 = copyOf[i2];
                    if (b4 >= b3 && b4 <= b) {
                        copyOf[i2] = (byte) (b4 + 32);
                    }
                }
                return new C7589i(copyOf);
            }
        }
        return this;
    }

    /* renamed from: v */
    public String m595v() {
        String m603h = m603h();
        if (m603h == null) {
            String m686b = C7569b.m686b(mo494j());
            m600p(m686b);
            return m686b;
        }
        return m603h;
    }

    /* renamed from: w */
    public void mo489w(C7584f c7584f, int i, int i2) {
        C7261l.m1863e(c7584f, "buffer");
        C7581b.m648d(this, c7584f, i, i2);
    }
}
