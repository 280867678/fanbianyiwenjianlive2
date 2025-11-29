package com.google.android.exoplayer2.drm;

import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.n */
/* loaded from: classes4.dex */
public final class C6086n {

    /* renamed from: a */
    public static final String f17964a = "LicenseDurationRemaining";

    /* renamed from: b */
    public static final String f17965b = "PlaybackDurationRemaining";

    private C6086n() {
    }

    /* renamed from: a */
    public static Pair<Long, Long> m50621a(DrmSession<?> drmSession) {
        Map<String, String> h = drmSession.mo50672h();
        if (h == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m50620a(h, f17964a)), Long.valueOf(m50620a(h, f17965b)));
    }

    /* renamed from: a */
    private static long m50620a(Map<String, String> map, String str) {
        if (map == null) {
            return C6011c.f17743b;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C6011c.f17743b;
        } catch (NumberFormatException unused) {
            return C6011c.f17743b;
        }
    }
}
