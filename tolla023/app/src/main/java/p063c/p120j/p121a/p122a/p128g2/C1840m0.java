package p063c.p120j.p121a.p122a.p128g2;

import android.util.Pair;
import java.util.Map;

/* renamed from: c.j.a.a.g2.m0 */
/* loaded from: classes.dex */
public final class C1840m0 {
    /* renamed from: a */
    private static long m20726a(Map<String, String> map, String str) {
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
    public static Pair<Long, Long> m20725b(AbstractC1865v abstractC1865v) {
        Map<String, String> mo20647e = abstractC1865v.mo20647e();
        if (mo20647e == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m20726a(mo20647e, "LicenseDurationRemaining")), Long.valueOf(m20726a(mo20647e, "PlaybackDurationRemaining")));
    }
}
