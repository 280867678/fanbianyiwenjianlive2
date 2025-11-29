package p063c.p120j.p121a.p122a.p156n2.p161r;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.p161r.C2385c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.n2.r.a */
/* loaded from: classes.dex */
public final class C2383a extends AbstractC2341d {

    /* renamed from: o */
    private static final Pattern f10065o = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: p */
    private final boolean f10066p;

    /* renamed from: q */
    private final C2384b f10067q;

    /* renamed from: r */
    private Map<String, C2385c> f10068r;

    /* renamed from: s */
    private float f10069s = -3.4028235E38f;

    /* renamed from: t */
    private float f10070t = -3.4028235E38f;

    public C2383a(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.f10066p = false;
            this.f10067q = null;
            return;
        }
        this.f10066p = true;
        String m18456D = C2500p0.m18456D(list.get(0));
        C2469f.m18571a(m18456D.startsWith("Format:"));
        this.f10067q = (C2384b) C2469f.m18567e(C2384b.m18969a(m18456D));
        m18976G(new C2461b0(list.get(1)));
    }

    /* renamed from: B */
    private static int m18981B(long j, List<Long> list, List<List<C2338c>> list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            } else if (list.get(size).longValue() == j) {
                return size;
            } else {
                if (list.get(size).longValue() < j) {
                    i = size + 1;
                    break;
                }
                size--;
            }
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList(list2.get(i - 1)));
        return i;
    }

    /* renamed from: C */
    private static float m18980C(int i) {
        if (i != 0) {
            if (i == 1) {
                return 0.5f;
            }
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.05f;
    }

    /* renamed from: D */
    private static C2338c m18979D(String str, C2385c c2385c, C2385c.C2387b c2387b, float f, float f2) {
        float m18980C;
        SpannableString spannableString = new SpannableString(str);
        C2338c.C2340b m19136m = new C2338c.C2340b().m19136m(spannableString);
        if (c2385c != null) {
            if (c2385c.f10078c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c2385c.f10078c.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = c2385c.f10079d;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                m19136m.m19134o(f3 / f2, 1);
            }
        }
        int i = c2387b.f10089e;
        if (i == -1) {
            i = c2385c != null ? c2385c.f10077b : -1;
        }
        m19136m.m19135n(m18970M(i)).m19138k(m18971L(i)).m19140i(m18972K(i));
        PointF pointF = c2387b.f10090f;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            m19136m.m19139j(m18980C(m19136m.m19145d()));
            m18980C = m18980C(m19136m.m19146c());
        } else {
            m19136m.m19139j(pointF.x / f);
            m18980C = c2387b.f10090f.y / f2;
        }
        m19136m.m19141h(m18980C, 0);
        return m19136m.m19148a();
    }

    /* renamed from: E */
    private void m18978E(String str, C2384b c2384b, List<List<C2338c>> list, List<Long> list2) {
        int i;
        C2469f.m18571a(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(",", c2384b.f10075e);
        if (split.length != c2384b.f10075e) {
            C2509u.m18303h("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long m18973J = m18973J(split[c2384b.f10071a]);
        if (m18973J == -9223372036854775807L) {
            C2509u.m18303h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long m18973J2 = m18973J(split[c2384b.f10072b]);
        if (m18973J2 == -9223372036854775807L) {
            C2509u.m18303h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, C2385c> map = this.f10068r;
        C2385c c2385c = (map == null || (i = c2384b.f10073c) == -1) ? null : map.get(split[i].trim());
        String str2 = split[c2384b.f10074d];
        C2338c m18979D = m18979D(C2385c.C2387b.m18958d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c2385c, C2385c.C2387b.m18960b(str2), this.f10069s, this.f10070t);
        int m18981B = m18981B(m18973J2, list2, list);
        for (int m18981B2 = m18981B(m18973J, list2, list); m18981B2 < m18981B; m18981B2++) {
            list.get(m18981B2).add(m18979D);
        }
    }

    /* renamed from: F */
    private void m18977F(C2461b0 c2461b0, List<List<C2338c>> list, List<Long> list2) {
        C2384b c2384b = this.f10066p ? this.f10067q : null;
        while (true) {
            String m18599p = c2461b0.m18599p();
            if (m18599p != null) {
                if (m18599p.startsWith("Format:")) {
                    c2384b = C2384b.m18969a(m18599p);
                } else if (m18599p.startsWith("Dialogue:")) {
                    if (c2384b == null) {
                        C2509u.m18303h("SsaDecoder", m18599p.length() != 0 ? "Skipping dialogue line before complete format: ".concat(m18599p) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        m18978E(m18599p, c2384b, list, list2);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: G */
    private void m18976G(C2461b0 c2461b0) {
        while (true) {
            String m18599p = c2461b0.m18599p();
            if (m18599p != null) {
                if ("[Script Info]".equalsIgnoreCase(m18599p)) {
                    m18975H(c2461b0);
                } else if ("[V4+ Styles]".equalsIgnoreCase(m18599p)) {
                    this.f10068r = m18974I(c2461b0);
                } else if ("[V4 Styles]".equalsIgnoreCase(m18599p)) {
                    C2509u.m18305f("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(m18599p)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: H */
    private void m18975H(C2461b0 c2461b0) {
        while (true) {
            String m18599p = c2461b0.m18599p();
            if (m18599p != null) {
                if (c2461b0.m18614a() != 0 && c2461b0.m18607h() == 91) {
                    return;
                }
                String[] split = m18599p.split(":");
                if (split.length == 2) {
                    String m18421U0 = C2500p0.m18421U0(split[0].trim());
                    m18421U0.hashCode();
                    if (m18421U0.equals("playresx")) {
                        this.f10069s = Float.parseFloat(split[1].trim());
                    } else if (m18421U0.equals("playresy")) {
                        try {
                            this.f10070t = Float.parseFloat(split[1].trim());
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: I */
    private static Map<String, C2385c> m18974I(C2461b0 c2461b0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2385c.C2386a c2386a = null;
        while (true) {
            String m18599p = c2461b0.m18599p();
            if (m18599p == null || (c2461b0.m18614a() != 0 && c2461b0.m18607h() == 91)) {
                break;
            } else if (m18599p.startsWith("Format:")) {
                c2386a = C2385c.C2386a.m18962a(m18599p);
            } else if (m18599p.startsWith("Style:")) {
                if (c2386a == null) {
                    C2509u.m18303h("SsaDecoder", m18599p.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(m18599p) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    C2385c m18967b = C2385c.m18967b(m18599p, c2386a);
                    if (m18967b != null) {
                        linkedHashMap.put(m18967b.f10076a, m18967b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: J */
    private static long m18973J(String str) {
        Matcher matcher = f10065o.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong((String) C2500p0.m18394i(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) C2500p0.m18394i(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) C2500p0.m18394i(matcher.group(3))) * 1000000) + (Long.parseLong((String) C2500p0.m18394i(matcher.group(4))) * 10000);
    }

    /* renamed from: K */
    private static int m18972K(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2509u.m18303h("SsaDecoder", sb.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* renamed from: L */
    private static int m18971L(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2509u.m18303h("SsaDecoder", sb.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    /* renamed from: M */
    private static Layout.Alignment m18970M(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2509u.m18303h("SsaDecoder", sb.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C2461b0 c2461b0 = new C2461b0(bArr, i);
        if (!this.f10066p) {
            m18976G(c2461b0);
        }
        m18977F(c2461b0, arrayList, arrayList2);
        return new C2388d(arrayList, arrayList2);
    }
}
