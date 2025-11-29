package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.webvtt.a */
/* loaded from: classes.dex */
final class CssParser {

    /* renamed from: a */
    private static final String f19535a = "background-color";

    /* renamed from: b */
    private static final String f19536b = "font-family";

    /* renamed from: c */
    private static final String f19537c = "font-weight";

    /* renamed from: d */
    private static final String f19538d = "text-decoration";

    /* renamed from: e */
    private static final String f19539e = "bold";

    /* renamed from: f */
    private static final String f19540f = "underline";

    /* renamed from: g */
    private static final String f19541g = "{";

    /* renamed from: h */
    private static final String f19542h = "}";

    /* renamed from: i */
    private static final String f19543i = "font-style";

    /* renamed from: j */
    private static final String f19544j = "italic";

    /* renamed from: k */
    private static final Pattern f19545k = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: l */
    private final ParsableByteArray f19546l = new ParsableByteArray();

    /* renamed from: m */
    private final StringBuilder f19547m = new StringBuilder();

    /* renamed from: a */
    public WebvttCssStyle m23660a(ParsableByteArray qVar) {
        this.f19547m.setLength(0);
        int d = qVar.m22774d();
        m23654c(qVar);
        this.f19546l.m22780a(qVar.f20508a, qVar.m22774d());
        this.f19546l.m22775c(d);
        String b = m23655b(this.f19546l, this.f19547m);
        if (b == null || !f19541g.equals(m23657a(this.f19546l, this.f19547m))) {
            return null;
        }
        WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
        m23661a(webvttCssStyle, b);
        String str = null;
        boolean z = false;
        while (!z) {
            int d2 = this.f19546l.m22774d();
            str = m23657a(this.f19546l, this.f19547m);
            boolean z2 = str == null || "}".equals(str);
            if (!z2) {
                this.f19546l.m22775c(d2);
                m23658a(this.f19546l, webvttCssStyle, this.f19547m);
            }
            z = z2;
        }
        if ("}".equals(str)) {
            return webvttCssStyle;
        }
        return null;
    }

    /* renamed from: b */
    private static String m23655b(ParsableByteArray qVar, StringBuilder sb) {
        m23656b(qVar);
        if (qVar.m22778b() < 5 || !"::cue".equals(qVar.m22771e(5))) {
            return null;
        }
        int d = qVar.m22774d();
        String a = m23657a(qVar, sb);
        if (a == null) {
            return null;
        }
        if (f19541g.equals(a)) {
            qVar.m22775c(d);
            return "";
        }
        String d2 = "(".equals(a) ? m23652d(qVar) : null;
        String a2 = m23657a(qVar, sb);
        if (!")".equals(a2) || a2 == null) {
            return null;
        }
        return d2;
    }

    /* renamed from: d */
    private static String m23652d(ParsableByteArray qVar) {
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        boolean z = false;
        while (d < c && !z) {
            d++;
            z = ((char) qVar.f20508a[d]) == ')';
        }
        return qVar.m22771e((d - 1) - qVar.m22774d()).trim();
    }

    /* renamed from: a */
    private static void m23658a(ParsableByteArray qVar, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m23656b(qVar);
        String d = m23651d(qVar, sb);
        if (!"".equals(d) && ":".equals(m23657a(qVar, sb))) {
            m23656b(qVar);
            String c = m23653c(qVar, sb);
            if (c != null && !"".equals(c)) {
                int d2 = qVar.m22774d();
                String a = m23657a(qVar, sb);
                if (!C1705g.f11536b.equals(a)) {
                    if ("}".equals(a)) {
                        qVar.m22775c(d2);
                    } else {
                        return;
                    }
                }
                if (TtmlNode.f19485z.equals(d)) {
                    webvttCssStyle.m23688a(ColorParser.m22872b(c));
                } else if (f19535a.equals(d)) {
                    webvttCssStyle.m23678b(ColorParser.m22872b(c));
                } else if (f19538d.equals(d)) {
                    if ("underline".equals(c)) {
                        webvttCssStyle.m23676b(true);
                    }
                } else if (f19536b.equals(d)) {
                    webvttCssStyle.m23671d(c);
                } else if (f19537c.equals(d)) {
                    if ("bold".equals(c)) {
                        webvttCssStyle.m23673c(true);
                    }
                } else if (f19543i.equals(d) && "italic".equals(c)) {
                    webvttCssStyle.m23670d(true);
                }
            }
        }
    }

    /* renamed from: b */
    static void m23656b(ParsableByteArray qVar) {
        boolean z = true;
        while (qVar.m22778b() > 0 && z) {
            z = m23650e(qVar) || m23649f(qVar);
        }
    }

    /* renamed from: a */
    static String m23657a(ParsableByteArray qVar, StringBuilder sb) {
        m23656b(qVar);
        if (qVar.m22778b() == 0) {
            return null;
        }
        String d = m23651d(qVar, sb);
        if (!"".equals(d)) {
            return d;
        }
        return "" + ((char) qVar.m22767h());
    }

    /* renamed from: e */
    private static boolean m23650e(ParsableByteArray qVar) {
        switch (m23659a(qVar, qVar.m22774d())) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
                qVar.m22773d(1);
                return true;
            default:
                return false;
        }
    }

    /* renamed from: c */
    static void m23654c(ParsableByteArray qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.m22787E()));
    }

    /* renamed from: a */
    private static char m23659a(ParsableByteArray qVar, int i) {
        return (char) qVar.f20508a[i];
    }

    /* renamed from: c */
    private static String m23653c(ParsableByteArray qVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int d = qVar.m22774d();
            String a = m23657a(qVar, sb);
            if (a == null) {
                return null;
            }
            if ("}".equals(a) || C1705g.f11536b.equals(a)) {
                qVar.m22775c(d);
                z = true;
            } else {
                sb2.append(a);
            }
        }
        return sb2.toString();
    }

    /* renamed from: f */
    private static boolean m23649f(ParsableByteArray qVar) {
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        byte[] bArr = qVar.f20508a;
        if (d + 2 > c) {
            return false;
        }
        int i = d + 1;
        if (bArr[d] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (bArr[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= c) {
                qVar.m22773d(c - qVar.m22774d());
                return true;
            } else if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                i2 = i3 + 1;
                c = i2;
            } else {
                i2 = i3;
            }
        }
    }

    /* renamed from: d */
    private static String m23651d(ParsableByteArray qVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        while (d < c && !z) {
            char c2 = (char) qVar.f20508a[d];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                d++;
                sb.append(c2);
            }
        }
        qVar.m22773d(d - qVar.m22774d());
        return sb.toString();
    }

    /* renamed from: a */
    private void m23661a(WebvttCssStyle webvttCssStyle, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = f19545k.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    webvttCssStyle.m23674c(matcher.group(1));
                }
                str = str.substring(0, indexOf);
            }
            String[] a = C2855ab.m22952a(str, "\\.");
            String str2 = a[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                webvttCssStyle.m23677b(str2.substring(0, indexOf2));
                webvttCssStyle.m23684a(str2.substring(indexOf2 + 1));
            } else {
                webvttCssStyle.m23677b(str2);
            }
            if (a.length > 1) {
                webvttCssStyle.m23680a((String[]) Arrays.copyOfRange(a, 1, a.length));
            }
        }
    }
}
