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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.p159r.C2343c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.n2.r.a */
/* loaded from: classes.dex */
public final class C2341a extends AbstractC2299d {

    /* renamed from: o */
    private static final Pattern f10031o = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: p */
    private final boolean f10032p;

    /* renamed from: q */
    private final C2342b f10033q;

    /* renamed from: r */
    private Map<String, C2343c> f10034r;

    /* renamed from: s */
    private float f10035s = -3.4028235E38f;

    /* renamed from: t */
    private float f10036t = -3.4028235E38f;

    public C2341a(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.f10032p = false;
            this.f10033q = null;
            return;
        }
        this.f10032p = true;
        String m11900D = C2458p0.m11900D(list.get(0));
        C2427f.m11762a(m11900D.startsWith("Format:"));
        this.f10033q = (C2342b) C2427f.m11766e(C2342b.m11296a(m11900D));
        m11288G(new C2419b0(list.get(1)));
    }

    /* renamed from: B */
    private static int m11283B(long j, List<Long> list, List<List<C2296c>> list2) {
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
    private static float m11284C(int i) {
        if (i != 0) {
            if (i == 1) {
                return 0.5f;
            }
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.05f;
    }

    /* renamed from: D */
    private static C2296c m11285D(String str, C2343c c2343c, C2343c.C2345b c2345b, float f, float f2) {
        float m11284C;
        SpannableString spannableString = new SpannableString(str);
        C2296c.C2298b mo8582m = new C2296c.C2298b().mo8582m(spannableString);
        if (c2343c != null) {
            if (c2343c.f10044c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c2343c.f10044c.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = c2343c.f10045d;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                mo8582m.mo8584o(f3 / f2, 1);
            }
        }
        int i = c2345b.f10055e;
        if (i == -1) {
            i = c2343c != null ? c2343c.f10043b : -1;
        }
        mo8582m.mo8583n(m11294M(i)).mo8580k(m11293L(i)).mo8578i(m11292K(i));
        PointF pointF = c2345b.f10056f;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            mo8582m.mo8579j(m11284C(mo8582m.mo8573d()));
            m11284C = m11284C(mo8582m.mo8572c());
        } else {
            mo8582m.mo8579j(pointF.x / f);
            m11284C = c2345b.f10056f.y / f2;
        }
        mo8582m.mo8577h(m11284C, 0);
        return mo8582m.mo8570a();
    }

    /* renamed from: E */
    private void m11286E(String str, C2342b c2342b, List<List<C2296c>> list, List<Long> list2) {
        int i;
        C2427f.m11762a(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(",", c2342b.f10041e);
        if (split.length != c2342b.f10041e) {
            C2467u.m12054h("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long m11291J = m11291J(split[c2342b.f10037a]);
        if (m11291J == -9223372036854775807L) {
            C2467u.m12054h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long m11291J2 = m11291J(split[c2342b.f10038b]);
        if (m11291J2 == -9223372036854775807L) {
            C2467u.m12054h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, C2343c> map = this.f10034r;
        C2343c c2343c = (map == null || (i = c2342b.f10039c) == -1) ? null : map.get(split[i].trim());
        String str2 = split[c2342b.f10040d];
        C2296c m11285D = m11285D(C2343c.C2345b.m11307d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c2343c, C2343c.C2345b.m11305b(str2), this.f10035s, this.f10036t);
        int m11283B = m11283B(m11291J2, list2, list);
        for (int m11283B2 = m11283B(m11291J, list2, list); m11283B2 < m11283B; m11283B2++) {
            list.get(m11283B2).add(m11285D);
        }
    }

    /* renamed from: F */
    private void m11287F(C2419b0 c2419b0, List<List<C2296c>> list, List<Long> list2) {
        C2342b c2342b = this.f10032p ? this.f10033q : null;
        while (true) {
            String mo8882p = c2419b0.mo8882p();
            if (mo8882p != null) {
                if (mo8882p.startsWith("Format:")) {
                    c2342b = C2342b.m11296a(mo8882p);
                } else if (mo8882p.startsWith("Dialogue:")) {
                    if (c2342b == null) {
                        C2467u.m12054h("SsaDecoder", mo8882p.length() != 0 ? "Skipping dialogue line before complete format: ".concat(mo8882p) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        m11286E(mo8882p, c2342b, list, list2);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: G */
    private void m11288G(C2419b0 c2419b0) {
        while (true) {
            String mo8882p = c2419b0.mo8882p();
            if (mo8882p != null) {
                if ("[Script Info]".equalsIgnoreCase(mo8882p)) {
                    m11289H(c2419b0);
                } else if ("[V4+ Styles]".equalsIgnoreCase(mo8882p)) {
                    this.f10034r = m11290I(c2419b0);
                } else if ("[V4 Styles]".equalsIgnoreCase(mo8882p)) {
                    C2467u.m12052f("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(mo8882p)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: H */
    private void m11289H(C2419b0 c2419b0) {
        while (true) {
            String mo8882p = c2419b0.mo8882p();
            if (mo8882p != null) {
                if (c2419b0.mo8867a() != 0 && c2419b0.mo8874h() == 91) {
                    return;
                }
                String[] split = mo8882p.split(":");
                if (split.length == 2) {
                    String m11935U0 = C2458p0.m11935U0(split[0].trim());
                    m11935U0.hashCode();
                    if (m11935U0.equals("playresx")) {
                        this.f10035s = Float.parseFloat(split[1].trim());
                    } else if (m11935U0.equals("playresy")) {
                        try {
                            this.f10036t = Float.parseFloat(split[1].trim());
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
    private static Map<String, C2343c> m11290I(C2419b0 c2419b0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2343c.C2344a c2344a = null;
        while (true) {
            String mo8882p = c2419b0.mo8882p();
            if (mo8882p == null || (c2419b0.mo8867a() != 0 && c2419b0.mo8874h() == 91)) {
                break;
            } else if (mo8882p.startsWith("Format:")) {
                c2344a = C2343c.C2344a.m11303a(mo8882p);
            } else if (mo8882p.startsWith("Style:")) {
                if (c2344a == null) {
                    C2467u.m12054h("SsaDecoder", mo8882p.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(mo8882p) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    C2343c m11298b = C2343c.m11298b(mo8882p, c2344a);
                    if (m11298b != null) {
                        linkedHashMap.put(m11298b.f10042a, m11298b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: J */
    private static long m11291J(String str) {
        Matcher matcher = f10031o.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong((String) C2458p0.m11962i(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) C2458p0.m11962i(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) C2458p0.m11962i(matcher.group(3))) * 1000000) + (Long.parseLong((String) C2458p0.m11962i(matcher.group(4))) * 10000);
    }

    /* renamed from: K */
    private static int m11292K(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2467u.m12054h("SsaDecoder", sb.toString());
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
    private static int m11293L(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2467u.m12054h("SsaDecoder", sb.toString());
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
    private static Layout.Alignment m11294M(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                C2467u.m12054h("SsaDecoder", sb.toString());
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

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C2419b0 c2419b0 = new C2419b0(bArr, i);
        if (!this.f10032p) {
            m11288G(c2419b0);
        }
        m11287F(c2419b0, arrayList, arrayList2);
        return new C2346d(arrayList, arrayList2);
    }
}
