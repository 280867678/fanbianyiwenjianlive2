package p063c.p118i.p119a.p120a.p142k2.p147m;

import com.arialyy.aria.util.CommonUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2120h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.k2.m.h */
/* loaded from: classes.dex */
public final class C2150h extends AbstractC2120h {

    /* renamed from: a */
    public static final AbstractC2151a f9280a = C2137a.f9256a;

    /* renamed from: b */
    private final AbstractC2151a f9281b;

    /* renamed from: c.i.a.a.k2.m.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2151a {
        /* renamed from: a */
        boolean mo18569a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: c.i.a.a.k2.m.h$b */
    /* loaded from: classes.dex */
    public static final class C2152b {

        /* renamed from: a */
        private final int f9282a;

        /* renamed from: b */
        private final boolean f9283b;

        /* renamed from: c */
        private final int f9284c;

        public C2152b(int i, boolean z, int i2) {
            this.f9282a = i;
            this.f9283b = z;
            this.f9284c = i2;
        }
    }

    public C2150h() {
        this(null);
    }

    public C2150h(AbstractC2151a abstractC2151a) {
        this.f9281b = abstractC2151a;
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
    private static boolean m18594A(C2437b0 c2437b0, int i, int i2, boolean z) {
        int m17618G;
        long m17618G2;
        int i3;
        int i4;
        int m17603e = c2437b0.m17603e();
        while (true) {
            try {
                boolean z2 = true;
                if (c2437b0.m17607a() < i2) {
                    return true;
                }
                if (i >= 3) {
                    m17618G = c2437b0.m17594n();
                    m17618G2 = c2437b0.m17619F();
                    i3 = c2437b0.m17615J();
                } else {
                    m17618G = c2437b0.m17618G();
                    m17618G2 = c2437b0.m17618G();
                    i3 = 0;
                }
                if (m17618G == 0 && m17618G2 == 0 && i3 == 0) {
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & m17618G2) != 0) {
                        return false;
                    }
                    m17618G2 = (((m17618G2 >> 24) & 255) << 21) | (m17618G2 & 255) | (((m17618G2 >> 8) & 255) << 7) | (((m17618G2 >> 16) & 255) << 14);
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
                    if (m17618G2 < i4) {
                        return false;
                    }
                    if (c2437b0.m17607a() < m17618G2) {
                        return false;
                    }
                    c2437b0.m17608Q((int) m17618G2);
                }
            } finally {
                c2437b0.m17609P(m17603e);
            }
        }
    }

    /* renamed from: c */
    private static byte[] m18593c(byte[] bArr, int i, int i2) {
        return i2 <= i ? C2476p0.f10477f : Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: e */
    private static C2138b m18591e(C2437b0 c2437b0, int i, int i2) {
        int m18572x;
        String str;
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c2437b0.m17598j(bArr, 0, i3);
        if (i2 == 2) {
            String valueOf = String.valueOf(C2476p0.m17414U0(new String(bArr, 0, 3, CommonUtil.SERVER_CHARSET)));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            m18572x = 2;
        } else {
            m18572x = m18572x(bArr, 0);
            String m17414U0 = C2476p0.m17414U0(new String(bArr, 0, m18572x, CommonUtil.SERVER_CHARSET));
            if (m17414U0.indexOf(47) == -1) {
                if (m17414U0.length() != 0) {
                    str = "image/".concat(m17414U0);
                } else {
                    m17414U0 = new String("image/");
                }
            }
            str = m17414U0;
        }
        int i4 = m18572x + 2;
        int m18573w = m18573w(bArr, i4, m17621D);
        return new C2138b(str, new String(bArr, i4, m18573w - i4, m18575u), bArr[m18572x + 1] & 255, m18593c(bArr, m18573w + m18576t(m17621D), i3));
    }

    /* renamed from: f */
    private static C2140c m18590f(C2437b0 c2437b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2437b0.m17598j(bArr, 0, i);
        return new C2140c(str, bArr);
    }

    /* renamed from: g */
    private static C2142d m18589g(C2437b0 c2437b0, int i, int i2, boolean z, int i3, AbstractC2151a abstractC2151a) {
        int m17603e = c2437b0.m17603e();
        int m18572x = m18572x(c2437b0.m17604d(), m17603e);
        String str = new String(c2437b0.m17604d(), m17603e, m18572x - m17603e, CommonUtil.SERVER_CHARSET);
        c2437b0.m17609P(m18572x + 1);
        int m17594n = c2437b0.m17594n();
        int m17594n2 = c2437b0.m17594n();
        long m17619F = c2437b0.m17619F();
        long j = m17619F == 4294967295L ? -1L : m17619F;
        long m17619F2 = c2437b0.m17619F();
        long j2 = m17619F2 == 4294967295L ? -1L : m17619F2;
        ArrayList arrayList = new ArrayList();
        int i4 = m17603e + i;
        while (c2437b0.m17603e() < i4) {
            AbstractC2153i m18586j = m18586j(i2, c2437b0, z, i3, abstractC2151a);
            if (m18586j != null) {
                arrayList.add(m18586j);
            }
        }
        return new C2142d(str, m17594n, m17594n2, j, j2, (AbstractC2153i[]) arrayList.toArray(new AbstractC2153i[0]));
    }

    /* renamed from: h */
    private static C2144e m18588h(C2437b0 c2437b0, int i, int i2, boolean z, int i3, AbstractC2151a abstractC2151a) {
        int m17603e = c2437b0.m17603e();
        int m18572x = m18572x(c2437b0.m17604d(), m17603e);
        String str = new String(c2437b0.m17604d(), m17603e, m18572x - m17603e, CommonUtil.SERVER_CHARSET);
        c2437b0.m17609P(m18572x + 1);
        int m17621D = c2437b0.m17621D();
        boolean z2 = (m17621D & 2) != 0;
        boolean z3 = (m17621D & 1) != 0;
        int m17621D2 = c2437b0.m17621D();
        String[] strArr = new String[m17621D2];
        for (int i4 = 0; i4 < m17621D2; i4++) {
            int m17603e2 = c2437b0.m17603e();
            int m18572x2 = m18572x(c2437b0.m17604d(), m17603e2);
            strArr[i4] = new String(c2437b0.m17604d(), m17603e2, m18572x2 - m17603e2, CommonUtil.SERVER_CHARSET);
            c2437b0.m17609P(m18572x2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = m17603e + i;
        while (c2437b0.m17603e() < i5) {
            AbstractC2153i m18586j = m18586j(i2, c2437b0, z, i3, abstractC2151a);
            if (m18586j != null) {
                arrayList.add(m18586j);
            }
        }
        return new C2144e(str, z2, z3, strArr, (AbstractC2153i[]) arrayList.toArray(new AbstractC2153i[0]));
    }

    /* renamed from: i */
    private static C2146f m18587i(C2437b0 c2437b0, int i) {
        if (i < 4) {
            return null;
        }
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        byte[] bArr = new byte[3];
        c2437b0.m17598j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c2437b0.m17598j(bArr2, 0, i2);
        int m18573w = m18573w(bArr2, 0, m17621D);
        String str2 = new String(bArr2, 0, m18573w, m18575u);
        int m18576t = m18573w + m18576t(m17621D);
        return new C2146f(str, str2, m18581o(bArr2, m18576t, m18573w(bArr2, m18576t, m17621D), m18575u));
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0190, code lost:
        if (r13 == 67) goto L98;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AbstractC2153i m18586j(int i, C2437b0 c2437b0, boolean z, int i2, AbstractC2151a abstractC2151a) {
        int m17617H;
        String str;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC2153i m18587i;
        int m17621D = c2437b0.m17621D();
        int m17621D2 = c2437b0.m17621D();
        int m17621D3 = c2437b0.m17621D();
        int m17621D4 = i >= 3 ? c2437b0.m17621D() : 0;
        if (i == 4) {
            m17617H = c2437b0.m17617H();
            if (!z) {
                m17617H = (((m17617H >> 24) & 255) << 21) | (m17617H & 255) | (((m17617H >> 8) & 255) << 7) | (((m17617H >> 16) & 255) << 14);
            }
        } else {
            m17617H = i == 3 ? c2437b0.m17617H() : c2437b0.m17618G();
        }
        int i5 = m17617H;
        int m17615J = i >= 3 ? c2437b0.m17615J() : 0;
        if (m17621D == 0 && m17621D2 == 0 && m17621D3 == 0 && m17621D4 == 0 && i5 == 0 && m17615J == 0) {
            c2437b0.m17609P(c2437b0.m17602f());
            return null;
        }
        int m17603e = c2437b0.m17603e() + i5;
        if (m17603e > c2437b0.m17602f()) {
            C2485u.m17296h("Id3Decoder", "Frame size exceeds remaining tag data");
            c2437b0.m17609P(c2437b0.m17602f());
            return null;
        }
        if (abstractC2151a != null) {
            str = "Id3Decoder";
            i3 = m17603e;
            i4 = m17615J;
            if (!abstractC2151a.mo18569a(i, m17621D, m17621D2, m17621D3, m17621D4)) {
                c2437b0.m17609P(i3);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i3 = m17603e;
            i4 = m17615J;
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
            C2485u.m17296h(str, "Skipping unsupported compressed or encrypted frame");
            c2437b0.m17609P(i3);
            return null;
        }
        if (z2) {
            i5--;
            c2437b0.m17608Q(1);
        }
        if (z3) {
            i5 -= 4;
            c2437b0.m17608Q(4);
        }
        if (z5) {
            i5 = m18570z(c2437b0, i5);
        }
        try {
            try {
                if (m17621D == 84 && m17621D2 == 88 && m17621D3 == 88 && (i == 2 || m17621D4 == 88)) {
                    m18587i = m18579q(c2437b0, i5);
                } else if (m17621D == 84) {
                    m18587i = m18580p(c2437b0, i5, m18574v(i, m17621D, m17621D2, m17621D3, m17621D4));
                } else if (m17621D == 87 && m17621D2 == 88 && m17621D3 == 88 && (i == 2 || m17621D4 == 88)) {
                    m18587i = m18577s(c2437b0, i5);
                } else if (m17621D == 87) {
                    m18587i = m18578r(c2437b0, i5, m18574v(i, m17621D, m17621D2, m17621D3, m17621D4));
                } else if (m17621D == 80 && m17621D2 == 82 && m17621D3 == 73 && m17621D4 == 86) {
                    m18587i = m18582n(c2437b0, i5);
                } else if (m17621D == 71 && m17621D2 == 69 && m17621D3 == 79 && (m17621D4 == 66 || i == 2)) {
                    m18587i = m18585k(c2437b0, i5);
                } else if (i == 2) {
                    if (m17621D == 80 && m17621D2 == 73 && m17621D3 == 67) {
                        m18587i = m18591e(c2437b0, i5, i);
                    }
                    m18587i = (m17621D != 67 && m17621D2 == 79 && m17621D3 == 77 && (m17621D4 == 77 || i == 2)) ? m18587i(c2437b0, i5) : (m17621D != 67 && m17621D2 == 72 && m17621D3 == 65 && m17621D4 == 80) ? m18589g(c2437b0, i5, i, z, i2, abstractC2151a) : (m17621D != 67 && m17621D2 == 84 && m17621D3 == 79 && m17621D4 == 67) ? m18588h(c2437b0, i5, i, z, i2, abstractC2151a) : (m17621D != 77 && m17621D2 == 76 && m17621D3 == 76 && m17621D4 == 84) ? m18583m(c2437b0, i5) : m18590f(c2437b0, i5, m18574v(i, m17621D, m17621D2, m17621D3, m17621D4));
                } else {
                    if (m17621D == 65) {
                        if (m17621D2 == 80) {
                            if (m17621D3 == 73) {
                            }
                        }
                    }
                    if (m17621D != 67) {
                    }
                }
                if (m18587i == null) {
                    String m18574v = m18574v(i, m17621D, m17621D2, m17621D3, m17621D4);
                    StringBuilder sb = new StringBuilder(String.valueOf(m18574v).length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(m18574v);
                    sb.append(", frameSize=");
                    sb.append(i5);
                    C2485u.m17296h(str, sb.toString());
                }
                c2437b0.m17609P(i3);
                return m18587i;
            } catch (UnsupportedEncodingException unused) {
                C2485u.m17296h(str, "Unsupported character encoding");
                c2437b0.m17609P(i3);
                return null;
            }
        } catch (Throwable th) {
            c2437b0.m17609P(i3);
            throw th;
        }
    }

    /* renamed from: k */
    private static C2148g m18585k(C2437b0 c2437b0, int i) {
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2437b0.m17598j(bArr, 0, i2);
        int m18572x = m18572x(bArr, 0);
        String str = new String(bArr, 0, m18572x, CommonUtil.SERVER_CHARSET);
        int i3 = m18572x + 1;
        int m18573w = m18573w(bArr, i3, m17621D);
        String m18581o = m18581o(bArr, i3, m18573w, m18575u);
        int m18576t = m18573w + m18576t(m17621D);
        int m18573w2 = m18573w(bArr, m18576t, m17621D);
        return new C2148g(str, m18581o, m18581o(bArr, m18576t, m18573w2, m18575u), m18593c(bArr, m18573w2 + m18576t(m17621D), i2));
    }

    /* renamed from: l */
    private static C2152b m18584l(C2437b0 c2437b0) {
        String sb;
        if (c2437b0.m17607a() >= 10) {
            int m17618G = c2437b0.m17618G();
            boolean z = false;
            if (m17618G != 4801587) {
                String valueOf = String.valueOf(String.format("%06X", Integer.valueOf(m17618G)));
                C2485u.m17296h("Id3Decoder", valueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(valueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
                return null;
            }
            int m17621D = c2437b0.m17621D();
            c2437b0.m17608Q(1);
            int m17621D2 = c2437b0.m17621D();
            int m17622C = c2437b0.m17622C();
            if (m17621D == 2) {
                if ((m17621D2 & 64) != 0) {
                    sb = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                }
                if (m17621D < 4 && (m17621D2 & 128) != 0) {
                    z = true;
                }
                return new C2152b(m17621D, z, m17622C);
            }
            if (m17621D == 3) {
                if ((m17621D2 & 64) != 0) {
                    int m17594n = c2437b0.m17594n();
                    c2437b0.m17608Q(m17594n);
                    m17622C -= m17594n + 4;
                }
            } else if (m17621D == 4) {
                if ((m17621D2 & 64) != 0) {
                    int m17622C2 = c2437b0.m17622C();
                    c2437b0.m17608Q(m17622C2 - 4);
                    m17622C -= m17622C2;
                }
                if ((m17621D2 & 16) != 0) {
                    m17622C -= 10;
                }
            } else {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(m17621D);
                sb = sb2.toString();
            }
            if (m17621D < 4) {
                z = true;
            }
            return new C2152b(m17621D, z, m17622C);
        }
        sb = "Data too short to be an ID3 tag";
        C2485u.m17296h("Id3Decoder", sb);
        return null;
    }

    /* renamed from: m */
    private static C2156k m18583m(C2437b0 c2437b0, int i) {
        int m17615J = c2437b0.m17615J();
        int m17618G = c2437b0.m17618G();
        int m17618G2 = c2437b0.m17618G();
        int m17621D = c2437b0.m17621D();
        int m17621D2 = c2437b0.m17621D();
        C2435a0 c2435a0 = new C2435a0();
        c2435a0.m17631m(c2437b0);
        int i2 = ((i - 10) * 8) / (m17621D + m17621D2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int m17636h = c2435a0.m17636h(m17621D);
            int m17636h2 = c2435a0.m17636h(m17621D2);
            iArr[i3] = m17636h;
            iArr2[i3] = m17636h2;
        }
        return new C2156k(m17615J, m17618G, m17618G2, iArr, iArr2);
    }

    /* renamed from: n */
    private static C2158l m18582n(C2437b0 c2437b0, int i) {
        byte[] bArr = new byte[i];
        c2437b0.m17598j(bArr, 0, i);
        int m18572x = m18572x(bArr, 0);
        return new C2158l(new String(bArr, 0, m18572x, CommonUtil.SERVER_CHARSET), m18593c(bArr, m18572x + 1, i));
    }

    /* renamed from: o */
    private static String m18581o(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* renamed from: p */
    private static C2160m m18580p(C2437b0 c2437b0, int i, String str) {
        if (i < 1) {
            return null;
        }
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2437b0.m17598j(bArr, 0, i2);
        return new C2160m(str, null, new String(bArr, 0, m18573w(bArr, 0, m17621D), m18575u));
    }

    /* renamed from: q */
    private static C2160m m18579q(C2437b0 c2437b0, int i) {
        if (i < 1) {
            return null;
        }
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2437b0.m17598j(bArr, 0, i2);
        int m18573w = m18573w(bArr, 0, m17621D);
        String str = new String(bArr, 0, m18573w, m18575u);
        int m18576t = m18573w + m18576t(m17621D);
        return new C2160m("TXXX", str, m18581o(bArr, m18576t, m18573w(bArr, m18576t, m17621D), m18575u));
    }

    /* renamed from: r */
    private static C2162n m18578r(C2437b0 c2437b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2437b0.m17598j(bArr, 0, i);
        return new C2162n(str, null, new String(bArr, 0, m18572x(bArr, 0), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: s */
    private static C2162n m18577s(C2437b0 c2437b0, int i) {
        if (i < 1) {
            return null;
        }
        int m17621D = c2437b0.m17621D();
        String m18575u = m18575u(m17621D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2437b0.m17598j(bArr, 0, i2);
        int m18573w = m18573w(bArr, 0, m17621D);
        String str = new String(bArr, 0, m18573w, m18575u);
        int m18576t = m18573w + m18576t(m17621D);
        return new C2162n("WXXX", str, m18581o(bArr, m18576t, m18572x(bArr, m18576t), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: t */
    private static int m18576t(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: u */
    private static String m18575u(int i) {
        return i != 1 ? i != 2 ? i != 3 ? CommonUtil.SERVER_CHARSET : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: v */
    private static String m18574v(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: w */
    private static int m18573w(byte[] bArr, int i, int i2) {
        int m18572x = m18572x(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return m18572x;
        }
        while (m18572x < bArr.length - 1) {
            if (m18572x % 2 == 0 && bArr[m18572x + 1] == 0) {
                return m18572x;
            }
            m18572x = m18572x(bArr, m18572x + 1);
        }
        return bArr.length;
    }

    /* renamed from: x */
    private static int m18572x(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m18571y(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: z */
    private static int m18570z(C2437b0 c2437b0, int i) {
        byte[] m17604d = c2437b0.m17604d();
        int m17603e = c2437b0.m17603e();
        int i2 = m17603e;
        while (true) {
            int i3 = i2 + 1;
            if (i3 < m17603e + i) {
                if ((m17604d[i2] & 255) == 255 && m17604d[i3] == 0) {
                    System.arraycopy(m17604d, i2 + 2, m17604d, i3, (i - (i2 - m17603e)) - 2);
                    i--;
                }
                i2 = i3;
            } else {
                return i;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2120h
    /* renamed from: b */
    protected C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer) {
        return m18592d(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: d */
    public C2110a m18592d(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        C2437b0 c2437b0 = new C2437b0(bArr, i);
        C2152b m18584l = m18584l(c2437b0);
        if (m18584l == null) {
            return null;
        }
        int m17603e = c2437b0.m17603e();
        int i2 = m18584l.f9282a == 2 ? 6 : 10;
        int i3 = m18584l.f9284c;
        if (m18584l.f9283b) {
            i3 = m18570z(c2437b0, m18584l.f9284c);
        }
        c2437b0.m17610O(m17603e + i3);
        boolean z = false;
        if (!m18594A(c2437b0, m18584l.f9282a, i2, false)) {
            if (m18584l.f9282a != 4 || !m18594A(c2437b0, 4, i2, true)) {
                int i4 = m18584l.f9282a;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i4);
                C2485u.m17296h("Id3Decoder", sb.toString());
                return null;
            }
            z = true;
        }
        while (c2437b0.m17607a() >= i2) {
            AbstractC2153i m18586j = m18586j(m18584l.f9282a, c2437b0, z, i2, this.f9281b);
            if (m18586j != null) {
                arrayList.add(m18586j);
            }
        }
        return new C2110a(arrayList);
    }
}
