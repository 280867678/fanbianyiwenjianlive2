package p063c.p118i.p119a.p120a.p154n2.p160s;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2486v;

/* renamed from: c.i.a.a.n2.s.a */
/* loaded from: classes.dex */
public final class C2365a extends AbstractC2317d {

    /* renamed from: o */
    private static final Pattern f10065o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: p */
    private static final Pattern f10066p = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: q */
    private final StringBuilder f10067q = new StringBuilder();

    /* renamed from: r */
    private final ArrayList<String> f10068r = new ArrayList<>();

    public C2365a() {
        super("SubripDecoder");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: B */
    private C2314c m17950B(Spanned spanned, String str) {
        char c;
        char c2;
        C2314c.C2316b m18129m = new C2314c.C2316b().m18129m(spanned);
        if (str == null) {
            return m18129m.m18141a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1 || c == 2) {
            m18129m.m18131k(0);
        } else if (c == 3 || c == 4 || c == 5) {
            m18129m.m18131k(2);
        } else {
            m18129m.m18131k(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1 || c2 == 2) {
            m18129m.m18133i(2);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            m18129m.m18133i(0);
        } else {
            m18129m.m18133i(1);
        }
        return m18129m.m18132j(m17949C(m18129m.m18138d())).m18134h(m17949C(m18129m.m18139c()), 0).m18141a();
    }

    /* renamed from: C */
    static float m17949C(int i) {
        if (i != 0) {
            if (i == 1) {
                return 0.5f;
            }
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            return 0.92f;
        }
        return 0.08f;
    }

    /* renamed from: D */
    private static long m17948D(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = (group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) C2445f.m17560e(matcher.group(i + 2))) * 60 * 1000) + (Long.parseLong((String) C2445f.m17560e(matcher.group(i + 3))) * 1000);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    /* renamed from: E */
    private String m17947E(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f10066p.matcher(trim);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group();
            arrayList.add(group);
            int start = matcher.start() - i;
            int length = group.length();
            sb.replace(start, start + length, "");
            i += length;
        }
        return sb.toString();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        C2486v c2486v = new C2486v();
        C2437b0 c2437b0 = new C2437b0(bArr, i);
        while (true) {
            String m17592p = c2437b0.m17592p();
            int i2 = 0;
            if (m17592p == null) {
                break;
            } else if (m17592p.length() != 0) {
                try {
                    Integer.parseInt(m17592p);
                    m17592p = c2437b0.m17592p();
                } catch (NumberFormatException unused) {
                    str = "Skipping invalid index: ";
                    if (m17592p.length() == 0) {
                        str2 = new String(str);
                    }
                }
                if (m17592p == null) {
                    C2485u.m17296h("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f10065o.matcher(m17592p);
                if (matcher.matches()) {
                    c2486v.m17294a(m17948D(matcher, 1));
                    c2486v.m17294a(m17948D(matcher, 6));
                    this.f10067q.setLength(0);
                    this.f10068r.clear();
                    while (true) {
                        String m17592p2 = c2437b0.m17592p();
                        if (TextUtils.isEmpty(m17592p2)) {
                            break;
                        }
                        if (this.f10067q.length() > 0) {
                            this.f10067q.append("<br>");
                        }
                        this.f10067q.append(m17947E(m17592p2, this.f10068r));
                    }
                    Spanned fromHtml = Html.fromHtml(this.f10067q.toString());
                    String str3 = null;
                    while (true) {
                        if (i2 >= this.f10068r.size()) {
                            break;
                        }
                        String str4 = this.f10068r.get(i2);
                        if (str4.matches("\\{\\\\an[1-9]\\}")) {
                            str3 = str4;
                            break;
                        }
                        i2++;
                    }
                    arrayList.add(m17950B(fromHtml, str3));
                    arrayList.add(C2314c.f9814a);
                } else {
                    str = "Skipping invalid timing: ";
                    if (m17592p.length() == 0) {
                        str2 = new String(str);
                        C2485u.m17296h("SubripDecoder", str2);
                    }
                    str2 = str.concat(m17592p);
                    C2485u.m17296h("SubripDecoder", str2);
                }
            }
        }
        return new C2366b((C2314c[]) arrayList.toArray(new C2314c[0]), c2486v.m17291d());
    }
}
