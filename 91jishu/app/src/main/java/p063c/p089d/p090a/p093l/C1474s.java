package p063c.p089d.p090a.p093l;

import java.text.DecimalFormat;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.l.s */
/* loaded from: classes.dex */
public final class C1474s {

    /* renamed from: a */
    public static final C1474s f6873a = new C1474s();

    /* renamed from: b */
    private static final DecimalFormat f6874b = new DecimalFormat("###,###,##0.00");

    /* renamed from: c */
    private static final DecimalFormat f6875c = new DecimalFormat("###,###,##0.##");

    private C1474s() {
    }

    /* renamed from: a */
    public static final String m20634a(String str) {
        return m20633b(true, str);
    }

    /* renamed from: b */
    private static final String m20633b(boolean z, String str) {
        double d;
        if (str == null) {
            return "";
        }
        try {
            d = Double.parseDouble(str);
        } catch (Exception unused) {
            d = 0.0d;
        }
        return m20630e(z, d);
    }

    /* renamed from: c */
    public static final String m20632c(Double d) {
        String m20630e;
        return (d == null || (m20630e = m20630e(true, d.doubleValue())) == null) ? "" : m20630e;
    }

    /* renamed from: d */
    public static final String m20631d(String str) {
        return str == null ? "" : m20634a(str);
    }

    /* renamed from: e */
    private static final String m20630e(boolean z, double d) {
        String format = (z ? f6874b : f6875c).format(d);
        C7261l.m1864d(format, "formatter.format(number)");
        return format;
    }
}
