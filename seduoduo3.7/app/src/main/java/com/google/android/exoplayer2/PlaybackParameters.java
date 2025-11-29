package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import p013c.p017b.p018a.p019a.C0769K;

/* loaded from: classes.dex */
public final class PlaybackParameters implements Bundleable {

    /* renamed from: a */
    public static final PlaybackParameters f14189a = new PlaybackParameters(1.0f);

    /* renamed from: b */
    public static final Bundleable.Creator<PlaybackParameters> f14190b = C0769K.f6553a;

    /* renamed from: c */
    public final float f14191c;

    /* renamed from: d */
    public final float f14192d;

    /* renamed from: e */
    public final int f14193e;

    public PlaybackParameters(float f) {
        this(f, 1.0f);
    }

    /* renamed from: a */
    public long m30284a(long j) {
        return j * this.f14193e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.f14191c == playbackParameters.f14191c && this.f14192d == playbackParameters.f14192d;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f14191c)) * 31) + Float.floatToRawIntBits(this.f14192d);
    }

    public String toString() {
        return Util.m25329a("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f14191c), Float.valueOf(this.f14192d));
    }

    public PlaybackParameters(float f, float f2) {
        boolean z = true;
        Assertions.m25714a(f > 0.0f);
        Assertions.m25714a(f2 <= 0.0f ? false : z);
        this.f14191c = f;
        this.f14192d = f2;
        this.f14193e = Math.round(f * 1000.0f);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackParameters m30285a(float f) {
        return new PlaybackParameters(f, this.f14192d);
    }
}
