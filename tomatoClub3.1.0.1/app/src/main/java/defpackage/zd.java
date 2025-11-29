package defpackage;

import android.util.Log;
import com.google.android.exoplayer2.trackselection.e;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.tomatolive.library.utils.DateUtils;

/* compiled from: ChunkedTrackBlacklistUtil.java */
/* renamed from: zd  reason: default package */
/* loaded from: classes.dex */
public final class zd {
    public static boolean a(e eVar, int i, Exception exc) {
        return a(eVar, i, exc, DateUtils.ONE_MINUTE_MILLIONS);
    }

    public static boolean a(e eVar, int i, Exception exc, long j) {
        if (!a(exc)) {
            return false;
        }
        boolean a = eVar.a(i, j);
        int i2 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        if (a) {
            Log.w("ChunkedTrackBlacklist", "Blacklisted: duration=" + j + ", responseCode=" + i2 + ", format=" + eVar.a(i));
        } else {
            Log.w("ChunkedTrackBlacklist", "Blacklisting failed (cannot blacklist last enabled track): responseCode=" + i2 + ", format=" + eVar.a(i));
        }
        return a;
    }

    public static boolean a(Exception exc) {
        if (!(exc instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        return i == 404 || i == 410;
    }
}
