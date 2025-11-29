package p063c.p118i.p187c.p190y;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: c.i.c.y.j */
/* loaded from: classes.dex */
public class C2831j {
    /* renamed from: a */
    private static String m13683a(int i) {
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
    private static String m13684b(int i) {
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
    public static DateFormat m13685c(int i, int i2) {
        return new SimpleDateFormat(m13683a(i) + " " + m13684b(i2), Locale.US);
    }
}
