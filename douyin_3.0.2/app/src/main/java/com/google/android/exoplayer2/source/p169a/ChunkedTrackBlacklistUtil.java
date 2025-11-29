package com.google.android.exoplayer2.source.p169a;

import android.util.Log;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.source.a.h */
/* loaded from: classes.dex */
public final class ChunkedTrackBlacklistUtil {

    /* renamed from: a */
    public static final long f15817a = 60000;

    /* renamed from: b */
    private static final String f15818b = "ChunkedTrackBlacklist";

    /* renamed from: a */
    public static boolean m22166a(TrackSelection fVar, int i, Exception exc) {
        return m22165a(fVar, i, exc, 60000L);
    }

    /* renamed from: a */
    public static boolean m22165a(TrackSelection fVar, int i, Exception exc, long j) {
        if (!m22164a(exc)) {
            return false;
        }
        boolean a = fVar.mo20912a(i, j);
        int i2 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        if (a) {
            Log.w(f15818b, "Blacklisted: duration=" + j + ", responseCode=" + i2 + ", format=" + fVar.mo20913a(i));
        } else {
            Log.w(f15818b, "Blacklisting failed (cannot blacklist last enabled track): responseCode=" + i2 + ", format=" + fVar.mo20913a(i));
        }
        return a;
    }

    /* renamed from: a */
    public static boolean m22164a(Exception exc) {
        if (!(exc instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        return i == 404 || i == 410;
    }

    private ChunkedTrackBlacklistUtil() {
    }
}
