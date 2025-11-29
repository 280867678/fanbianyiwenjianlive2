package p063c.p120j.p121a.p122a.p156n2.p165v;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.v.j */
/* loaded from: classes.dex */
public final class C2417j {

    /* renamed from: a */
    private static final Pattern f10221a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static Matcher m18801a(C2461b0 c2461b0) {
        String m18599p;
        while (true) {
            String m18599p2 = c2461b0.m18599p();
            if (m18599p2 != null) {
                if (f10221a.matcher(m18599p2).matches()) {
                    do {
                        m18599p = c2461b0.m18599p();
                        if (m18599p != null) {
                        }
                    } while (!m18599p.isEmpty());
                } else {
                    Matcher matcher = C2410h.f10195a.matcher(m18599p2);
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
    public static boolean m18800b(C2461b0 c2461b0) {
        String m18599p = c2461b0.m18599p();
        return m18599p != null && m18599p.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static float m18799c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: d */
    public static long m18798d(String str) {
        String[] m18433O0 = C2500p0.m18433O0(str, "\\.");
        long j = 0;
        for (String str2 : C2500p0.m18435N0(m18433O0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (m18433O0.length == 2) {
            j2 += Long.parseLong(m18433O0[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: e */
    public static void m18797e(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        if (!m18800b(c2461b0)) {
            c2461b0.m18616P(m18610e);
            String valueOf = String.valueOf(c2461b0.m18599p());
            throw new C1876h1(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
        }
    }
}
