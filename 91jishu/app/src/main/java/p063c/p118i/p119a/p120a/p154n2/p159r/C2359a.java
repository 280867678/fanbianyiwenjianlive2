package p063c.p118i.p119a.p120a.p154n2.p159r;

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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.p159r.C2361c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.n2.r.a */
/* loaded from: classes.dex */
public final class C2359a extends AbstractC2317d {

    /* renamed from: o */
    private static final Pattern f10037o = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: p */
    private final boolean f10038p;

    /* renamed from: q */
    private final C2360b f10039q;

    /* renamed from: r */
    private Map<String, C2361c> f10040r;

    /* renamed from: s */
    private float f10041s = -3.4028235E38f;

    /* renamed from: t */
    private float f10042t = -3.4028235E38f;

    public C2359a(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.f10038p = false;
            this.f10039q = null;
            return;
        }
        this.f10038p = true;
        String m17449D = C2476p0.m17449D(list.get(0));
        C2445f.m17564a(m17449D.startsWith("Format:"));
        this.f10039q = (C2360b) C2445f.m17560e(C2360b.m17962a(m17449D));
        m17969G(new C2437b0(list.get(1)));
    }

    /* renamed from: B */
    private static int m17974B(long j, List<Long> list, List<List<C2314c>> list2) {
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
    private static float m17973C(int i) {
        if (i != 0) {
            if (i == 1) {
                return 0.5f;
            }
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.05f;
    }

    /* renamed from: D */
    private static C2314c m17972D(String str, C2361c c2361c, C2361c.C2363b c2363b, float f, float f2) {
        float m17973C;
        SpannableString spannableString = new SpannableString(str);
        C2314c.C2316b m18129m = new C2314c.C2316b().m18129m(spannableString);
        if (c2361c != null) {
            if (c2361c.f10050c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c2361c.f10050c.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = c2361c.f10051d;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                m18129m.m18127o(f3 / f2, 1);
            }
        }
        int i = c2363b.f10061e;
        if (i == -1) {
            i = c2361c != null ? c2361c.f10049b : -1;
        }
        m18129m.m18128n(m17963M(i)).m18131k(m17964L(i)).m18133i(m17965K(i));
        PointF pointF = c2363b.f10062f;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            m18129m.m18132j(m17973C(m18129m.m18138d()));
            m17973C = m17973C(m18129m.m18139c());
        } else {
            m18129m.m18132j(pointF.x / f);
            m17973C = c2363b.f10062f.y / f2;
        }
        m18129m.m18134h(m17973C, 0);
        return m18129m.m18141a();
    }

    /* renamed from: E */
    private void m17971E(String str, C2360b c2360b, List<List<C2314c>> list, List<Long> list2) {
        int i;
        C2445f.m17564a(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(",", c2360b.f10047e);
        if (split.length != c2360b.f10047e) {
            C2485u.m17296h("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long m17966J = m17966J(split[c2360b.f10043a]);
        if (m17966J == -9223372036854775807L) {
            C2485u.m17296h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long m17966J2 = m17966J(split[c2360b.f10044b]);
        if (m17966J2 == -9223372036854775807L) {
            C2485u.m17296h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, C2361c> map = this.f10040r;
        C2361c c2361c = (map == null || (i = c2360b.f10045c) == -1) ? null : map.get(split[i].trim());
        String str2 = split[c2360b.f10046d];
        C2314c m17972D = m17972D(C2361c.C2363b.m17951d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c2361c, C2361c.C2363b.m17953b(str2), this.f10041s, this.f10042t);
        int m17974B = m17974B(m17966J2, list2, list);
        for (int m17974B2 = m17974B(m17966J, list2, list); m17974B2 < m17974B; m17974B2++) {
            list.get(m17974B2).add(m17972D);
        }
    }

    /* renamed from: F */
    private void m17970F(C2437b0 c2437b0, List<List<C2314c>> list, List<Long> list2) {
        C2360b c2360b = this.f10038p ? this.f10039q : null;
        while (true) {
            String m17592p = c2437b0.m17592p();
            if (m17592p != null) {
                if (m17592p.startsWith("Format:")) {
                    c2360b = C2360b.m17962a(m17592p);
                } else if (m17592p.startsWith("Dialogue:")) {
                    if (c2360b == null) {
                        C2485u.m17296h("SsaDecoder", m17592p.length() != 0 ? "Skipping dialogue line before complete format: ".concat(m17592p) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        m17971E(m17592p, c2360b, list, list2);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: G */
    private void m17969G(C2437b0 c2437b0) {
        while (true) {
            String m17592p = c2437b0.m17592p();
            if (m17592p != null) {
                if ("[Script Info]".equalsIgnoreCase(m17592p)) {
                    m17968H(c2437b0);
                } else if ("[V4+ Styles]".equalsIgnoreCase(m17592p)) {
                    this.f10040r = m17967I(c2437b0);
                } else if ("[V4 Styles]".equalsIgnoreCase(m17592p)) {
                    C2485u.m17298f("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(m17592p)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: H */
    private void m17968H(C2437b0 c2437b0) {
        while (true) {
            String m17592p = c2437b0.m17592p();
            if (m17592p != null) {
                if (c2437b0.m17607a() != 0 && c2437b0.m17600h() == 91) {
                    return;
                }
                String[] split = m17592p.split(":");
                if (split.length == 2) {
                    String m17414U0 = C2476p0.m17414U0(split[0].trim());
                    m17414U0.hashCode();
                    if (m17414U0.equals("playresx")) {
                        this.f10041s = Float.parseFloat(split[1].trim());
                    } else if (m17414U0.equals("playresy")) {
                        try {
                            this.f10042t = Float.parseFloat(split[1].trim());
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
    private static Map<String, C2361c> m17967I(C2437b0 c2437b0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2361c.C2362a c2362a = null;
        while (true) {
            String m17592p = c2437b0.m17592p();
            if (m17592p == null || (c2437b0.m17607a() != 0 && c2437b0.m17600h() == 91)) {
                break;
            } else if (m17592p.startsWith("Format:")) {
                c2362a = C2361c.C2362a.m17955a(m17592p);
            } else if (m17592p.startsWith("Style:")) {
                if (c2362a == null) {
                    C2485u.m17296h("SsaDecoder", m17592p.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(m17592p) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    C2361c m17960b = C2361c.m17960b(m17592p, c2362a);
                    if (m17960b != null) {
                        linkedHashMap.put(m17960b.f10048a, m17960b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: J */
    private static long m17966J(String str) {
        Matcher matcher = f10037o.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong((String) C2476p0.m17387i(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) C2476p0.m17387i(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) C2476p0.m17387i(matcher.group(3))) * 1000000) + (Long.parseLong((String) C2476p0.m17387i(matcher.group(4))) * 10000);
    }

    /* renamed from: K */
    private static int m17965K(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2485u.m17296h("SsaDecoder", sb.toString());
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
    private static int m17964L(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2485u.m17296h("SsaDecoder", sb.toString());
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
    private static Layout.Alignment m17963M(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2485u.m17296h("SsaDecoder", sb.toString());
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

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C2437b0 c2437b0 = new C2437b0(bArr, i);
        if (!this.f10038p) {
            m17969G(c2437b0);
        }
        m17970F(c2437b0, arrayList, arrayList2);
        return new C2364d(arrayList, arrayList2);
    }
}
