package p063c.p118i.p119a.p120a.p126g2;

import android.util.Pair;
import java.util.Map;

/* renamed from: c.i.a.a.g2.m0 */
/* loaded from: classes.dex */
public final class C1816m0 {
    /* renamed from: a */
    private static long m19719a(Map<String, String> map, String str) {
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
    public static Pair<Long, Long> m19718b(AbstractC1841v abstractC1841v) {
        Map<String, String> mo19640e = abstractC1841v.mo19640e();
        if (mo19640e == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m19719a(mo19640e, "LicenseDurationRemaining")), Long.valueOf(m19719a(mo19640e, "PlaybackDurationRemaining")));
    }
}
