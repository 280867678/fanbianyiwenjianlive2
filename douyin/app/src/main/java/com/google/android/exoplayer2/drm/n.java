package com.google.android.exoplayer2.drm;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.util.Map;

/* compiled from: WidevineUtil.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4609a = "LicenseDurationRemaining";

    /* renamed from: b  reason: collision with root package name */
    public static final String f4610b = "PlaybackDurationRemaining";

    private n() {
    }

    public static Pair<Long, Long> a(DrmSession<?> drmSession) {
        Map<String, String> a2 = drmSession.a();
        if (a2 == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(a2, f4609a)), Long.valueOf(a(a2, f4610b)));
    }

    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return C.f4435b;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C.f4435b;
        } catch (NumberFormatException unused) {
            return C.f4435b;
        }
    }
}
