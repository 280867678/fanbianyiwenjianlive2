package p063c.p120j.p189c.p192y;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: c.j.c.y.j */
/* loaded from: classes.dex */
public class C2873j {
    /* renamed from: a */
    private static String m16927a(int i) {
        if (i != 0) {
            if (i == 1) {
                return "MMMM d, yyyy";
            }
            if (i == 2) {
                return "MMM d, yyyy";
            }
            if (i == 3) {
                return "M/d/yy";
            }
            throw new IllegalArgumentException("Unknown DateFormat style: " + i);
        }
        return "EEEE, MMMM d, yyyy";
    }

    /* renamed from: b */
    private static String m16926b(int i) {
        if (i == 0 || i == 1) {
            return "h:mm:ss a z";
        }
        if (i == 2) {
            return "h:mm:ss a";
        }
        if (i == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i);
    }

    /* renamed from: c */
    public static DateFormat m16925c(int i, int i2) {
        return new SimpleDateFormat(m16927a(i) + " " + m16926b(i2), Locale.US);
    }
}
