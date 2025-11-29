package p063c.p118i.p119a.p120a.p142k2.p147m;

import com.arialyy.aria.util.CommonUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2102h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.k2.m.h */
/* loaded from: classes.dex */
public final class C2132h extends AbstractC2102h {

    /* renamed from: a */
    public static final AbstractC2133a f9274a = C2119a.f9250a;

    /* renamed from: b */
    private final AbstractC2133a f9275b;

    /* renamed from: c.i.a.a.k2.m.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2133a {
        /* renamed from: a */
        boolean mo7698a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: c.i.a.a.k2.m.h$b */
    /* loaded from: classes.dex */
    public static final class C2134b {

        /* renamed from: a */
        private final int f9276a;

        /* renamed from: b */
        private final boolean f9277b;

        /* renamed from: c */
        private final int f9278c;

        public C2134b(int i, boolean z, int i2) {
            this.f9276a = i;
            this.f9277b = z;
            this.f9278c = i2;
        }
    }

    public C2132h() {
        this(null);
    }

    public C2132h(AbstractC2133a abstractC2133a) {
        this.f9275b = abstractC2133a;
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
    private static boolean m10269A(C2419b0 c2419b0, int i, int i2, boolean z) {
        int mo8856G;
        long mo8856G2;
        int i3;
        int i4;
        int mo8871e = c2419b0.mo8871e();
        while (true) {
            try {
                boolean z2 = true;
                if (c2419b0.mo8867a() < i2) {
                    return true;
                }
                if (i >= 3) {
                    mo8856G = c2419b0.mo8880n();
                    mo8856G2 = c2419b0.mo8855F();
                    i3 = c2419b0.mo8859J();
                } else {
                    mo8856G = c2419b0.mo8856G();
                    mo8856G2 = c2419b0.mo8856G();
                    i3 = 0;
                }
                if (mo8856G == 0 && mo8856G2 == 0 && i3 == 0) {
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & mo8856G2) != 0) {
                        return false;
                    }
                    mo8856G2 = (((mo8856G2 >> 24) & 255) << 21) | (mo8856G2 & 255) | (((mo8856G2 >> 8) & 255) << 7) | (((mo8856G2 >> 16) & 255) << 14);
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
                    if (mo8856G2 < i4) {
                        return false;
                    }
                    if (c2419b0.mo8867a() < mo8856G2) {
                        return false;
                    }
                    c2419b0.mo8866Q((int) mo8856G2);
                }
            } finally {
                c2419b0.mo8865P(mo8871e);
            }
        }
    }

    /* renamed from: c */
    private static byte[] m10270c(byte[] bArr, int i, int i2) {
        return i2 <= i ? C2458p0.f10471f : Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: e */
    private static C2120b m10271e(C2419b0 c2419b0, int i, int i2) {
        int m10290x;
        String str;
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c2419b0.mo8876j(bArr, 0, i3);
        if (i2 == 2) {
            String valueOf = String.valueOf(C2458p0.m11935U0(new String(bArr, 0, 3, CommonUtil.SERVER_CHARSET)));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            m10290x = 2;
        } else {
            m10290x = m10290x(bArr, 0);
            String m11935U0 = C2458p0.m11935U0(new String(bArr, 0, m10290x, CommonUtil.SERVER_CHARSET));
            if (m11935U0.indexOf(47) == -1) {
                if (m11935U0.length() != 0) {
                    str = "image/".concat(m11935U0);
                } else {
                    m11935U0 = new String("image/");
                }
            }
            str = m11935U0;
        }
        int i4 = m10290x + 2;
        int m10289w = m10289w(bArr, i4, mo8853D);
        return new C2120b(str, new String(bArr, i4, m10289w - i4, m10287u), bArr[m10290x + 1] & 255, m10270c(bArr, m10289w + m10286t(mo8853D), i3));
    }

    /* renamed from: f */
    private static C2122c m10272f(C2419b0 c2419b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2419b0.mo8876j(bArr, 0, i);
        return new C2122c(str, bArr);
    }

    /* renamed from: g */
    private static C2124d m10273g(C2419b0 c2419b0, int i, int i2, boolean z, int i3, AbstractC2133a abstractC2133a) {
        int mo8871e = c2419b0.mo8871e();
        int m10290x = m10290x(c2419b0.mo8870d(), mo8871e);
        String str = new String(c2419b0.mo8870d(), mo8871e, m10290x - mo8871e, CommonUtil.SERVER_CHARSET);
        c2419b0.mo8865P(m10290x + 1);
        int mo8880n = c2419b0.mo8880n();
        int mo8880n2 = c2419b0.mo8880n();
        long mo8855F = c2419b0.mo8855F();
        long j = mo8855F == 4294967295L ? -1L : mo8855F;
        long mo8855F2 = c2419b0.mo8855F();
        long j2 = mo8855F2 == 4294967295L ? -1L : mo8855F2;
        ArrayList arrayList = new ArrayList();
        int i4 = mo8871e + i;
        while (c2419b0.mo8871e() < i4) {
            AbstractC2135i m10276j = m10276j(i2, c2419b0, z, i3, abstractC2133a);
            if (m10276j != null) {
                arrayList.add(m10276j);
            }
        }
        return new C2124d(str, mo8880n, mo8880n2, j, j2, (AbstractC2135i[]) arrayList.toArray(new AbstractC2135i[0]));
    }

    /* renamed from: h */
    private static C2126e m10274h(C2419b0 c2419b0, int i, int i2, boolean z, int i3, AbstractC2133a abstractC2133a) {
        int mo8871e = c2419b0.mo8871e();
        int m10290x = m10290x(c2419b0.mo8870d(), mo8871e);
        String str = new String(c2419b0.mo8870d(), mo8871e, m10290x - mo8871e, CommonUtil.SERVER_CHARSET);
        c2419b0.mo8865P(m10290x + 1);
        int mo8853D = c2419b0.mo8853D();
        boolean z2 = (mo8853D & 2) != 0;
        boolean z3 = (mo8853D & 1) != 0;
        int mo8853D2 = c2419b0.mo8853D();
        String[] strArr = new String[mo8853D2];
        for (int i4 = 0; i4 < mo8853D2; i4++) {
            int mo8871e2 = c2419b0.mo8871e();
            int m10290x2 = m10290x(c2419b0.mo8870d(), mo8871e2);
            strArr[i4] = new String(c2419b0.mo8870d(), mo8871e2, m10290x2 - mo8871e2, CommonUtil.SERVER_CHARSET);
            c2419b0.mo8865P(m10290x2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = mo8871e + i;
        while (c2419b0.mo8871e() < i5) {
            AbstractC2135i m10276j = m10276j(i2, c2419b0, z, i3, abstractC2133a);
            if (m10276j != null) {
                arrayList.add(m10276j);
            }
        }
        return new C2126e(str, z2, z3, strArr, (AbstractC2135i[]) arrayList.toArray(new AbstractC2135i[0]));
    }

    /* renamed from: i */
    private static C2128f m10275i(C2419b0 c2419b0, int i) {
        if (i < 4) {
            return null;
        }
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        byte[] bArr = new byte[3];
        c2419b0.mo8876j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c2419b0.mo8876j(bArr2, 0, i2);
        int m10289w = m10289w(bArr2, 0, mo8853D);
        String str2 = new String(bArr2, 0, m10289w, m10287u);
        int m10286t = m10289w + m10286t(mo8853D);
        return new C2128f(str, str2, m10281o(bArr2, m10286t, m10289w(bArr2, m10286t, mo8853D), m10287u));
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0190, code lost:
        if (r13 == 67) goto L98;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AbstractC2135i m10276j(int i, C2419b0 c2419b0, boolean z, int i2, AbstractC2133a abstractC2133a) {
        int mo8857H;
        String str;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC2135i m10275i;
        int mo8853D = c2419b0.mo8853D();
        int mo8853D2 = c2419b0.mo8853D();
        int mo8853D3 = c2419b0.mo8853D();
        int mo8853D4 = i >= 3 ? c2419b0.mo8853D() : 0;
        if (i == 4) {
            mo8857H = c2419b0.mo8857H();
            if (!z) {
                mo8857H = (((mo8857H >> 24) & 255) << 21) | (mo8857H & 255) | (((mo8857H >> 8) & 255) << 7) | (((mo8857H >> 16) & 255) << 14);
            }
        } else {
            mo8857H = i == 3 ? c2419b0.mo8857H() : c2419b0.mo8856G();
        }
        int i5 = mo8857H;
        int mo8859J = i >= 3 ? c2419b0.mo8859J() : 0;
        if (mo8853D == 0 && mo8853D2 == 0 && mo8853D3 == 0 && mo8853D4 == 0 && i5 == 0 && mo8859J == 0) {
            c2419b0.mo8865P(c2419b0.mo8872f());
            return null;
        }
        int mo8871e = c2419b0.mo8871e() + i5;
        if (mo8871e > c2419b0.mo8872f()) {
            C2467u.m12054h("Id3Decoder", "Frame size exceeds remaining tag data");
            c2419b0.mo8865P(c2419b0.mo8872f());
            return null;
        }
        if (abstractC2133a != null) {
            str = "Id3Decoder";
            i3 = mo8871e;
            i4 = mo8859J;
            if (!abstractC2133a.mo7698a(i, mo8853D, mo8853D2, mo8853D3, mo8853D4)) {
                c2419b0.mo8865P(i3);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i3 = mo8871e;
            i4 = mo8859J;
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
            C2467u.m12054h(str, "Skipping unsupported compressed or encrypted frame");
            c2419b0.mo8865P(i3);
            return null;
        }
        if (z2) {
            i5--;
            c2419b0.mo8866Q(1);
        }
        if (z3) {
            i5 -= 4;
            c2419b0.mo8866Q(4);
        }
        if (z5) {
            i5 = m10292z(c2419b0, i5);
        }
        try {
            try {
                if (mo8853D == 84 && mo8853D2 == 88 && mo8853D3 == 88 && (i == 2 || mo8853D4 == 88)) {
                    m10275i = m10283q(c2419b0, i5);
                } else if (mo8853D == 84) {
                    m10275i = m10282p(c2419b0, i5, m10288v(i, mo8853D, mo8853D2, mo8853D3, mo8853D4));
                } else if (mo8853D == 87 && mo8853D2 == 88 && mo8853D3 == 88 && (i == 2 || mo8853D4 == 88)) {
                    m10275i = m10285s(c2419b0, i5);
                } else if (mo8853D == 87) {
                    m10275i = m10284r(c2419b0, i5, m10288v(i, mo8853D, mo8853D2, mo8853D3, mo8853D4));
                } else if (mo8853D == 80 && mo8853D2 == 82 && mo8853D3 == 73 && mo8853D4 == 86) {
                    m10275i = m10280n(c2419b0, i5);
                } else if (mo8853D == 71 && mo8853D2 == 69 && mo8853D3 == 79 && (mo8853D4 == 66 || i == 2)) {
                    m10275i = m10277k(c2419b0, i5);
                } else if (i == 2) {
                    if (mo8853D == 80 && mo8853D2 == 73 && mo8853D3 == 67) {
                        m10275i = m10271e(c2419b0, i5, i);
                    }
                    m10275i = (mo8853D != 67 && mo8853D2 == 79 && mo8853D3 == 77 && (mo8853D4 == 77 || i == 2)) ? m10275i(c2419b0, i5) : (mo8853D != 67 && mo8853D2 == 72 && mo8853D3 == 65 && mo8853D4 == 80) ? m10273g(c2419b0, i5, i, z, i2, abstractC2133a) : (mo8853D != 67 && mo8853D2 == 84 && mo8853D3 == 79 && mo8853D4 == 67) ? m10274h(c2419b0, i5, i, z, i2, abstractC2133a) : (mo8853D != 77 && mo8853D2 == 76 && mo8853D3 == 76 && mo8853D4 == 84) ? m10279m(c2419b0, i5) : m10272f(c2419b0, i5, m10288v(i, mo8853D, mo8853D2, mo8853D3, mo8853D4));
                } else {
                    if (mo8853D == 65) {
                        if (mo8853D2 == 80) {
                            if (mo8853D3 == 73) {
                            }
                        }
                    }
                    if (mo8853D != 67) {
                    }
                }
                if (m10275i == null) {
                    String m10288v = m10288v(i, mo8853D, mo8853D2, mo8853D3, mo8853D4);
                    StringBuilder sb = new StringBuilder(String.valueOf(m10288v).length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(m10288v);
                    sb.append(", frameSize=");
                    sb.append(i5);
                    C2467u.m12054h(str, sb.toString());
                }
                c2419b0.mo8865P(i3);
                return m10275i;
            } catch (UnsupportedEncodingException unused) {
                C2467u.m12054h(str, "Unsupported character encoding");
                c2419b0.mo8865P(i3);
                return null;
            }
        } catch (Throwable th) {
            c2419b0.mo8865P(i3);
            throw th;
        }
    }

    /* renamed from: k */
    private static C2130g m10277k(C2419b0 c2419b0, int i) {
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2419b0.mo8876j(bArr, 0, i2);
        int m10290x = m10290x(bArr, 0);
        String str = new String(bArr, 0, m10290x, CommonUtil.SERVER_CHARSET);
        int i3 = m10290x + 1;
        int m10289w = m10289w(bArr, i3, mo8853D);
        String m10281o = m10281o(bArr, i3, m10289w, m10287u);
        int m10286t = m10289w + m10286t(mo8853D);
        int m10289w2 = m10289w(bArr, m10286t, mo8853D);
        return new C2130g(str, m10281o, m10281o(bArr, m10286t, m10289w2, m10287u), m10270c(bArr, m10289w2 + m10286t(mo8853D), i2));
    }

    /* renamed from: l */
    private static C2134b m10278l(C2419b0 c2419b0) {
        String sb;
        if (c2419b0.mo8867a() >= 10) {
            int mo8856G = c2419b0.mo8856G();
            boolean z = false;
            if (mo8856G != 4801587) {
                String valueOf = String.valueOf(String.format("%06X", Integer.valueOf(mo8856G)));
                C2467u.m12054h("Id3Decoder", valueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(valueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
                return null;
            }
            int mo8853D = c2419b0.mo8853D();
            c2419b0.mo8866Q(1);
            int mo8853D2 = c2419b0.mo8853D();
            int mo8852C = c2419b0.mo8852C();
            if (mo8853D == 2) {
                if ((mo8853D2 & 64) != 0) {
                    sb = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                }
                if (mo8853D < 4 && (mo8853D2 & 128) != 0) {
                    z = true;
                }
                return new C2134b(mo8853D, z, mo8852C);
            }
            if (mo8853D == 3) {
                if ((mo8853D2 & 64) != 0) {
                    int mo8880n = c2419b0.mo8880n();
                    c2419b0.mo8866Q(mo8880n);
                    mo8852C -= mo8880n + 4;
                }
            } else if (mo8853D == 4) {
                if ((mo8853D2 & 64) != 0) {
                    int mo8852C2 = c2419b0.mo8852C();
                    c2419b0.mo8866Q(mo8852C2 - 4);
                    mo8852C -= mo8852C2;
                }
                if ((mo8853D2 & 16) != 0) {
                    mo8852C -= 10;
                }
            } else {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(mo8853D);
                sb = sb2.toString();
            }
            if (mo8853D < 4) {
                z = true;
            }
            return new C2134b(mo8853D, z, mo8852C);
        }
        sb = "Data too short to be an ID3 tag";
        C2467u.m12054h("Id3Decoder", sb);
        return null;
    }

    /* renamed from: m */
    private static C2138k m10279m(C2419b0 c2419b0, int i) {
        int mo8859J = c2419b0.mo8859J();
        int mo8856G = c2419b0.mo8856G();
        int mo8856G2 = c2419b0.mo8856G();
        int mo8853D = c2419b0.mo8853D();
        int mo8853D2 = c2419b0.mo8853D();
        C2417a0 c2417a0 = new C2417a0();
        c2417a0.mo8842m(c2419b0);
        int i2 = ((i - 10) * 8) / (mo8853D + mo8853D2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int mo8837h = c2417a0.mo8837h(mo8853D);
            int mo8837h2 = c2417a0.mo8837h(mo8853D2);
            iArr[i3] = mo8837h;
            iArr2[i3] = mo8837h2;
        }
        return new C2138k(mo8859J, mo8856G, mo8856G2, iArr, iArr2);
    }

    /* renamed from: n */
    private static C2140l m10280n(C2419b0 c2419b0, int i) {
        byte[] bArr = new byte[i];
        c2419b0.mo8876j(bArr, 0, i);
        int m10290x = m10290x(bArr, 0);
        return new C2140l(new String(bArr, 0, m10290x, CommonUtil.SERVER_CHARSET), m10270c(bArr, m10290x + 1, i));
    }

    /* renamed from: o */
    private static String m10281o(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* renamed from: p */
    private static C2142m m10282p(C2419b0 c2419b0, int i, String str) {
        if (i < 1) {
            return null;
        }
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2419b0.mo8876j(bArr, 0, i2);
        return new C2142m(str, null, new String(bArr, 0, m10289w(bArr, 0, mo8853D), m10287u));
    }

    /* renamed from: q */
    private static C2142m m10283q(C2419b0 c2419b0, int i) {
        if (i < 1) {
            return null;
        }
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2419b0.mo8876j(bArr, 0, i2);
        int m10289w = m10289w(bArr, 0, mo8853D);
        String str = new String(bArr, 0, m10289w, m10287u);
        int m10286t = m10289w + m10286t(mo8853D);
        return new C2142m("TXXX", str, m10281o(bArr, m10286t, m10289w(bArr, m10286t, mo8853D), m10287u));
    }

    /* renamed from: r */
    private static C2144n m10284r(C2419b0 c2419b0, int i, String str) {
        byte[] bArr = new byte[i];
        c2419b0.mo8876j(bArr, 0, i);
        return new C2144n(str, null, new String(bArr, 0, m10290x(bArr, 0), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: s */
    private static C2144n m10285s(C2419b0 c2419b0, int i) {
        if (i < 1) {
            return null;
        }
        int mo8853D = c2419b0.mo8853D();
        String m10287u = m10287u(mo8853D);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c2419b0.mo8876j(bArr, 0, i2);
        int m10289w = m10289w(bArr, 0, mo8853D);
        String str = new String(bArr, 0, m10289w, m10287u);
        int m10286t = m10289w + m10286t(mo8853D);
        return new C2144n("WXXX", str, m10281o(bArr, m10286t, m10290x(bArr, m10286t), CommonUtil.SERVER_CHARSET));
    }

    /* renamed from: t */
    private static int m10286t(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: u */
    private static String m10287u(int i) {
        return i != 1 ? i != 2 ? i != 3 ? CommonUtil.SERVER_CHARSET : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: v */
    private static String m10288v(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: w */
    private static int m10289w(byte[] bArr, int i, int i2) {
        int m10290x = m10290x(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return m10290x;
        }
        while (m10290x < bArr.length - 1) {
            if (m10290x % 2 == 0 && bArr[m10290x + 1] == 0) {
                return m10290x;
            }
            m10290x = m10290x(bArr, m10290x + 1);
        }
        return bArr.length;
    }

    /* renamed from: x */
    private static int m10290x(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m10291y(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: z */
    private static int m10292z(C2419b0 c2419b0, int i) {
        byte[] mo8870d = c2419b0.mo8870d();
        int mo8871e = c2419b0.mo8871e();
        int i2 = mo8871e;
        while (true) {
            int i3 = i2 + 1;
            if (i3 < mo8871e + i) {
                if ((mo8870d[i2] & 255) == 255 && mo8870d[i3] == 0) {
                    System.arraycopy(mo8870d, i2 + 2, mo8870d, i3, (i - (i2 - mo8871e)) - 2);
                    i--;
                }
                i2 = i3;
            } else {
                return i;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2102h
    /* renamed from: b */
    protected C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer) {
        return mo8087d(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: d */
    public C2092a mo8087d(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        C2419b0 c2419b0 = new C2419b0(bArr, i);
        C2134b m10278l = m10278l(c2419b0);
        if (m10278l == null) {
            return null;
        }
        int mo8871e = c2419b0.mo8871e();
        int i2 = m10278l.f9276a == 2 ? 6 : 10;
        int i3 = m10278l.f9278c;
        if (m10278l.f9277b) {
            i3 = m10292z(c2419b0, m10278l.f9278c);
        }
        c2419b0.mo8864O(mo8871e + i3);
        boolean z = false;
        if (!m10269A(c2419b0, m10278l.f9276a, i2, false)) {
            if (m10278l.f9276a != 4 || !m10269A(c2419b0, 4, i2, true)) {
                int i4 = m10278l.f9276a;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i4);
                C2467u.m12054h("Id3Decoder", sb.toString());
                return null;
            }
            z = true;
        }
        while (c2419b0.mo8867a() >= i2) {
            AbstractC2135i m10276j = m10276j(m10278l.f9276a, c2419b0, z, i2, this.f9275b);
            if (m10276j != null) {
                arrayList.add(m10276j);
            }
        }
        return new C2092a(arrayList);
    }
}
