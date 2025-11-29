package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ColorParser;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.s.a */
/* loaded from: classes.dex */
public final class CssParser {

    /* renamed from: c */
    public static final Pattern f15996c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: a */
    public final ParsableByteArray f15997a = new ParsableByteArray();

    /* renamed from: b */
    public final StringBuilder f15998b = new StringBuilder();

    /* renamed from: b */
    public static String m6759b(ParsableByteArray vVar, StringBuilder sb) {
        m6753f(vVar);
        if (vVar.m6129a() == 0) {
            return null;
        }
        String a = m6761a(vVar, sb);
        if (!"".equals(a)) {
            return a;
        }
        return "" + ((char) vVar.m6098u());
    }

    /* renamed from: c */
    public static boolean m6758c(ParsableByteArray vVar) {
        char a = m6763a(vVar, vVar.m6120c());
        if (a != '\t' && a != '\n' && a != '\f' && a != '\r' && a != ' ') {
            return false;
        }
        vVar.m6113f(1);
        return true;
    }

    /* renamed from: d */
    public static String m6755d(ParsableByteArray vVar, StringBuilder sb) {
        m6753f(vVar);
        if (vVar.m6129a() < 5 || !"::cue".equals(vVar.m6121b(5))) {
            return null;
        }
        int c = vVar.m6120c();
        String b = m6759b(vVar, sb);
        if (b == null) {
            return null;
        }
        if ("{".equals(b)) {
            vVar.m6115e(c);
            return "";
        }
        String d = "(".equals(b) ? m6756d(vVar) : null;
        String b2 = m6759b(vVar, sb);
        if (!")".equals(b2) || b2 == null) {
            return null;
        }
        return d;
    }

    /* renamed from: e */
    public static void m6754e(ParsableByteArray vVar) {
        do {
        } while (!TextUtils.isEmpty(vVar.m6108k()));
    }

    /* renamed from: f */
    public static void m6753f(ParsableByteArray vVar) {
        while (true) {
            for (boolean z = true; vVar.m6129a() > 0 && z; z = false) {
                if (m6758c(vVar) || m6760b(vVar)) {
                }
            }
            return;
        }
    }

    /* renamed from: a */
    public WebvttCssStyle m6764a(ParsableByteArray vVar) {
        this.f15998b.setLength(0);
        int c = vVar.m6120c();
        m6754e(vVar);
        this.f15997a.m6124a(vVar.f16474a, vVar.m6120c());
        this.f15997a.m6115e(c);
        String d = m6755d(this.f15997a, this.f15998b);
        if (d == null || !"{".equals(m6759b(this.f15997a, this.f15998b))) {
            return null;
        }
        WebvttCssStyle dVar = new WebvttCssStyle();
        m6765a(dVar, d);
        String str = null;
        boolean z = false;
        while (!z) {
            int c2 = this.f15997a.m6120c();
            str = m6759b(this.f15997a, this.f15998b);
            boolean z2 = str == null || "}".equals(str);
            if (!z2) {
                this.f15997a.m6115e(c2);
                m6762a(this.f15997a, dVar, this.f15998b);
            }
            z = z2;
        }
        if ("}".equals(str)) {
            return dVar;
        }
        return null;
    }

    /* renamed from: c */
    public static String m6757c(ParsableByteArray vVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int c = vVar.m6120c();
            String b = m6759b(vVar, sb);
            if (b == null) {
                return null;
            }
            if ("}".equals(b) || ";".equals(b)) {
                vVar.m6115e(c);
                z = true;
            } else {
                sb2.append(b);
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static boolean m6760b(ParsableByteArray vVar) {
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        byte[] bArr = vVar.f16474a;
        if (c + 2 > d) {
            return false;
        }
        int i = c + 1;
        if (bArr[c] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (bArr[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= d) {
                vVar.m6113f(d - vVar.m6120c());
                return true;
            } else if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                i2 = i3 + 1;
                d = i2;
            } else {
                i2 = i3;
            }
        }
    }

    /* renamed from: d */
    public static String m6756d(ParsableByteArray vVar) {
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        boolean z = false;
        while (c < d && !z) {
            c++;
            z = ((char) vVar.f16474a[c]) == ')';
        }
        return vVar.m6121b((c - 1) - vVar.m6120c()).trim();
    }

    /* renamed from: a */
    public static void m6762a(ParsableByteArray vVar, WebvttCssStyle dVar, StringBuilder sb) {
        m6753f(vVar);
        String a = m6761a(vVar, sb);
        if (!"".equals(a) && ":".equals(m6759b(vVar, sb))) {
            m6753f(vVar);
            String c = m6757c(vVar, sb);
            if (c != null && !"".equals(c)) {
                int c2 = vVar.m6120c();
                String b = m6759b(vVar, sb);
                if (!";".equals(b)) {
                    if ("}".equals(b)) {
                        vVar.m6115e(c2);
                    } else {
                        return;
                    }
                }
                if ("color".equals(a)) {
                    dVar.m6743b(ColorParser.m6290a(c));
                } else if ("background-color".equals(a)) {
                    dVar.m6750a(ColorParser.m6290a(c));
                } else if ("text-decoration".equals(a)) {
                    if ("underline".equals(c)) {
                        dVar.m6738c(true);
                    }
                } else if ("font-family".equals(a)) {
                    dVar.m6748a(c);
                } else if ("font-weight".equals(a)) {
                    if ("bold".equals(c)) {
                        dVar.m6746a(true);
                    }
                } else if ("font-style".equals(a) && "italic".equals(c)) {
                    dVar.m6741b(true);
                }
            }
        }
    }

    /* renamed from: a */
    public static char m6763a(ParsableByteArray vVar, int i) {
        return (char) vVar.f16474a[i];
    }

    /* renamed from: a */
    public static String m6761a(ParsableByteArray vVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        while (c < d && !z) {
            char c2 = (char) vVar.f16474a[c];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                c++;
                sb.append(c2);
            }
        }
        vVar.m6113f(c - vVar.m6120c());
        return sb.toString();
    }

    /* renamed from: a */
    public final void m6765a(WebvttCssStyle dVar, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = f15996c.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    dVar.m6736d(matcher.group(1));
                }
                str = str.substring(0, indexOf);
            }
            String[] a = C4643i0.m6260a(str, "\\.");
            String str2 = a[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                dVar.m6739c(str2.substring(0, indexOf2));
                dVar.m6742b(str2.substring(indexOf2 + 1));
            } else {
                dVar.m6739c(str2);
            }
            if (a.length > 1) {
                dVar.m6745a((String[]) Arrays.copyOfRange(a, 1, a.length));
            }
        }
    }
}
