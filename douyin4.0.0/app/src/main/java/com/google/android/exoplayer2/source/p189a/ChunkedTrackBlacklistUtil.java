package com.google.android.exoplayer2.source.p189a;

import android.util.Log;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.source.a.h */
/* loaded from: classes.dex */
public final class ChunkedTrackBlacklistUtil {

    /* renamed from: a */
    public static final long f17843a = 60000;

    /* renamed from: b */
    private static final String f17844b = "ChunkedTrackBlacklist";

    /* renamed from: a */
    public static boolean m24751a(TrackSelection fVar, int i, Exception exc) {
        return m24750a(fVar, i, exc, 60000L);
    }

    /* renamed from: a */
    public static boolean m24750a(TrackSelection fVar, int i, Exception exc, long j) {
        if (!m24749a(exc)) {
            return false;
        }
        boolean a = fVar.mo23497a(i, j);
        int i2 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        if (a) {
            Log.w(f17844b, "Blacklisted: duration=" + j + ", responseCode=" + i2 + ", format=" + fVar.mo23498a(i));
        } else {
            Log.w(f17844b, "Blacklisting failed (cannot blacklist last enabled track): responseCode=" + i2 + ", format=" + fVar.mo23498a(i));
        }
        return a;
    }

    /* renamed from: a */
    public static boolean m24749a(Exception exc) {
        if (!(exc instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        return i == 404 || i == 410;
    }

    private ChunkedTrackBlacklistUtil() {
    }
}
