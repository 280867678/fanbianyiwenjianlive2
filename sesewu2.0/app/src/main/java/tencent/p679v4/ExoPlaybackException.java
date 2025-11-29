package tencent.p679v4;

import android.os.SystemClock;
import android.text.TextUtils;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p804z5.MediaPeriodId;

/* renamed from: tencent.v4.r0 */
/* loaded from: classes.dex */
public final class ExoPlaybackException extends Exception {
    private final Throwable cause;
    public final boolean isRecoverable;
    public final MediaPeriodId mediaPeriodId;
    public final Format rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final long timestampMs;
    public final int type;

    public ExoPlaybackException(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    /* renamed from: b */
    public static ExoPlaybackException m2749b(Exception exc) {
        return new ExoPlaybackException(1, exc, null, null, -1, null, 4, false);
    }

    /* renamed from: c */
    public static String m2748c(int i, String str, String str2, int i2, Format y0Var, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String valueOf = String.valueOf(y0Var);
            String a = C.m2789a(i3);
            StringBuilder sb = new StringBuilder(a.length() + valueOf.length() + outline.m3657I(str2, 53));
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            str3 = outline.m3652N(sb, valueOf, ", format_supported=", a);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        String valueOf2 = String.valueOf(str3);
        return outline.m3603s(outline.m3657I(str, valueOf2.length() + 2), valueOf2, ": ", str);
    }

    /* renamed from: a */
    public ExoPlaybackException m2750a(MediaPeriodId c0Var) {
        String message = getMessage();
        int i = C6958m0.f26345a;
        return new ExoPlaybackException(message, this.cause, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, c0Var, this.timestampMs, this.isRecoverable);
    }

    public ExoPlaybackException(int i, Throwable th, String str, String str2, int i2, Format y0Var, int i3, boolean z) {
        this(m2748c(i, null, str2, i2, y0Var, i3), th, i, str2, i2, y0Var, i3, null, SystemClock.elapsedRealtime(), z);
    }

    public ExoPlaybackException(String str, Throwable th, int i, String str2, int i2, Format y0Var, int i3, MediaPeriodId c0Var, long j, boolean z) {
        super(str, th);
        boolean z2 = true;
        if (z && i != 1) {
            z2 = false;
        }
        C5817h0.m2460f(z2);
        this.type = i;
        this.cause = th;
        this.rendererName = str2;
        this.rendererIndex = i2;
        this.rendererFormat = y0Var;
        this.rendererFormatSupport = i3;
        this.mediaPeriodId = c0Var;
        this.timestampMs = j;
        this.isRecoverable = z;
    }
}
