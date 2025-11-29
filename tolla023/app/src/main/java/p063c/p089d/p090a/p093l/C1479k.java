package p063c.p089d.p090a.p093l;

import java.math.BigDecimal;
import java.text.DecimalFormat;

/* renamed from: c.d.a.l.k */
/* loaded from: classes.dex */
public class C1479k {
    /* renamed from: a */
    public static String m21678a(double d) {
        return new BigDecimal(new DecimalFormat("#.0").format(d)).stripTrailingZeros().toPlainString();
    }

    /* renamed from: b */
    public static String m21677b(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return "0K";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d2));
            return bigDecimal.setScale(2, 4).toPlainString() + "K";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d3));
            return bigDecimal2.setScale(2, 4).toPlainString() + "M";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d4));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d5);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }
}
