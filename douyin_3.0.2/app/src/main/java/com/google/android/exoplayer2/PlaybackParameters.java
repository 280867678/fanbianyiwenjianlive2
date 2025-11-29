package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.u */
/* loaded from: classes.dex */
public final class PlaybackParameters {

    /* renamed from: a */
    public static final PlaybackParameters f17704a = new PlaybackParameters(1.0f);

    /* renamed from: b */
    public final float f17705b;

    /* renamed from: c */
    public final float f17706c;

    /* renamed from: d */
    public final boolean f17707d;

    /* renamed from: e */
    private final int f17708e;

    public PlaybackParameters(float f) {
        this(f, 1.0f, false);
    }

    public PlaybackParameters(float f, float f2) {
        this(f, f2, false);
    }

    public PlaybackParameters(float f, float f2, boolean z) {
        boolean z2 = true;
        Assertions.m20402a(f > 0.0f);
        Assertions.m20402a(f2 <= 0.0f ? false : z2);
        this.f17705b = f;
        this.f17706c = f2;
        this.f17707d = z;
        this.f17708e = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long m20887a(long j) {
        return j * this.f17708e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlaybackParameters uVar = (PlaybackParameters) obj;
        return this.f17705b == uVar.f17705b && this.f17706c == uVar.f17706c && this.f17707d == uVar.f17707d;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f17705b)) * 31) + Float.floatToRawIntBits(this.f17706c)) * 31) + (this.f17707d ? 1 : 0);
    }
}
