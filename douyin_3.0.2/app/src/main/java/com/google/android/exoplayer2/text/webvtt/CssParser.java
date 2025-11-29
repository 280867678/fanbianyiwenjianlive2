package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.webvtt.a */
/* loaded from: classes.dex */
final class CssParser {

    /* renamed from: a */
    private static final String f17509a = "background-color";

    /* renamed from: b */
    private static final String f17510b = "font-family";

    /* renamed from: c */
    private static final String f17511c = "font-weight";

    /* renamed from: d */
    private static final String f17512d = "text-decoration";

    /* renamed from: e */
    private static final String f17513e = "bold";

    /* renamed from: f */
    private static final String f17514f = "underline";

    /* renamed from: g */
    private static final String f17515g = "{";

    /* renamed from: h */
    private static final String f17516h = "}";

    /* renamed from: i */
    private static final String f17517i = "font-style";

    /* renamed from: j */
    private static final String f17518j = "italic";

    /* renamed from: k */
    private static final Pattern f17519k = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: l */
    private final ParsableByteArray f17520l = new ParsableByteArray();

    /* renamed from: m */
    private final StringBuilder f17521m = new StringBuilder();

    /* renamed from: a */
    public WebvttCssStyle m21075a(ParsableByteArray qVar) {
        this.f17521m.setLength(0);
        int d = qVar.m20189d();
        m21069c(qVar);
        this.f17520l.m20195a(qVar.f18482a, qVar.m20189d());
        this.f17520l.m20190c(d);
        String b = m21070b(this.f17520l, this.f17521m);
        if (b == null || !f17515g.equals(m21072a(this.f17520l, this.f17521m))) {
            return null;
        }
        WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
        m21076a(webvttCssStyle, b);
        String str = null;
        boolean z = false;
        while (!z) {
            int d2 = this.f17520l.m20189d();
            str = m21072a(this.f17520l, this.f17521m);
            boolean z2 = str == null || "}".equals(str);
            if (!z2) {
                this.f17520l.m20190c(d2);
                m21073a(this.f17520l, webvttCssStyle, this.f17521m);
            }
            z = z2;
        }
        if ("}".equals(str)) {
            return webvttCssStyle;
        }
        return null;
    }

    /* renamed from: b */
    private static String m21070b(ParsableByteArray qVar, StringBuilder sb) {
        m21071b(qVar);
        if (qVar.m20193b() < 5 || !"::cue".equals(qVar.m20186e(5))) {
            return null;
        }
        int d = qVar.m20189d();
        String a = m21072a(qVar, sb);
        if (a == null) {
            return null;
        }
        if (f17515g.equals(a)) {
            qVar.m20190c(d);
            return "";
        }
        String d2 = "(".equals(a) ? m21067d(qVar) : null;
        String a2 = m21072a(qVar, sb);
        if (!")".equals(a2) || a2 == null) {
            return null;
        }
        return d2;
    }

    /* renamed from: d */
    private static String m21067d(ParsableByteArray qVar) {
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        boolean z = false;
        while (d < c && !z) {
            d++;
            z = ((char) qVar.f18482a[d]) == ')';
        }
        return qVar.m20186e((d - 1) - qVar.m20189d()).trim();
    }

    /* renamed from: a */
    private static void m21073a(ParsableByteArray qVar, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m21071b(qVar);
        String d = m21066d(qVar, sb);
        if (!"".equals(d) && ":".equals(m21072a(qVar, sb))) {
            m21071b(qVar);
            String c = m21068c(qVar, sb);
            if (c != null && !"".equals(c)) {
                int d2 = qVar.m20189d();
                String a = m21072a(qVar, sb);
                if (!C1493g.f10006b.equals(a)) {
                    if ("}".equals(a)) {
                        qVar.m20190c(d2);
                    } else {
                        return;
                    }
                }
                if (TtmlNode.f17459z.equals(d)) {
                    webvttCssStyle.m21103a(ColorParser.m20287b(c));
                } else if (f17509a.equals(d)) {
                    webvttCssStyle.m21093b(ColorParser.m20287b(c));
                } else if (f17512d.equals(d)) {
                    if ("underline".equals(c)) {
                        webvttCssStyle.m21091b(true);
                    }
                } else if (f17510b.equals(d)) {
                    webvttCssStyle.m21086d(c);
                } else if (f17511c.equals(d)) {
                    if ("bold".equals(c)) {
                        webvttCssStyle.m21088c(true);
                    }
                } else if (f17517i.equals(d) && "italic".equals(c)) {
                    webvttCssStyle.m21085d(true);
                }
            }
        }
    }

    /* renamed from: b */
    static void m21071b(ParsableByteArray qVar) {
        boolean z = true;
        while (qVar.m20193b() > 0 && z) {
            z = m21065e(qVar) || m21064f(qVar);
        }
    }

    /* renamed from: a */
    static String m21072a(ParsableByteArray qVar, StringBuilder sb) {
        m21071b(qVar);
        if (qVar.m20193b() == 0) {
            return null;
        }
        String d = m21066d(qVar, sb);
        if (!"".equals(d)) {
            return d;
        }
        return "" + ((char) qVar.m20182h());
    }

    /* renamed from: e */
    private static boolean m21065e(ParsableByteArray qVar) {
        switch (m21074a(qVar, qVar.m20189d())) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
                qVar.m20188d(1);
                return true;
            default:
                return false;
        }
    }

    /* renamed from: c */
    static void m21069c(ParsableByteArray qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.m20202E()));
    }

    /* renamed from: a */
    private static char m21074a(ParsableByteArray qVar, int i) {
        return (char) qVar.f18482a[i];
    }

    /* renamed from: c */
    private static String m21068c(ParsableByteArray qVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int d = qVar.m20189d();
            String a = m21072a(qVar, sb);
            if (a == null) {
                return null;
            }
            if ("}".equals(a) || C1493g.f10006b.equals(a)) {
                qVar.m20190c(d);
                z = true;
            } else {
                sb2.append(a);
            }
        }
        return sb2.toString();
    }

    /* renamed from: f */
    private static boolean m21064f(ParsableByteArray qVar) {
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        byte[] bArr = qVar.f18482a;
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
                qVar.m20188d(c - qVar.m20189d());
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
    private static String m21066d(ParsableByteArray qVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        while (d < c && !z) {
            char c2 = (char) qVar.f18482a[d];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                d++;
                sb.append(c2);
            }
        }
        qVar.m20188d(d - qVar.m20189d());
        return sb.toString();
    }

    /* renamed from: a */
    private void m21076a(WebvttCssStyle webvttCssStyle, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = f17519k.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    webvttCssStyle.m21089c(matcher.group(1));
                }
                str = str.substring(0, indexOf);
            }
            String[] a = C2493ab.m20367a(str, "\\.");
            String str2 = a[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                webvttCssStyle.m21092b(str2.substring(0, indexOf2));
                webvttCssStyle.m21099a(str2.substring(indexOf2 + 1));
            } else {
                webvttCssStyle.m21092b(str2);
            }
            if (a.length > 1) {
                webvttCssStyle.m21095a((String[]) Arrays.copyOfRange(a, 1, a.length));
            }
        }
    }
}
