package com.google.android.exoplayer2.drm;

import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.n */
/* loaded from: classes.dex */
public final class WidevineUtil {

    /* renamed from: a */
    public static final String f15846a = "LicenseDurationRemaining";

    /* renamed from: b */
    public static final String f15847b = "PlaybackDurationRemaining";

    private WidevineUtil() {
    }

    /* renamed from: a */
    public static Pair<Long, Long> m25841a(DrmSession<?> drmSession) {
        Map<String, String> h = drmSession.mo25894h();
        if (h == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m25840a(h, f15846a)), Long.valueOf(m25840a(h, f15847b)));
    }

    /* renamed from: a */
    private static long m25840a(Map<String, String> map, String str) {
        if (map == null) {
            return C2423C.f15137b;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C2423C.f15137b;
        } catch (NumberFormatException unused) {
            return C2423C.f15137b;
        }
    }
}
