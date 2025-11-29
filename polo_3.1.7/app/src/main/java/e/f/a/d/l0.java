package e.f.a.d;

import android.support.v4.util.TimeUtils;

/* compiled from: TimeUtil.java */
/* loaded from: classes.dex */
public class l0 {
    public static String a(long j) {
        if (j <= 0) {
            return "00:00";
        }
        int i2 = (int) (j / 60);
        if (i2 < 60) {
            int i3 = (int) (j % 60);
            return a(i2) + ":" + a(i3);
        }
        int i4 = i2 / 60;
        if (i4 > 99) {
            return "99:59:59";
        }
        int i5 = i2 % 60;
        int i6 = (int) ((j - (i4 * TimeUtils.SECONDS_PER_HOUR)) - (i5 * 60));
        return a(i4) + ":" + a(i5) + ":" + a(i6);
    }

    public static String a(int i2) {
        if (i2 < 0 || i2 >= 10) {
            return "" + i2;
        }
        return "0" + i2;
    }
}
