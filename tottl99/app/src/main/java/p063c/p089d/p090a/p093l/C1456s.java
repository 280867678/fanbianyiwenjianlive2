package p063c.p089d.p090a.p093l;

import java.text.DecimalFormat;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.s */
/* loaded from: classes.dex */
public final class C1456s {

    /* renamed from: a */
    public static final C1456s f6867a = new C1456s();

    /* renamed from: b */
    private static final DecimalFormat f6868b = new DecimalFormat("###,###,##0.00");

    /* renamed from: c */
    private static final DecimalFormat f6869c = new DecimalFormat("###,###,##0.##");

    private C1456s() {
    }

    /* renamed from: a */
    public static final String m7411a(String str) {
        return m7412b(true, str);
    }

    /* renamed from: b */
    private static final String m7412b(boolean z, String str) {
        double d;
        if (str == null) {
            return "";
        }
        try {
            d = Double.parseDouble(str);
        } catch (Exception unused) {
            d = 0.0d;
        }
        return m7415e(z, d);
    }

    /* renamed from: c */
    public static final String m7413c(Double d) {
        String m7415e;
        return (d == null || (m7415e = m7415e(true, d.doubleValue())) == null) ? "" : m7415e;
    }

    /* renamed from: d */
    public static final String m7414d(String str) {
        return str == null ? "" : m7411a(str);
    }

    /* renamed from: e */
    private static final String m7415e(boolean z, double d) {
        String format = (z ? f6868b : f6869c).format(d);
        C7234l.m30616d(format, "formatter.format(number)");
        return format;
    }
}
