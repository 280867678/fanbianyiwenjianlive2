package p063c.p120j.p121a.p122a.p156n2.p162s;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2510v;

/* renamed from: c.j.a.a.n2.s.a */
/* loaded from: classes.dex */
public final class C2389a extends AbstractC2341d {

    /* renamed from: o */
    private static final Pattern f10093o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: p */
    private static final Pattern f10094p = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: q */
    private final StringBuilder f10095q = new StringBuilder();

    /* renamed from: r */
    private final ArrayList<String> f10096r = new ArrayList<>();

    public C2389a() {
        super("SubripDecoder");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: B */
    private C2338c m18957B(Spanned spanned, String str) {
        char c;
        char c2;
        C2338c.C2340b m19136m = new C2338c.C2340b().m19136m(spanned);
        if (str == null) {
            return m19136m.m19148a();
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
            m19136m.m19138k(0);
        } else if (c == 3 || c == 4 || c == 5) {
            m19136m.m19138k(2);
        } else {
            m19136m.m19138k(1);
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
            m19136m.m19140i(2);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            m19136m.m19140i(0);
        } else {
            m19136m.m19140i(1);
        }
        return m19136m.m19139j(m18956C(m19136m.m19145d())).m19141h(m18956C(m19136m.m19146c()), 0).m19148a();
    }

    /* renamed from: C */
    static float m18956C(int i) {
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
    private static long m18955D(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = (group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) C2469f.m18567e(matcher.group(i + 2))) * 60 * 1000) + (Long.parseLong((String) C2469f.m18567e(matcher.group(i + 3))) * 1000);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    /* renamed from: E */
    private String m18954E(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f10094p.matcher(trim);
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

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        C2510v c2510v = new C2510v();
        C2461b0 c2461b0 = new C2461b0(bArr, i);
        while (true) {
            String m18599p = c2461b0.m18599p();
            int i2 = 0;
            if (m18599p == null) {
                break;
            } else if (m18599p.length() != 0) {
                try {
                    Integer.parseInt(m18599p);
                    m18599p = c2461b0.m18599p();
                } catch (NumberFormatException unused) {
                    str = "Skipping invalid index: ";
                    if (m18599p.length() == 0) {
                        str2 = new String(str);
                    }
                }
                if (m18599p == null) {
                    C2509u.m18303h("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f10093o.matcher(m18599p);
                if (matcher.matches()) {
                    c2510v.m18301a(m18955D(matcher, 1));
                    c2510v.m18301a(m18955D(matcher, 6));
                    this.f10095q.setLength(0);
                    this.f10096r.clear();
                    while (true) {
                        String m18599p2 = c2461b0.m18599p();
                        if (TextUtils.isEmpty(m18599p2)) {
                            break;
                        }
                        if (this.f10095q.length() > 0) {
                            this.f10095q.append("<br>");
                        }
                        this.f10095q.append(m18954E(m18599p2, this.f10096r));
                    }
                    Spanned fromHtml = Html.fromHtml(this.f10095q.toString());
                    String str3 = null;
                    while (true) {
                        if (i2 >= this.f10096r.size()) {
                            break;
                        }
                        String str4 = this.f10096r.get(i2);
                        if (str4.matches("\\{\\\\an[1-9]\\}")) {
                            str3 = str4;
                            break;
                        }
                        i2++;
                    }
                    arrayList.add(m18957B(fromHtml, str3));
                    arrayList.add(C2338c.f9842a);
                } else {
                    str = "Skipping invalid timing: ";
                    if (m18599p.length() == 0) {
                        str2 = new String(str);
                        C2509u.m18303h("SubripDecoder", str2);
                    }
                    str2 = str.concat(m18599p);
                    C2509u.m18303h("SubripDecoder", str2);
                }
            }
        }
        return new C2390b((C2338c[]) arrayList.toArray(new C2338c[0]), c2510v.m18298d());
    }
}
