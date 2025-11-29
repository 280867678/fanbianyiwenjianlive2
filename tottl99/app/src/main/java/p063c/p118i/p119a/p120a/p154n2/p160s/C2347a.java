package p063c.p118i.p119a.p120a.p154n2.p160s;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2468v;

/* renamed from: c.i.a.a.n2.s.a */
/* loaded from: classes.dex */
public final class C2347a extends AbstractC2299d {

    /* renamed from: o */
    private static final Pattern f10059o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: p */
    private static final Pattern f10060p = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: q */
    private final StringBuilder f10061q = new StringBuilder();

    /* renamed from: r */
    private final ArrayList<String> f10062r = new ArrayList<>();

    public C2347a() {
        super("SubripDecoder");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: B */
    private C2296c m11312B(Spanned spanned, String str) {
        char c;
        char c2;
        C2296c.C2298b mo8582m = new C2296c.C2298b().mo8582m(spanned);
        if (str == null) {
            return mo8582m.mo8570a();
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
            mo8582m.mo8580k(0);
        } else if (c == 3 || c == 4 || c == 5) {
            mo8582m.mo8580k(2);
        } else {
            mo8582m.mo8580k(1);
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
            mo8582m.mo8578i(2);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            mo8582m.mo8578i(0);
        } else {
            mo8582m.mo8578i(1);
        }
        return mo8582m.mo8579j(m11313C(mo8582m.mo8573d())).mo8577h(m11313C(mo8582m.mo8572c()), 0).mo8570a();
    }

    /* renamed from: C */
    static float m11313C(int i) {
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
    private static long m11314D(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = (group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) C2427f.m11766e(matcher.group(i + 2))) * 60 * 1000) + (Long.parseLong((String) C2427f.m11766e(matcher.group(i + 3))) * 1000);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    /* renamed from: E */
    private String m11315E(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = f10060p.matcher(trim);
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

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        C2468v c2468v = new C2468v();
        C2419b0 c2419b0 = new C2419b0(bArr, i);
        while (true) {
            String mo8882p = c2419b0.mo8882p();
            int i2 = 0;
            if (mo8882p == null) {
                break;
            } else if (mo8882p.length() != 0) {
                try {
                    Integer.parseInt(mo8882p);
                    mo8882p = c2419b0.mo8882p();
                } catch (NumberFormatException unused) {
                    str = "Skipping invalid index: ";
                    if (mo8882p.length() == 0) {
                        str2 = new String(str);
                    }
                }
                if (mo8882p == null) {
                    C2467u.m12054h("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f10059o.matcher(mo8882p);
                if (matcher.matches()) {
                    c2468v.mo8987a(m11314D(matcher, 1));
                    c2468v.mo8987a(m11314D(matcher, 6));
                    this.f10061q.setLength(0);
                    this.f10062r.clear();
                    while (true) {
                        String mo8882p2 = c2419b0.mo8882p();
                        if (TextUtils.isEmpty(mo8882p2)) {
                            break;
                        }
                        if (this.f10061q.length() > 0) {
                            this.f10061q.append("<br>");
                        }
                        this.f10061q.append(m11315E(mo8882p2, this.f10062r));
                    }
                    Spanned fromHtml = Html.fromHtml(this.f10061q.toString());
                    String str3 = null;
                    while (true) {
                        if (i2 >= this.f10062r.size()) {
                            break;
                        }
                        String str4 = this.f10062r.get(i2);
                        if (str4.matches("\\{\\\\an[1-9]\\}")) {
                            str3 = str4;
                            break;
                        }
                        i2++;
                    }
                    arrayList.add(m11312B(fromHtml, str3));
                    arrayList.add(C2296c.f9808a);
                } else {
                    str = "Skipping invalid timing: ";
                    if (mo8882p.length() == 0) {
                        str2 = new String(str);
                        C2467u.m12054h("SubripDecoder", str2);
                    }
                    str2 = str.concat(mo8882p);
                    C2467u.m12054h("SubripDecoder", str2);
                }
            }
        }
        return new C2348b((C2296c[]) arrayList.toArray(new C2296c[0]), c2468v.mo8990d());
    }
}
