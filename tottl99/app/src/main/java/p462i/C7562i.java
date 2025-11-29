package p462i;

import com.umeng.analytics.pro.C6510cb;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Objects;
import p423f.p426c0.C7095p;
import p423f.p427s.C7136g;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p462i.p463d0.C7554b;

/* renamed from: i.i */
/* loaded from: classes2.dex */
public class C7562i implements Serializable, Comparable<C7562i> {

    /* renamed from: c */
    private transient int f27405c;

    /* renamed from: d */
    private transient String f27406d;

    /* renamed from: e */
    private final byte[] f27407e;

    /* renamed from: b */
    public static final C7563a f27404b = new C7563a(null);

    /* renamed from: a */
    public static final C7562i f27403a = new C7562i(new byte[0]);

    /* renamed from: i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7563a {
        private C7563a() {
        }

        public /* synthetic */ C7563a(C7229g c7229g) {
            this();
        }

        /* renamed from: f */
        public static /* synthetic */ C7562i m32158f(C7563a c7563a, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            return c7563a.mo26083e(bArr, i, i2);
        }

        /* renamed from: a */
        public final C7562i mo26079a(String str) {
            C7234l.m30617e(str, "$this$decodeBase64");
            byte[] m31986a = C7540a.m31986a(str);
            if (m31986a != null) {
                return new C7562i(m31986a);
            }
            return null;
        }

        /* renamed from: b */
        public final C7562i mo26080b(String str) {
            C7234l.m30617e(str, "$this$decodeHex");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((C7554b.m32047e(str.charAt(i2)) << 4) + C7554b.m32047e(str.charAt(i2 + 1)));
            }
            return new C7562i(bArr);
        }

        /* renamed from: c */
        public final C7562i mo26081c(String str, Charset charset) {
            C7234l.m30617e(str, "$this$encode");
            C7234l.m30617e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
            return new C7562i(bytes);
        }

        /* renamed from: d */
        public final C7562i mo26082d(String str) {
            C7234l.m30617e(str, "$this$encodeUtf8");
            C7562i c7562i = new C7562i(C7542b.m31991a(str));
            c7562i.mo26070p(str);
            return c7562i;
        }

        /* renamed from: e */
        public final C7562i mo26083e(byte[] bArr, int i, int i2) {
            byte[] m30435e;
            C7234l.m30617e(bArr, "$this$toByteString");
            C7544c.m31996b(bArr.length, i, i2);
            m30435e = C7136g.m30435e(bArr, i, i2 + i);
            return new C7562i(m30435e);
        }
    }

    public C7562i(byte[] bArr) {
        C7234l.m30617e(bArr, "data");
        this.f27407e = bArr;
    }

    /* renamed from: a */
    public String mo26052a() {
        return C7540a.m31988c(mo26057e(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(C7562i c7562i) {
        C7234l.m30617e(c7562i, "other");
        int mo26073s = mo26073s();
        int mo26073s2 = c7562i.mo26073s();
        int min = Math.min(mo26073s, mo26073s2);
        for (int i = 0; i < min; i++) {
            int mo26056d = mo26056d(i) & 255;
            int mo26056d2 = c7562i.mo26056d(i) & 255;
            if (mo26056d != mo26056d2) {
                return mo26056d < mo26056d2 ? -1 : 1;
            }
        }
        if (mo26073s == mo26073s2) {
            return 0;
        }
        if (mo26073s < mo26073s2) {
        }
    }

    /* renamed from: c */
    public C7562i mo26054c(String str) {
        C7234l.m30617e(str, "algorithm");
        byte[] digest = MessageDigest.getInstance(str).digest(this.f27407e);
        C7234l.m30616d(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new C7562i(digest);
    }

    /* renamed from: d */
    public final byte mo26056d(int i) {
        return mo26065k(i);
    }

    /* renamed from: e */
    public final byte[] mo26057e() {
        return this.f27407e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7562i) {
            C7562i c7562i = (C7562i) obj;
            if (c7562i.mo26073s() == mo26057e().length && c7562i.mo26068n(0, mo26057e(), 0, mo26057e().length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final int mo26059f() {
        return this.f27405c;
    }

    /* renamed from: g */
    public int mo26060g() {
        return mo26057e().length;
    }

    /* renamed from: h */
    public final String mo26061h() {
        return this.f27406d;
    }

    public int hashCode() {
        int mo26059f = mo26059f();
        if (mo26059f != 0) {
            return mo26059f;
        }
        int hashCode = Arrays.hashCode(mo26057e());
        mo26069o(hashCode);
        return hashCode;
    }

    /* renamed from: i */
    public String mo26063i() {
        byte[] mo26057e;
        char[] cArr = new char[mo26057e().length * 2];
        int i = 0;
        for (byte b : mo26057e()) {
            int i2 = i + 1;
            cArr[i] = C7554b.m32048f()[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = C7554b.m32048f()[b & C6510cb.f24269m];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    public byte[] mo26064j() {
        return mo26057e();
    }

    /* renamed from: k */
    public byte mo26065k(int i) {
        return mo26057e()[i];
    }

    /* renamed from: l */
    public C7562i mo26066l() {
        return mo26054c("MD5");
    }

    /* renamed from: m */
    public boolean mo26067m(int i, C7562i c7562i, int i2, int i3) {
        C7234l.m30617e(c7562i, "other");
        return c7562i.mo26068n(i2, mo26057e(), i, i3);
    }

    /* renamed from: n */
    public boolean mo26068n(int i, byte[] bArr, int i2, int i3) {
        C7234l.m30617e(bArr, "other");
        return i >= 0 && i <= mo26057e().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C7544c.m31995a(mo26057e(), i, bArr, i2, i3);
    }

    /* renamed from: o */
    public final void mo26069o(int i) {
        this.f27405c = i;
    }

    /* renamed from: p */
    public final void mo26070p(String str) {
        this.f27406d = str;
    }

    /* renamed from: q */
    public C7562i mo26071q() {
        return mo26054c("SHA-1");
    }

    /* renamed from: r */
    public C7562i mo26072r() {
        return mo26054c("SHA-256");
    }

    /* renamed from: s */
    public final int mo26073s() {
        return mo26060g();
    }

    /* renamed from: t */
    public final boolean mo26074t(C7562i c7562i) {
        C7234l.m30617e(c7562i, "prefix");
        return mo26067m(0, c7562i, 0, c7562i.mo26073s());
    }

    public String toString() {
        String m30324v;
        String m30324v2;
        String m30324v3;
        StringBuilder sb;
        C7562i c7562i;
        byte[] m30435e;
        boolean z = true;
        if (mo26057e().length == 0) {
            return "[size=0]";
        }
        int m32045c = C7554b.m32045c(mo26057e(), 64);
        if (m32045c != -1) {
            String mo26077v = mo26077v();
            Objects.requireNonNull(mo26077v, "null cannot be cast to non-null type java.lang.String");
            String substring = mo26077v.substring(0, m32045c);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            m30324v = C7095p.m30324v(substring, "\\", "\\\\", false, 4, null);
            m30324v2 = C7095p.m30324v(m30324v, "\n", "\\n", false, 4, null);
            m30324v3 = C7095p.m30324v(m30324v2, "\r", "\\r", false, 4, null);
            if (m32045c < mo26077v.length()) {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(mo26057e().length);
                sb.append(" text=");
                sb.append(m30324v3);
                sb.append("…]");
            } else {
                sb = new StringBuilder();
                sb.append("[text=");
                sb.append(m30324v3);
                sb.append(']');
            }
        } else if (mo26057e().length <= 64) {
            sb = new StringBuilder();
            sb.append("[hex=");
            sb.append(mo26063i());
            sb.append(']');
        } else {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(mo26057e().length);
            sb.append(" hex=");
            if (64 > mo26057e().length) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("endIndex > length(" + mo26057e().length + ')').toString());
            }
            if (64 == mo26057e().length) {
                c7562i = this;
            } else {
                m30435e = C7136g.m30435e(mo26057e(), 0, 64);
                c7562i = new C7562i(m30435e);
            }
            sb.append(c7562i.mo26063i());
            sb.append("…]");
        }
        return sb.toString();
    }

    /* renamed from: u */
    public C7562i mo26076u() {
        byte b;
        for (int i = 0; i < mo26057e().length; i++) {
            byte b2 = mo26057e()[i];
            byte b3 = (byte) 65;
            if (b2 >= b3 && b2 <= (b = (byte) 90)) {
                byte[] mo26057e = mo26057e();
                byte[] copyOf = Arrays.copyOf(mo26057e, mo26057e.length);
                C7234l.m30616d(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b4 = copyOf[i2];
                    if (b4 >= b3 && b4 <= b) {
                        copyOf[i2] = (byte) (b4 + 32);
                    }
                }
                return new C7562i(copyOf);
            }
        }
        return this;
    }

    /* renamed from: v */
    public String mo26077v() {
        String mo26061h = mo26061h();
        if (mo26061h == null) {
            String m31992b = C7542b.m31992b(mo26064j());
            mo26070p(m31992b);
            return m31992b;
        }
        return mo26061h;
    }

    /* renamed from: w */
    public void mo26078w(C7557f c7557f, int i, int i2) {
        C7234l.m30617e(c7557f, "buffer");
        C7554b.m32046d(this, c7557f, i, i2);
    }
}
