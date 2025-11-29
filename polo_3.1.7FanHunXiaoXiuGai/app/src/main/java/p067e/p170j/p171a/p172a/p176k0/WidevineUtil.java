package p067e.p170j.p171a.p172a.p176k0;

import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession;
import java.util.Map;

/* renamed from: e.j.a.a.k0.p */
/* loaded from: classes.dex */
public final class WidevineUtil {
    /* renamed from: a */
    public static Pair<Long, Long> m8440a(DrmSession<?> drmSession) {
        Map<String, String> a = drmSession.mo8456a();
        if (a == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m8439a(a, "LicenseDurationRemaining")), Long.valueOf(m8439a(a, "PlaybackDurationRemaining")));
    }

    /* renamed from: a */
    public static long m8439a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }
}
