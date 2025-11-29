package p067e.p130f.p131a.p135d;

import android.support.p001v4.util.TimeUtils;

/* renamed from: e.f.a.d.l0 */
/* loaded from: classes.dex */
public class TimeUtil {
    /* renamed from: a */
    public static String m9111a(long j) {
        if (j <= 0) {
            return "00:00";
        }
        int i = (int) (j / 60);
        if (i < 60) {
            int i2 = (int) (j % 60);
            return m9112a(i) + ":" + m9112a(i2);
        }
        int i3 = i / 60;
        if (i3 > 99) {
            return "99:59:59";
        }
        int i4 = i % 60;
        int i5 = (int) ((j - (i3 * TimeUtils.SECONDS_PER_HOUR)) - (i4 * 60));
        return m9112a(i3) + ":" + m9112a(i4) + ":" + m9112a(i5);
    }

    /* renamed from: a */
    public static String m9112a(int i) {
        if (i < 0 || i >= 10) {
            return "" + i;
        }
        return "0" + i;
    }
}
