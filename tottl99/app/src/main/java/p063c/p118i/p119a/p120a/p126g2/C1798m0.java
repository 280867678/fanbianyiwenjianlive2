package p063c.p118i.p119a.p120a.p126g2;

import android.util.Pair;
import java.util.Map;

/* renamed from: c.i.a.a.g2.m0 */
/* loaded from: classes.dex */
public final class C1798m0 {
    /* renamed from: a */
    private static long m8643a(Map<String, String> map, String str) {
        if (map != null) {
            try {
                String str2 = map.get(str);
                if (str2 == null) {
                    return -9223372036854775807L;
                }
                return Long.parseLong(str2);
            } catch (NumberFormatException unused) {
                return -9223372036854775807L;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: b */
    public static Pair<Long, Long> m8644b(AbstractC1823v abstractC1823v) {
        Map<String, String> mo7470e = abstractC1823v.mo7470e();
        if (mo7470e == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m8643a(mo7470e, "LicenseDurationRemaining")), Long.valueOf(m8643a(mo7470e, "PlaybackDurationRemaining")));
    }
}
