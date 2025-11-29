package com.google.android.exoplayer2;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p013c.p017b.p018a.p019a.C0773O;

/* loaded from: classes.dex */
public final class ExoPlaybackException extends Exception implements Bundleable {

    /* renamed from: a */
    public static final Bundleable.Creator<ExoPlaybackException> f13798a = C0773O.f6557a;

    /* renamed from: b */
    public final int f13799b;
    @Nullable

    /* renamed from: c */
    public final String f13800c;

    /* renamed from: d */
    public final int f13801d;
    @Nullable

    /* renamed from: e */
    public final Format f13802e;

    /* renamed from: f */
    public final int f13803f;

    /* renamed from: g */
    public final long f13804g;
    @Nullable

    /* renamed from: h */
    public final MediaPeriodId f13805h;

    /* renamed from: i */
    public final boolean f13806i;
    @Nullable

    /* renamed from: j */
    public final Throwable f13807j;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Type {
    }

    public ExoPlaybackException(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    /* renamed from: a */
    public static ExoPlaybackException m30727a(IOException iOException) {
        return new ExoPlaybackException(0, iOException);
    }

    public ExoPlaybackException(int i, @Nullable Throwable th, @Nullable String str, @Nullable String str2, int i2, @Nullable Format format, int i3, boolean z) {
        this(m30729a(i, str, str2, i2, format, i3), th, i, str2, i2, format, i3, null, SystemClock.elapsedRealtime(), z);
    }

    /* renamed from: a */
    public static ExoPlaybackException m30726a(Exception exc) {
        return new ExoPlaybackException(1, exc, null, null, -1, null, 4, false);
    }

    /* renamed from: a */
    public static ExoPlaybackException m30724a(Throwable th, String str, int i, @Nullable Format format, int i2) {
        return m30723a(th, str, i, format, i2, false);
    }

    /* renamed from: a */
    public static ExoPlaybackException m30723a(Throwable th, String str, int i, @Nullable Format format, int i2, boolean z) {
        return new ExoPlaybackException(1, th, null, str, i, format, format == null ? 4 : i2, z);
    }

    public ExoPlaybackException(String str, @Nullable Throwable th, int i, @Nullable String str2, int i2, @Nullable Format format, int i3, @Nullable MediaPeriodId mediaPeriodId, long j, boolean z) {
        super(str, th);
        boolean z2 = true;
        if (z && i != 1) {
            z2 = false;
        }
        Assertions.m25714a(z2);
        this.f13799b = i;
        this.f13807j = th;
        this.f13800c = str2;
        this.f13801d = i2;
        this.f13802e = format;
        this.f13803f = i3;
        this.f13805h = mediaPeriodId;
        this.f13804g = j;
        this.f13806i = z;
    }

    /* renamed from: a */
    public static ExoPlaybackException m30725a(RuntimeException runtimeException) {
        return new ExoPlaybackException(2, runtimeException);
    }

    @CheckResult
    /* renamed from: a */
    public ExoPlaybackException m30728a(@Nullable MediaPeriodId mediaPeriodId) {
        String message = getMessage();
        Util.m25335a(message);
        return new ExoPlaybackException(message, this.f13807j, this.f13799b, this.f13800c, this.f13801d, this.f13802e, this.f13803f, mediaPeriodId, this.f13804g, this.f13806i);
    }

    /* renamed from: a */
    public static String m30729a(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable Format format, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String valueOf = String.valueOf(format);
            String a = C2980C.m30776a(i3);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 53 + String.valueOf(valueOf).length() + String.valueOf(a).length());
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(valueOf);
            sb.append(", format_supported=");
            sb.append(a);
            str3 = sb.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        String valueOf2 = String.valueOf(str3);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 2 + String.valueOf(str).length());
        sb2.append(valueOf2);
        sb2.append(": ");
        sb2.append(str);
        return sb2.toString();
    }
}
