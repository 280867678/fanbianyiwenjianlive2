package com.google.android.exoplayer2.source.p204a;

import android.util.Log;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.source.a.h */
/* loaded from: classes4.dex */
public final class C6367h {

    /* renamed from: a */
    public static final long f19966a = 60000;

    /* renamed from: b */
    private static final String f19967b = "ChunkedTrackBlacklist";

    /* renamed from: a */
    public static boolean m49590a(AbstractC6687f fVar, int i, Exception exc) {
        return m49589a(fVar, i, exc, 60000L);
    }

    /* renamed from: a */
    public static boolean m49589a(AbstractC6687f fVar, int i, Exception exc, long j) {
        if (!m49588a(exc)) {
            return false;
        }
        boolean a = fVar.mo48336a(i, j);
        int i2 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        if (a) {
            Log.w(f19967b, "Blacklisted: duration=" + j + ", responseCode=" + i2 + ", format=" + fVar.mo48337a(i));
        } else {
            Log.w(f19967b, "Blacklisting failed (cannot blacklist last enabled track): responseCode=" + i2 + ", format=" + fVar.mo48337a(i));
        }
        return a;
    }

    /* renamed from: a */
    public static boolean m49588a(Exception exc) {
        if (!(exc instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        return i == 404 || i == 410;
    }

    private C6367h() {
    }
}
