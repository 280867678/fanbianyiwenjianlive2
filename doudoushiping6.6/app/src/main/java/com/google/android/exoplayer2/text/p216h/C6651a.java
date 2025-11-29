package com.google.android.exoplayer2.text.p216h;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6819e;
import com.google.android.exoplayer2.util.C6836r;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.h.a */
/* loaded from: classes4.dex */
final class C6651a {

    /* renamed from: a */
    private static final String f21607a = "background-color";

    /* renamed from: b */
    private static final String f21608b = "font-family";

    /* renamed from: c */
    private static final String f21609c = "font-weight";

    /* renamed from: d */
    private static final String f21610d = "text-decoration";

    /* renamed from: e */
    private static final String f21611e = "bold";

    /* renamed from: f */
    private static final String f21612f = "underline";

    /* renamed from: g */
    private static final String f21613g = "{";

    /* renamed from: h */
    private static final String f21614h = "}";

    /* renamed from: i */
    private static final String f21615i = "font-style";

    /* renamed from: j */
    private static final String f21616j = "italic";

    /* renamed from: k */
    private static final Pattern f21617k = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: l */
    private final C6836r f21618l = new C6836r();

    /* renamed from: m */
    private final StringBuilder f21619m = new StringBuilder();

    /* renamed from: a */
    public C6654d m48539a(C6836r rVar) {
        this.f21619m.setLength(0);
        int d = rVar.m47595d();
        m48533c(rVar);
        this.f21618l.m47601a(rVar.f22633a, rVar.m47595d());
        this.f21618l.m47596c(d);
        String b = m48534b(this.f21618l, this.f21619m);
        if (b == null || !f21613g.equals(m48536a(this.f21618l, this.f21619m))) {
            return null;
        }
        C6654d dVar = new C6654d();
        m48540a(dVar, b);
        String str = null;
        boolean z = false;
        while (!z) {
            int d2 = this.f21618l.m47595d();
            str = m48536a(this.f21618l, this.f21619m);
            boolean z2 = str == null || "}".equals(str);
            if (!z2) {
                this.f21618l.m47596c(d2);
                m48537a(this.f21618l, dVar, this.f21619m);
            }
            z = z2;
        }
        if ("}".equals(str)) {
            return dVar;
        }
        return null;
    }

    /* renamed from: b */
    private static String m48534b(C6836r rVar, StringBuilder sb) {
        m48535b(rVar);
        if (rVar.m47599b() < 5 || !"::cue".equals(rVar.m47592e(5))) {
            return null;
        }
        int d = rVar.m47595d();
        String a = m48536a(rVar, sb);
        if (a == null) {
            return null;
        }
        if (f21613g.equals(a)) {
            rVar.m47596c(d);
            return "";
        }
        String d2 = "(".equals(a) ? m48531d(rVar) : null;
        String a2 = m48536a(rVar, sb);
        if (!")".equals(a2) || a2 == null) {
            return null;
        }
        return d2;
    }

    /* renamed from: d */
    private static String m48531d(C6836r rVar) {
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        boolean z = false;
        while (d < c && !z) {
            d++;
            z = ((char) rVar.f22633a[d]) == ')';
        }
        return rVar.m47592e((d - 1) - rVar.m47595d()).trim();
    }

    /* renamed from: a */
    private static void m48537a(C6836r rVar, C6654d dVar, StringBuilder sb) {
        m48535b(rVar);
        String d = m48530d(rVar, sb);
        if (!"".equals(d) && C16737c.f52579I.equals(m48536a(rVar, sb))) {
            m48535b(rVar);
            String c = m48532c(rVar, sb);
            if (c != null && !"".equals(c)) {
                int d2 = rVar.m47595d();
                String a = m48536a(rVar, sb);
                if (!C2794j.f5764b.equals(a)) {
                    if ("}".equals(a)) {
                        rVar.m47596c(d2);
                    } else {
                        return;
                    }
                }
                if (C6639b.f21530z.equals(d)) {
                    dVar.m48523a(C6819e.m47695b(c));
                } else if (f21607a.equals(d)) {
                    dVar.m48513b(C6819e.m47695b(c));
                } else if (f21610d.equals(d)) {
                    if ("underline".equals(c)) {
                        dVar.m48511b(true);
                    }
                } else if (f21608b.equals(d)) {
                    dVar.m48506d(c);
                } else if (f21609c.equals(d)) {
                    if ("bold".equals(c)) {
                        dVar.m48508c(true);
                    }
                } else if (f21615i.equals(d) && "italic".equals(c)) {
                    dVar.m48505d(true);
                }
            }
        }
    }

    /* renamed from: b */
    static void m48535b(C6836r rVar) {
        while (true) {
            for (boolean z = true; rVar.m47599b() > 0 && z; z = false) {
                if (m48529e(rVar) || m48528f(rVar)) {
                }
            }
            return;
        }
    }

    /* renamed from: a */
    static String m48536a(C6836r rVar, StringBuilder sb) {
        m48535b(rVar);
        if (rVar.m47599b() == 0) {
            return null;
        }
        String d = m48530d(rVar, sb);
        if (!"".equals(d)) {
            return d;
        }
        return "" + ((char) rVar.m47588h());
    }

    /* renamed from: e */
    private static boolean m48529e(C6836r rVar) {
        char a = m48538a(rVar, rVar.m47595d());
        if (a != '\t' && a != '\n' && a != '\f' && a != '\r' && a != ' ') {
            return false;
        }
        rVar.m47594d(1);
        return true;
    }

    /* renamed from: c */
    static void m48533c(C6836r rVar) {
        do {
        } while (!TextUtils.isEmpty(rVar.m47608E()));
    }

    /* renamed from: a */
    private static char m48538a(C6836r rVar, int i) {
        return (char) rVar.f22633a[i];
    }

    /* renamed from: c */
    private static String m48532c(C6836r rVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int d = rVar.m47595d();
            String a = m48536a(rVar, sb);
            if (a == null) {
                return null;
            }
            if ("}".equals(a) || C2794j.f5764b.equals(a)) {
                rVar.m47596c(d);
                z = true;
            } else {
                sb2.append(a);
            }
        }
        return sb2.toString();
    }

    /* renamed from: f */
    private static boolean m48528f(C6836r rVar) {
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        byte[] bArr = rVar.f22633a;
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
                rVar.m47594d(c - rVar.m47595d());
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
    private static String m48530d(C6836r rVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        while (d < c && !z) {
            char c2 = (char) rVar.f22633a[d];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                d++;
                sb.append(c2);
            }
        }
        rVar.m47594d(d - rVar.m47595d());
        return sb.toString();
    }

    /* renamed from: a */
    private void m48540a(C6654d dVar, String str) {
        if (!"".equals(str)) {
            int indexOf = str.indexOf(91);
            if (indexOf != -1) {
                Matcher matcher = f21617k.matcher(str.substring(indexOf));
                if (matcher.matches()) {
                    dVar.m48509c(matcher.group(1));
                }
                str = str.substring(0, indexOf);
            }
            String[] a = C6812ad.m47775a(str, "\\.");
            String str2 = a[0];
            int indexOf2 = str2.indexOf(35);
            if (indexOf2 != -1) {
                dVar.m48512b(str2.substring(0, indexOf2));
                dVar.m48519a(str2.substring(indexOf2 + 1));
            } else {
                dVar.m48512b(str2);
            }
            if (a.length > 1) {
                dVar.m48515a((String[]) Arrays.copyOfRange(a, 1, a.length));
            }
        }
    }
}
