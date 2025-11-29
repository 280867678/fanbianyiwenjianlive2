package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.v.j */
/* loaded from: classes.dex */
public final class C2375j {

    /* renamed from: a */
    private static final Pattern f10187a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static Matcher m11488a(C2419b0 c2419b0) {
        String mo8882p;
        while (true) {
            String mo8882p2 = c2419b0.mo8882p();
            if (mo8882p2 != null) {
                if (f10187a.matcher(mo8882p2).matches()) {
                    do {
                        mo8882p = c2419b0.mo8882p();
                        if (mo8882p != null) {
                        }
                    } while (!mo8882p.isEmpty());
                } else {
                    Matcher matcher = C2368h.f10161a.matcher(mo8882p2);
                    if (matcher.matches()) {
                        return matcher;
                    }
                }
            } else {
                return null;
            }
        }
    }

    /* renamed from: b */
    public static boolean m11489b(C2419b0 c2419b0) {
        String mo8882p = c2419b0.mo8882p();
        return mo8882p != null && mo8882p.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static float m11490c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: d */
    public static long m11491d(String str) {
        String[] m11923O0 = C2458p0.m11923O0(str, "\\.");
        long j = 0;
        for (String str2 : C2458p0.m11921N0(m11923O0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (m11923O0.length == 2) {
            j2 += Long.parseLong(m11923O0[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: e */
    public static void m11492e(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        if (!m11489b(c2419b0)) {
            c2419b0.mo8865P(mo8871e);
            String valueOf = String.valueOf(c2419b0.mo8882p());
            throw new C1834h1(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
        }
    }
}
