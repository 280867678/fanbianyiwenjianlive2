package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.alipay.sdk.util.g;
import com.google.android.exoplayer2.text.ttml.b;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.e;
import com.google.android.exoplayer2.util.q;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: CssParser.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5420c = "background-color";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5421d = "font-family";
    private static final String e = "font-weight";
    private static final String f = "text-decoration";
    private static final String g = "bold";
    private static final String h = "underline";
    private static final String i = "{";
    private static final String j = "}";
    private static final String k = "font-style";
    private static final String l = "italic";
    private static final Pattern m = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: a  reason: collision with root package name */
    private final q f5422a = new q();

    /* renamed from: b  reason: collision with root package name */
    private final StringBuilder f5423b = new StringBuilder();

    static String b(q qVar, StringBuilder sb) {
        f(qVar);
        if (qVar.a() == 0) {
            return null;
        }
        String a2 = a(qVar, sb);
        if (!"".equals(a2)) {
            return a2;
        }
        return "" + ((char) qVar.x());
    }

    private static boolean c(q qVar) {
        char a2 = a(qVar, qVar.c());
        if (a2 != '\t' && a2 != '\n' && a2 != '\f' && a2 != '\r' && a2 != ' ') {
            return false;
        }
        qVar.f(1);
        return true;
    }

    private static String d(q qVar, StringBuilder sb) {
        f(qVar);
        if (qVar.a() < 5 || !"::cue".equals(qVar.b(5))) {
            return null;
        }
        int c2 = qVar.c();
        String b2 = b(qVar, sb);
        if (b2 == null) {
            return null;
        }
        if (i.equals(b2)) {
            qVar.e(c2);
            return "";
        }
        String d2 = "(".equals(b2) ? d(qVar) : null;
        String b3 = b(qVar, sb);
        if (!")".equals(b3) || b3 == null) {
            return null;
        }
        return d2;
    }

    static void e(q qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.k()));
    }

    static void f(q qVar) {
        while (true) {
            for (boolean z = true; qVar.a() > 0 && z; z = false) {
                if (c(qVar) || b(qVar)) {
                }
            }
            return;
        }
    }

    public WebvttCssStyle a(q qVar) {
        this.f5423b.setLength(0);
        int c2 = qVar.c();
        e(qVar);
        this.f5422a.a(qVar.f5683a, qVar.c());
        this.f5422a.e(c2);
        String d2 = d(this.f5422a, this.f5423b);
        if (d2 == null || !i.equals(b(this.f5422a, this.f5423b))) {
            return null;
        }
        WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
        a(webvttCssStyle, d2);
        String str = null;
        boolean z = false;
        while (!z) {
            int c3 = this.f5422a.c();
            str = b(this.f5422a, this.f5423b);
            boolean z2 = str == null || "}".equals(str);
            if (!z2) {
                this.f5422a.e(c3);
                a(this.f5422a, webvttCssStyle, this.f5423b);
            }
            z = z2;
        }
        if ("}".equals(str)) {
            return webvttCssStyle;
        }
        return null;
    }

    private static String c(q qVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int c2 = qVar.c();
            String b2 = b(qVar, sb);
            if (b2 == null) {
                return null;
            }
            if ("}".equals(b2) || g.f3193b.equals(b2)) {
                qVar.e(c2);
                z = true;
            } else {
                sb2.append(b2);
            }
        }
        return sb2.toString();
    }

    private static boolean b(q qVar) {
        int c2 = qVar.c();
        int d2 = qVar.d();
        byte[] bArr = qVar.f5683a;
        if (c2 + 2 > d2) {
            return false;
        }
        int i2 = c2 + 1;
        if (bArr[c2] != 47) {
            return false;
        }
        int i3 = i2 + 1;
        if (bArr[i2] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= d2) {
                qVar.f(d2 - qVar.c());
                return true;
            } else if (((char) bArr[i3]) == '*' && ((char) bArr[i4]) == '/') {
                i3 = i4 + 1;
                d2 = i3;
            } else {
                i3 = i4;
            }
        }
    }

    private static String d(q qVar) {
        int c2 = qVar.c();
        int d2 = qVar.d();
        boolean z = false;
        while (c2 < d2 && !z) {
            c2++;
            z = ((char) qVar.f5683a[c2]) == ')';
        }
        return qVar.b((c2 - 1) - qVar.c()).trim();
    }

    private static void a(q qVar, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        f(qVar);
        String a2 = a(qVar, sb);
        if (!"".equals(a2) && ":".equals(b(qVar, sb))) {
            f(qVar);
            String c2 = c(qVar, sb);
            if (c2 != null && !"".equals(c2)) {
                int c3 = qVar.c();
                String b2 = b(qVar, sb);
                if (!g.f3193b.equals(b2)) {
                    if ("}".equals(b2)) {
                        qVar.e(c3);
                    } else {
                        return;
                    }
                }
                if (b.K.equals(a2)) {
                    webvttCssStyle.b(e.a(c2));
                } else if (f5420c.equals(a2)) {
                    webvttCssStyle.a(e.a(c2));
                } else if (f.equals(a2)) {
                    if ("underline".equals(c2)) {
                        webvttCssStyle.d(true);
                    }
                } else if (f5421d.equals(a2)) {
                    webvttCssStyle.a(c2);
                } else if (e.equals(a2)) {
                    if ("bold".equals(c2)) {
                        webvttCssStyle.a(true);
                    }
                } else if (k.equals(a2) && "italic".equals(c2)) {
                    webvttCssStyle.b(true);
                }
            }
        }
    }

    private static char a(q qVar, int i2) {
        return (char) qVar.f5683a[i2];
    }

    private static String a(q qVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int c2 = qVar.c();
        int d2 = qVar.d();
        while (c2 < d2 && !z) {
            char c3 = (char) qVar.f5683a[c2];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z = true;
            } else {
                c2++;
                sb.append(c3);
            }
        }
        qVar.f(c2 - qVar.c());
        return sb.toString();
    }

    private void a(WebvttCssStyle webvttCssStyle, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = m.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    webvttCssStyle.d(matcher.group(1));
                }
                str = str.substring(0, indexOf);
            }
            String[] a2 = b0.a(str, "\\.");
            String str2 = a2[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                webvttCssStyle.c(str2.substring(0, indexOf2));
                webvttCssStyle.b(str2.substring(indexOf2 + 1));
            } else {
                webvttCssStyle.c(str2);
            }
            if (a2.length > 1) {
                webvttCssStyle.a((String[]) Arrays.copyOfRange(a2, 1, a2.length));
            }
        }
    }
}
