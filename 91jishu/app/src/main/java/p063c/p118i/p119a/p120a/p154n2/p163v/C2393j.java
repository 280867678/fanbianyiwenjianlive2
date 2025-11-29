package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.v.j */
/* loaded from: classes.dex */
public final class C2393j {

    /* renamed from: a */
    private static final Pattern f10193a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static Matcher m17794a(C2437b0 c2437b0) {
        String m17592p;
        while (true) {
            String m17592p2 = c2437b0.m17592p();
            if (m17592p2 != null) {
                if (f10193a.matcher(m17592p2).matches()) {
                    do {
                        m17592p = c2437b0.m17592p();
                        if (m17592p != null) {
                        }
                    } while (!m17592p.isEmpty());
                } else {
                    Matcher matcher = C2386h.f10167a.matcher(m17592p2);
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
    public static boolean m17793b(C2437b0 c2437b0) {
        String m17592p = c2437b0.m17592p();
        return m17592p != null && m17592p.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static float m17792c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: d */
    public static long m17791d(String str) {
        String[] m17426O0 = C2476p0.m17426O0(str, "\\.");
        long j = 0;
        for (String str2 : C2476p0.m17428N0(m17426O0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (m17426O0.length == 2) {
            j2 += Long.parseLong(m17426O0[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: e */
    public static void m17790e(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        if (!m17793b(c2437b0)) {
            c2437b0.m17609P(m17603e);
            String valueOf = String.valueOf(c2437b0.m17592p());
            throw new C1852h1(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
        }
    }
}
