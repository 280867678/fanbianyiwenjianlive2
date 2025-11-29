package p063c.p089d.p090a.p093l;

import java.text.DecimalFormat;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.l.t */
/* loaded from: classes.dex */
public final class C1490t {

    /* renamed from: a */
    public static final C1490t f6880a = new C1490t();

    /* renamed from: b */
    private static final DecimalFormat f6881b = new DecimalFormat("###,###,##0.00");

    /* renamed from: c */
    private static final DecimalFormat f6882c = new DecimalFormat("###,###,##0.##");

    private C1490t() {
    }

    /* renamed from: a */
    public static final String m21648a(String str) {
        return m21647b(true, str);
    }

    /* renamed from: b */
    private static final String m21647b(boolean z, String str) {
        double d;
        if (str == null) {
            return "";
        }
        try {
            d = Double.parseDouble(str);
        } catch (Exception unused) {
            d = 0.0d;
        }
        return m21644e(z, d);
    }

    /* renamed from: c */
    public static final String m21646c(Double d) {
        String m21644e;
        return (d == null || (m21644e = m21644e(true, d.doubleValue())) == null) ? "" : m21644e;
    }

    /* renamed from: d */
    public static final String m21645d(String str) {
        return str == null ? "" : m21648a(str);
    }

    /* renamed from: e */
    private static final String m21644e(boolean z, double d) {
        String format = (z ? f6881b : f6882c).format(d);
        C7603l.m1981d(format, "formatter.format(number)");
        return format;
    }
}
