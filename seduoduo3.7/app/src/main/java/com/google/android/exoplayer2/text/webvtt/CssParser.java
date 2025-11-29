package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class CssParser {

    /* renamed from: a */
    public static final Pattern f18363a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: b */
    public final ParsableByteArray f18364b = new ParsableByteArray();

    /* renamed from: c */
    public final StringBuilder f18365c = new StringBuilder();

    /* renamed from: a */
    public static void m26698a(ParsableByteArray parsableByteArray, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m26689f(parsableByteArray);
        String a = m26697a(parsableByteArray, sb);
        if (!"".equals(a) && ":".equals(m26695b(parsableByteArray, sb))) {
            m26689f(parsableByteArray);
            String c = m26693c(parsableByteArray, sb);
            if (c != null && !"".equals(c)) {
                int d = parsableByteArray.m25504d();
                String b = m26695b(parsableByteArray, sb);
                if (!";".equals(b)) {
                    if ("}".equals(b)) {
                        parsableByteArray.m25499f(d);
                    } else {
                        return;
                    }
                }
                if ("color".equals(a)) {
                    webvttCssStyle.m26679b(ColorParser.m25693a(c));
                } else if ("background-color".equals(a)) {
                    webvttCssStyle.m26686a(ColorParser.m25693a(c));
                } else {
                    boolean z = true;
                    if ("ruby-position".equals(a)) {
                        if ("over".equals(c)) {
                            webvttCssStyle.m26675c(1);
                        } else if ("under".equals(c)) {
                            webvttCssStyle.m26675c(2);
                        }
                    } else if ("text-combine-upright".equals(a)) {
                        if (!"all".equals(c) && !c.startsWith("digits")) {
                            z = false;
                        }
                        webvttCssStyle.m26677b(z);
                    } else if ("text-decoration".equals(a)) {
                        if ("underline".equals(c)) {
                            webvttCssStyle.m26670d(true);
                        }
                    } else if ("font-family".equals(a)) {
                        webvttCssStyle.m26684a(c);
                    } else if ("font-weight".equals(a)) {
                        if ("bold".equals(c)) {
                            webvttCssStyle.m26682a(true);
                        }
                    } else if ("font-style".equals(a) && "italic".equals(c)) {
                        webvttCssStyle.m26673c(true);
                    }
                }
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public static String m26695b(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m26689f(parsableByteArray);
        if (parsableByteArray.m25516a() == 0) {
            return null;
        }
        String a = m26697a(parsableByteArray, sb);
        if (!"".equals(a)) {
            return a;
        }
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append((char) parsableByteArray.m25481w());
        return sb2.toString();
    }

    @Nullable
    /* renamed from: d */
    public static String m26691d(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m26689f(parsableByteArray);
        if (parsableByteArray.m25516a() < 5 || !"::cue".equals(parsableByteArray.m25505c(5))) {
            return null;
        }
        int d = parsableByteArray.m25504d();
        String b = m26695b(parsableByteArray, sb);
        if (b == null) {
            return null;
        }
        if ("{".equals(b)) {
            parsableByteArray.m25499f(d);
            return "";
        }
        String d2 = "(".equals(b) ? m26692d(parsableByteArray) : null;
        if (!")".equals(m26695b(parsableByteArray, sb))) {
            return null;
        }
        return d2;
    }

    /* renamed from: e */
    public static void m26690e(ParsableByteArray parsableByteArray) {
        do {
        } while (!TextUtils.isEmpty(parsableByteArray.m25492l()));
    }

    /* renamed from: f */
    public static void m26689f(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z = true; parsableByteArray.m25516a() > 0 && z; z = false) {
                if (m26696b(parsableByteArray) || m26700a(parsableByteArray)) {
                }
            }
            return;
        }
    }

    /* renamed from: c */
    public List<WebvttCssStyle> m26694c(ParsableByteArray parsableByteArray) {
        this.f18365c.setLength(0);
        int d = parsableByteArray.m25504d();
        m26690e(parsableByteArray);
        this.f18364b.m25510a(parsableByteArray.m25506c(), parsableByteArray.m25504d());
        this.f18364b.m25499f(d);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String d2 = m26691d(this.f18364b, this.f18365c);
            if (d2 == null || !"{".equals(m26695b(this.f18364b, this.f18365c))) {
                return arrayList;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            m26701a(webvttCssStyle, d2);
            String str = null;
            boolean z = false;
            while (!z) {
                int d3 = this.f18364b.m25504d();
                str = m26695b(this.f18364b, this.f18365c);
                boolean z2 = str == null || "}".equals(str);
                if (!z2) {
                    this.f18364b.m25499f(d3);
                    m26698a(this.f18364b, webvttCssStyle, this.f18365c);
                }
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
    }

    /* renamed from: b */
    public static boolean m26696b(ParsableByteArray parsableByteArray) {
        char a = m26699a(parsableByteArray, parsableByteArray.m25504d());
        if (a != '\t' && a != '\n' && a != '\f' && a != '\r' && a != ' ') {
            return false;
        }
        parsableByteArray.m25497g(1);
        return true;
    }

    /* renamed from: d */
    public static String m26692d(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        boolean z = false;
        while (d < e && !z) {
            d++;
            z = ((char) parsableByteArray.m25506c()[d]) == ')';
        }
        return parsableByteArray.m25505c((d - 1) - parsableByteArray.m25504d()).trim();
    }

    @Nullable
    /* renamed from: c */
    public static String m26693c(ParsableByteArray parsableByteArray, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int d = parsableByteArray.m25504d();
            String b = m26695b(parsableByteArray, sb);
            if (b == null) {
                return null;
            }
            if ("}".equals(b) || ";".equals(b)) {
                parsableByteArray.m25499f(d);
                z = true;
            } else {
                sb2.append(b);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static char m26699a(ParsableByteArray parsableByteArray, int i) {
        return (char) parsableByteArray.m25506c()[i];
    }

    /* renamed from: a */
    public static boolean m26700a(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        byte[] c = parsableByteArray.m25506c();
        if (d + 2 > e) {
            return false;
        }
        int i = d + 1;
        if (c[d] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (c[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= e) {
                parsableByteArray.m25497g(e - parsableByteArray.m25504d());
                return true;
            } else if (((char) c[i2]) == '*' && ((char) c[i3]) == '/') {
                i2 = i3 + 1;
                e = i2;
            } else {
                i2 = i3;
            }
        }
    }

    /* renamed from: a */
    public static String m26697a(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        while (d < e && !z) {
            char c = (char) parsableByteArray.m25506c()[d];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                d++;
                sb.append(c);
            }
        }
        parsableByteArray.m25497g(d - parsableByteArray.m25504d());
        return sb.toString();
    }

    /* renamed from: a */
    public final void m26701a(WebvttCssStyle webvttCssStyle, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = f18363a.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    Assertions.m25717a(group);
                    webvttCssStyle.m26671d(group);
                }
                str = str.substring(0, indexOf);
            }
            String[] a = Util.m25330a(str, "\\.");
            String str2 = a[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                webvttCssStyle.m26674c(str2.substring(0, indexOf2));
                webvttCssStyle.m26678b(str2.substring(indexOf2 + 1));
            } else {
                webvttCssStyle.m26674c(str2);
            }
            if (a.length > 1) {
                webvttCssStyle.m26681a((String[]) Util.m25311a(a, 1, a.length));
            }
        }
    }
}
