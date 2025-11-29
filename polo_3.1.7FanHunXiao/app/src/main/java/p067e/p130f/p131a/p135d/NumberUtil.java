package p067e.p130f.p131a.p135d;

import java.math.BigDecimal;
import p067e.p119e.p120a.p121a.p123d.p124c.C4294k;

/* renamed from: e.f.a.d.z */
/* loaded from: classes.dex */
public class NumberUtil {
    /* renamed from: a */
    public static String m9068a(int i) {
        if (i < 0 || i >= 10) {
            return String.valueOf(i);
        }
        return "0" + i;
    }

    /* renamed from: a */
    public static String m9067a(int i, int i2) {
        return m9066a(String.valueOf(Math.max(i, 0)), i2);
    }

    /* renamed from: a */
    public static String m9066a(String str, int i) {
        double doubleValue = Double.valueOf(str).doubleValue();
        if (doubleValue >= 1.0E8d) {
            double d = doubleValue / 1.0E8d;
            if (i == 1) {
                return String.format("%.2f", Double.valueOf(d)) + "亿";
            }
            return String.format("%.2f", Double.valueOf(d)) + "y";
        } else if (doubleValue >= 10000.0d) {
            double d2 = doubleValue / 10000.0d;
            if (i == 1) {
                return String.format("%.2f", Double.valueOf(d2)) + "万";
            }
            return String.format("%.2f", Double.valueOf(d2)) + "w";
        } else if (doubleValue >= 1000.0d) {
            double d3 = doubleValue / 1000.0d;
            if (i == 1) {
                return String.format("%.2f", Double.valueOf(d3)) + "千";
            }
            return String.format("%.2f", Double.valueOf(d3)) + C4294k.f13136d;
        } else {
            return ((int) doubleValue) + "";
        }
    }

    /* renamed from: a */
    public static double m9069a(double d) {
        return BigDecimal.valueOf(d).setScale(0, 4).doubleValue();
    }
}
