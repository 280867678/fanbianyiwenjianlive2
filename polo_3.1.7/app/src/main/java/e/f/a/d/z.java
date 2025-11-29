package e.f.a.d;

import e.e.a.a.d.c.k;
import java.math.BigDecimal;

/* compiled from: NumberUtil.java */
/* loaded from: classes.dex */
public class z {
    public static String a(int i2) {
        if (i2 < 0 || i2 >= 10) {
            return String.valueOf(i2);
        }
        return "0" + i2;
    }

    public static String a(int i2, int i3) {
        return a(String.valueOf(Math.max(i2, 0)), i3);
    }

    public static String a(String str, int i2) {
        double doubleValue = Double.valueOf(str).doubleValue();
        if (doubleValue >= 1.0E8d) {
            double d2 = doubleValue / 1.0E8d;
            if (i2 == 1) {
                return String.format("%.2f", Double.valueOf(d2)) + "亿";
            }
            return String.format("%.2f", Double.valueOf(d2)) + "y";
        } else if (doubleValue >= 10000.0d) {
            double d3 = doubleValue / 10000.0d;
            if (i2 == 1) {
                return String.format("%.2f", Double.valueOf(d3)) + "万";
            }
            return String.format("%.2f", Double.valueOf(d3)) + "w";
        } else if (doubleValue >= 1000.0d) {
            double d4 = doubleValue / 1000.0d;
            if (i2 == 1) {
                return String.format("%.2f", Double.valueOf(d4)) + "千";
            }
            return String.format("%.2f", Double.valueOf(d4)) + k.f8667d;
        } else {
            return ((int) doubleValue) + "";
        }
    }

    public static double a(double d2) {
        return BigDecimal.valueOf(d2).setScale(0, 4).doubleValue();
    }
}
