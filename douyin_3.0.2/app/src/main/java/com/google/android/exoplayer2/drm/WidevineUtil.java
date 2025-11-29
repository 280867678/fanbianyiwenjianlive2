package com.google.android.exoplayer2.drm;

import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.n */
/* loaded from: classes.dex */
public final class WidevineUtil {

    /* renamed from: a */
    public static final String f13820a = "LicenseDurationRemaining";

    /* renamed from: b */
    public static final String f13821b = "PlaybackDurationRemaining";

    private WidevineUtil() {
    }

    /* renamed from: a */
    public static Pair<Long, Long> m23256a(DrmSession<?> drmSession) {
        Map<String, String> h = drmSession.mo23309h();
        if (h == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m23255a(h, f13820a)), Long.valueOf(m23255a(h, f13821b)));
    }

    /* renamed from: a */
    private static long m23255a(Map<String, String> map, String str) {
        if (map == null) {
            return C2061C.f13111b;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C2061C.f13111b;
        } catch (NumberFormatException unused) {
            return C2061C.f13111b;
        }
    }
}
