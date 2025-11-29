package p063c.p120j.p121a.p122a.p144k2.p149m;

import com.arialyy.aria.util.CommonUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2144h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.k2.m.h */
/* loaded from: classes.dex */
public final class C2174h extends AbstractC2144h {

    /* renamed from: a */
    public static final AbstractC2175a f9308a = C2161a.f9284a;

    /* renamed from: b */
    private final AbstractC2175a f9309b;

    /* renamed from: c.j.a.a.k2.m.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2175a {
        /* renamed from: a */
        boolean mo19576a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: c.j.a.a.k2.m.h$b */
    /* loaded from: classes.dex */
    public static final class C2176b {

        /* renamed from: a */
        private final int f9310a;

        /* renamed from: b */
        private final boolean f9311b;

        /* renamed from: c */
        private final int f9312c;

        public C2176b(int i, boolean z, int i2) {
            this.f9310a = i;
            this.f9311b = z;
            this.f9312c = i2;
        }
    }

    public C2174h() {
        this(null);
    }

    public C2174h(AbstractC2175a abstractC2175a) {
        this.f9309b = abstractC2175a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if ((r10 & 1) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0086, code lost:
        if ((r10 & 128) != 0) goto L33;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m19601A(C2461b0 c2461b0, int i, int i2, boolean z) {
        int m18625G;
        long m18625G2;
        int i3;
        int i4;
        int m18610e = c2461b0.m18610e();
        while (true) {
            try {
                boolean z2 = true;
                if (c2461b0.m18614a() < i2) {
                    return true;
                }
                if (i >= 3) {
                    m18625G = c2461b0.m18601n();
                    m18625G2 = c2461b0.m18626F();
                    i3 = c2461b0.m18622J();
                } else {
                    m18625G = c2461b0.m18625G();
                    m18625G2 = c2461b0.m18625G();
                    i3 = 0;
                }
                if (m18625G == 0 && m18625G2 == 0 && i3 == 0) {
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & m18625G2) != 0) {
                        return false;
                    }
                    m18625G2 = (((m18625G2 >> 24) & 255) << 21) | (m18625G2 & 255) | (((m18625G2 >> 8) & 255) << 7) | (((m18625G2 >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i4 = (i3 & 64) != 0 ? 1 : 0;
                } else {
                    if (i == 3) {
                        i4 = (i3 & 32) != 0 ? 1 : 0;
                    } else {
                        i4 = 0;
                    }
                    z2 = false;
                    if (z2) {
                        i4 += 4;
                    }
                    if (m18625G2 < i4) {
                        return false;
                    }
                    if (c2461b0.m18614a() < m18625G2) {
                        return false;
                    }
                    c2461b0.m18615Q((int) m18625G2);
                }
            } finally {
                c2461b0.m18616P(m18610e);
            }
        }
    }

    /* renamed from: c */
    private static byte[] m19600c(byte[] bArr, int i, int i2) {
        return i2 <= i ? C2500p0.f10505f : Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: e */
    private static C2162b m19598e(C2461b0 c2461b0, int i, int i2) {
        int m19579x;
        String str;
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c2461b0.m18605j(bArr, 0, i3);
        if (i2 == 2) {
            String valueOf = String.valueOf(C2500p0.m18421U0(new String(bArr, 0, 3, CommonUtil.SERVER_CHARSET)));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            m19579x = 2;
        } else {
            m19579x = m19579x(bArr, 0);
            String m18421U0 = C2500p0.m18421U0(new String(bArr, 0, m19579x, CommonUtil.SERVER_CHARSET));
            if (m18421U0.indexOf(47) == -1) {
                if (m18421U0.length() != 0) {
                    str = "image/".concat(m18421U0);
                } else {
                    m18421U0 = new String("image/");
                }
            }
            str = m18421U0;
        }
        int i4 = m19579x + 2;
        int m19580w = m19580w(bArr, i4, m18628D);
        return new C2162b(str, new String(bArr, i4, m19580w - i4, m19582u), bArr[m19579x + 1] & 255, m19600c(bArr, m19580w + m19583t(m18628D), i3));
    }

    /* renamed from: f */
    private static C2164c m19597f(C2461b0 c2461b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2461b0.m18605j(bArr, 0, i);
        return new C2164c(str, bArr);
    }

    /* renamed from: g */
    private static C2166d m19596g(C2461b0 c2461b0, int i, int i2, boolean z, int i3, AbstractC2175a abstractC2175a) {
        int m18610e = c2461b0.m18610e();
        int m19579x = m19579x(c2461b0.m18611d(), m18610e);
        String str = new String(c2461b0.m18611d(), m18610e, m19579x - m18610e, CommonUtil.SERVER_CHARSET);
        c2461b0.m18616P(m19579x + 1);
        int m18601n = c2461b0.m18601n();
        int m18601n2 = c2461b0.m18601n();
        long m18626F = c2461b0.m18626F();
        long j = m18626F == 4294967295L ? -1L : m18626F;
        long m18626F2 = c2461b0.m18626F();
        long j2 = m18626F2 == 4294967295L ? -1L : m18626F2;
        ArrayList arrayList = new ArrayList();
        int i4 = m18610e + i;
        while (c2461b0.m18610e() < i4) {
            AbstractC2177i m19593j = m19593j(i2, c2461b0, z, i3, abstractC2175a);
            if (m19593j != null) {
                arrayList.add(m19593j);
            }
        }
        return new C2166d(str, m18601n, m18601n2, j, j2, (AbstractC2177i[]) arrayList.toArray(new AbstractC2177i[0]));
    }

    /* renamed from: h */
    private static C2168e m19595h(C2461b0 c2461b0, int i, int i2, boolean z, int i3, AbstractC2175a abstractC2175a) {
        int m18610e = c2461b0.m18610e();
        int m19579x = m19579x(c2461b0.m18611d(), m18610e);
        String str = new String(c2461b0.m18611d(), m18610e, m19579x - m18610e, CommonUtil.SERVER_CHARSET);
        c2461b0.m18616P(m19579x + 1);
        int m18628D = c2461b0.m18628D();
        boolean z2 = (m18628D & 2) != 0;
        boolean z3 = (m18628D & 1) != 0;
        int m18628D2 = c2461b0.m18628D();
        String[] strArr = new String[m18628D2];
        for (int i4 = 0; i4 < m18628D2; i4++) {
            int m18610e2 = c2461b0.m18610e();
            int m19579x2 = m19579x(c2461b0.m18611d(), m18610e2);
            strArr[i4] = new String(c2461b0.m18611d(), m18610e2, m19579x2 - m18610e2, CommonUtil.SERVER_CHARSET);
            c2461b0.m18616P(m19579x2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = m18610e + i;
        while (c2461b0.m18610e() < i5) {
            AbstractC2177i m19593j = m19593j(i2, c2461b0, z, i3, abstractC2175a);
            if (m19593j != null) {
                arrayList.add(m19593j);
            }
        }
        return new C2168e(str, z2, z3, strArr, (AbstractC2177i[]) arrayList.toArray(new AbstractC2177i[0]));
    }

    /* renamed from: i */
    private static C2170f m19594i(C2461b0 c2461b0, int i) {
        if (i < 4) {
            return null;
        }
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        byte[] bArr = new byte[3];
        c2461b0.m18605j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c2461b0.m18605j(bArr2, 0, i2);
        int m19580w = m19580w(bArr2, 0, m18628D);
        String str2 = new String(bArr2, 0, m19580w, m19582u);
        int m19583t = m19580w + m19583t(m18628D);
        return new C2170f(str, str2, m19588o(bArr2, m19583t, m19580w(bArr2, m19583t, m18628D), m19582u));
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0190, code lost:
        if (r13 == 67) goto L98;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AbstractC2177i m19593j(int i, C2461b0 c2461b0, boolean z, int i2, AbstractC2175a abstractC2175a) {
        int m18624H;
        String str;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC2177i m19594i;
        int m18628D = c2461b0.m18628D();
        int m18628D2 = c2461b0.m18628D();
        int m18628D3 = c2461b0.m18628D();
        int m18628D4 = i >= 3 ? c2461b0.m18628D() : 0;
        if (i == 4) {
            m18624H = c2461b0.m18624H();
            if (!z) {
                m18624H = (((m18624H >> 24) & 255) << 21) | (m18624H & 255) | (((m18624H >> 8) & 255) << 7) | (((m18624H >> 16) & 255) << 14);
            }
        } else {
            m18624H = i == 3 ? c2461b0.m18624H() : c2461b0.m18625G();
        }
        int i5 = m18624H;
        int m18622J = i >= 3 ? c2461b0.m18622J() : 0;
        if (m18628D == 0 && m18628D2 == 0 && m18628D3 == 0 && m18628D4 == 0 && i5 == 0 && m18622J == 0) {
            c2461b0.m18616P(c2461b0.m18609f());
            return null;
        }
        int m18610e = c2461b0.m18610e() + i5;
        if (m18610e > c2461b0.m18609f()) {
            C2509u.m18303h("Id3Decoder", "Frame size exceeds remaining tag data");
            c2461b0.m18616P(c2461b0.m18609f());
            return null;
        }
        if (abstractC2175a != null) {
            str = "Id3Decoder";
            i3 = m18610e;
            i4 = m18622J;
            if (!abstractC2175a.mo19576a(i, m18628D, m18628D2, m18628D3, m18628D4)) {
                c2461b0.m18616P(i3);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i3 = m18610e;
            i4 = m18622J;
        }
        if (i == 3) {
            int i6 = i4;
            z3 = (i6 & 128) != 0;
            z4 = (i6 & 64) != 0;
            z2 = (i6 & 32) != 0;
            z6 = z3;
            z5 = false;
        } else {
            int i7 = i4;
            if (i == 4) {
                boolean z7 = (i7 & 64) != 0;
                boolean z8 = (i7 & 8) != 0;
                boolean z9 = (i7 & 4) != 0;
                z5 = (i7 & 2) != 0;
                boolean z10 = (i7 & 1) != 0;
                z2 = z7;
                z3 = z10;
                z6 = z8;
                z4 = z9;
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        }
        if (z6 || z4) {
            C2509u.m18303h(str, "Skipping unsupported compressed or encrypted frame");
            c2461b0.m18616P(i3);
            return null;
        }
        if (z2) {
            i5--;
            c2461b0.m18615Q(1);
        }
        if (z3) {
            i5 -= 4;
            c2461b0.m18615Q(4);
        }
        if (z5) {
            i5 = m19577z(c2461b0, i5);
        }
        try {
            try {
                if (m18628D == 84 && m18628D2 == 88 && m18628D3 == 88 && (i == 2 || m18628D4 == 88)) {
                    m19594i = m19586q(c2461b0, i5);
                } else if (m18628D == 84) {
                    m19594i = m19587p(c2461b0, i5, m19581v(i, m18628D, m18628D2, m18628D3, m18628D4));
                } else if (m18628D == 87 && m18628D2 == 88 && m18628D3 == 88 && (i == 2 || m18628D4 == 88)) {
                    m19594i = m19584s(c2461b0, i5);
                } else if (m18628D == 87) {
                    m19594i = m19585r(c2461b0, i5, m19581v(i, m18628D, m18628D2, m18628D3, m18628D4));
                } else if (m18628D == 80 && m18628D2 == 82 && m18628D3 == 73 && m18628D4 == 86) {
                    m19594i = m19589n(c2461b0, i5);
                } else if (m18628D == 71 && m18628D2 == 69 && m18628D3 == 79 && (m18628D4 == 66 || i == 2)) {
                    m19594i = m19592k(c2461b0, i5);
                } else if (i == 2) {
                    if (m18628D == 80 && m18628D2 == 73 && m18628D3 == 67) {
                        m19594i = m19598e(c2461b0, i5, i);
                    }
                    m19594i = (m18628D != 67 && m18628D2 == 79 && m18628D3 == 77 && (m18628D4 == 77 || i == 2)) ? m19594i(c2461b0, i5) : (m18628D != 67 && m18628D2 == 72 && m18628D3 == 65 && m18628D4 == 80) ? m19596g(c2461b0, i5, i, z, i2, abstractC2175a) : (m18628D != 67 && m18628D2 == 84 && m18628D3 == 79 && m18628D4 == 67) ? m19595h(c2461b0, i5, i, z, i2, abstractC2175a) : (m18628D != 77 && m18628D2 == 76 && m18628D3 == 76 && m18628D4 == 84) ? m19590m(c2461b0, i5) : m19597f(c2461b0, i5, m19581v(i, m18628D, m18628D2, m18628D3, m18628D4));
                } else {
                    if (m18628D == 65) {
                        if (m18628D2 == 80) {
                            if (m18628D3 == 73) {
                            }
                        }
                    }
                    if (m18628D != 67) {
                    }
                }
                if (m19594i == null) {
                    String m19581v = m19581v(i, m18628D, m18628D2, m18628D3, m18628D4);
                    StringBuilder sb = new StringBuilder(String.valueOf(m19581v).length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(m19581v);
                    sb.append(", frameSize=");
                    sb.append(i5);
                    C2509u.m18303h(str, sb.toString());
                }
                c2461b0.m18616P(i3);
                return m19594i;
            } catch (UnsupportedEncodingException unused) {
                C2509u.m18303h(str, "Unsupported character encoding");
                c2461b0.m18616P(i3);
                return null;
            }
        } catch (Throwable th) {
            c2461b0.m18616P(i3);
            throw th;
        }
    }

    /* renamed from: k */
    private static C2172g m19592k(C2461b0 c2461b0, int i) {
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2461b0.m18605j(bArr, 0, i2);
        int m19579x = m19579x(bArr, 0);
        String str = new String(bArr, 0, m19579x, CommonUtil.SERVER_CHARSET);
        int i3 = m19579x + 1;
        int m19580w = m19580w(bArr, i3, m18628D);
        String m19588o = m19588o(bArr, i3, m19580w, m19582u);
        int m19583t = m19580w + m19583t(m18628D);
        int m19580w2 = m19580w(bArr, m19583t, m18628D);
        return new C2172g(str, m19588o, m19588o(bArr, m19583t, m19580w2, m19582u), m19600c(bArr, m19580w2 + m19583t(m18628D), i2));
    }

    /* renamed from: l */
    private static C2176b m19591l(C2461b0 c2461b0) {
        String sb;
        if (c2461b0.m18614a() >= 10) {
            int m18625G = c2461b0.m18625G();
            boolean z = false;
            if (m18625G != 4801587) {
                String valueOf = String.valueOf(String.format("%06X", Integer.valueOf(m18625G)));
                C2509u.m18303h("Id3Decoder", valueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(valueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
                return null;
            }
            int m18628D = c2461b0.m18628D();
            c2461b0.m18615Q(1);
            int m18628D2 = c2461b0.m18628D();
            int m18629C = c2461b0.m18629C();
            if (m18628D == 2) {
                if ((m18628D2 & 64) != 0) {
                    sb = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                }
                if (m18628D < 4 && (m18628D2 & 128) != 0) {
                    z = true;
                }
                return new C2176b(m18628D, z, m18629C);
            }
            if (m18628D == 3) {
                if ((m18628D2 & 64) != 0) {
                    int m18601n = c2461b0.m18601n();
                    c2461b0.m18615Q(m18601n);
                    m18629C -= m18601n + 4;
                }
            } else if (m18628D == 4) {
                if ((m18628D2 & 64) != 0) {
                    int m18629C2 = c2461b0.m18629C();
                    c2461b0.m18615Q(m18629C2 - 4);
                    m18629C -= m18629C2;
                }
                if ((m18628D2 & 16) != 0) {
                    m18629C -= 10;
                }
            } else {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(m18628D);
                sb = sb2.toString();
            }
            if (m18628D < 4) {
                z = true;
            }
            return new C2176b(m18628D, z, m18629C);
        }
        sb = "Data too short to be an ID3 tag";
        C2509u.m18303h("Id3Decoder", sb);
        return null;
    }

    /* renamed from: m */
    private static C2180k m19590m(C2461b0 c2461b0, int i) {
        int m18622J = c2461b0.m18622J();
        int m18625G = c2461b0.m18625G();
        int m18625G2 = c2461b0.m18625G();
        int m18628D = c2461b0.m18628D();
        int m18628D2 = c2461b0.m18628D();
        C2459a0 c2459a0 = new C2459a0();
        c2459a0.m18638m(c2461b0);
        int i2 = ((i - 10) * 8) / (m18628D + m18628D2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int m18643h = c2459a0.m18643h(m18628D);
            int m18643h2 = c2459a0.m18643h(m18628D2);
            iArr[i3] = m18643h;
            iArr2[i3] = m18643h2;
        }
        return new C2180k(m18622J, m18625G, m18625G2, iArr, iArr2);
    }

    /* renamed from: n */
    private static C2182l m19589n(C2461b0 c2461b0, int i) {
        byte[] bArr = new byte[i];
        c2461b0.m18605j(bArr, 0, i);
        int m19579x = m19579x(bArr, 0);
        return new C2182l(new String(bArr, 0, m19579x, CommonUtil.SERVER_CHARSET), m19600c(bArr, m19579x + 1, i));
    }

    /* renamed from: o */
    private static String m19588o(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* renamed from: p */
    private static C2184m m19587p(C2461b0 c2461b0, int i, String str) {
        if (i < 1) {
            return null;
        }
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2461b0.m18605j(bArr, 0, i2);
        return new C2184m(str, null, new String(bArr, 0, m19580w(bArr, 0, m18628D), m19582u));
    }

    /* renamed from: q */
    private static C2184m m19586q(C2461b0 c2461b0, int i) {
        if (i < 1) {
            return null;
        }
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2461b0.m18605j(bArr, 0, i2);
        int m19580w = m19580w(bArr, 0, m18628D);
        String str = new String(bArr, 0, m19580w, m19582u);
        int m19583t = m19580w + m19583t(m18628D);
        return new C2184m("TXXX", str, m19588o(bArr, m19583t, m19580w(bArr, m19583t, m18628D), m19582u));
    }

    /* renamed from: r */
    private static C2186n m19585r(C2461b0 c2461b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2461b0.m18605j(bArr, 0, i);
        return new C2186n(str, null, new String(bArr, 0, m19579x(bArr, 0), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: s */
    private static C2186n m19584s(C2461b0 c2461b0, int i) {
        if (i < 1) {
            return null;
        }
        int m18628D = c2461b0.m18628D();
        String m19582u = m19582u(m18628D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2461b0.m18605j(bArr, 0, i2);
        int m19580w = m19580w(bArr, 0, m18628D);
        String str = new String(bArr, 0, m19580w, m19582u);
        int m19583t = m19580w + m19583t(m18628D);
        return new C2186n("WXXX", str, m19588o(bArr, m19583t, m19579x(bArr, m19583t), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: t */
    private static int m19583t(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: u */
    private static String m19582u(int i) {
        return i != 1 ? i != 2 ? i != 3 ? CommonUtil.SERVER_CHARSET : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: v */
    private static String m19581v(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: w */
    private static int m19580w(byte[] bArr, int i, int i2) {
        int m19579x = m19579x(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return m19579x;
        }
        while (m19579x < bArr.length - 1) {
            if (m19579x % 2 == 0 && bArr[m19579x + 1] == 0) {
                return m19579x;
            }
            m19579x = m19579x(bArr, m19579x + 1);
        }
        return bArr.length;
    }

    /* renamed from: x */
    private static int m19579x(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m19578y(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: z */
    private static int m19577z(C2461b0 c2461b0, int i) {
        byte[] m18611d = c2461b0.m18611d();
        int m18610e = c2461b0.m18610e();
        int i2 = m18610e;
        while (true) {
            int i3 = i2 + 1;
            if (i3 < m18610e + i) {
                if ((m18611d[i2] & 255) == 255 && m18611d[i3] == 0) {
                    System.arraycopy(m18611d, i2 + 2, m18611d, i3, (i - (i2 - m18610e)) - 2);
                    i--;
                }
                i2 = i3;
            } else {
                return i;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2144h
    /* renamed from: b */
    protected C2134a mo19547b(C2141e c2141e, ByteBuffer byteBuffer) {
        return m19599d(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: d */
    public C2134a m19599d(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        C2461b0 c2461b0 = new C2461b0(bArr, i);
        C2176b m19591l = m19591l(c2461b0);
        if (m19591l == null) {
            return null;
        }
        int m18610e = c2461b0.m18610e();
        int i2 = m19591l.f9310a == 2 ? 6 : 10;
        int i3 = m19591l.f9312c;
        if (m19591l.f9311b) {
            i3 = m19577z(c2461b0, m19591l.f9312c);
        }
        c2461b0.m18617O(m18610e + i3);
        boolean z = false;
        if (!m19601A(c2461b0, m19591l.f9310a, i2, false)) {
            if (m19591l.f9310a != 4 || !m19601A(c2461b0, 4, i2, true)) {
                int i4 = m19591l.f9310a;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i4);
                C2509u.m18303h("Id3Decoder", sb.toString());
                return null;
            }
            z = true;
        }
        while (c2461b0.m18614a() >= i2) {
            AbstractC2177i m19593j = m19593j(m19591l.f9310a, c2461b0, z, i2, this.f9309b);
            if (m19593j != null) {
                arrayList.add(m19593j);
            }
        }
        return new C2134a(arrayList);
    }
}
