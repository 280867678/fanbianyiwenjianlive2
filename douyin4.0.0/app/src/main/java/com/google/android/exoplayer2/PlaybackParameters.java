package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.u */
/* loaded from: classes.dex */
public final class PlaybackParameters {

    /* renamed from: a */
    public static final PlaybackParameters f19730a = new PlaybackParameters(1.0f);

    /* renamed from: b */
    public final float f19731b;

    /* renamed from: c */
    public final float f19732c;

    /* renamed from: d */
    public final boolean f19733d;

    /* renamed from: e */
    private final int f19734e;

    public PlaybackParameters(float f) {
        this(f, 1.0f, false);
    }

    public PlaybackParameters(float f, float f2) {
        this(f, f2, false);
    }

    public PlaybackParameters(float f, float f2, boolean z) {
        boolean z2 = true;
        Assertions.m22987a(f > 0.0f);
        Assertions.m22987a(f2 <= 0.0f ? false : z2);
        this.f19731b = f;
        this.f19732c = f2;
        this.f19733d = z;
        this.f19734e = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long m23472a(long j) {
        return j * this.f19734e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlaybackParameters uVar = (PlaybackParameters) obj;
        return this.f19731b == uVar.f19731b && this.f19732c == uVar.f19732c && this.f19733d == uVar.f19733d;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f19731b)) * 31) + Float.floatToRawIntBits(this.f19732c)) * 31) + (this.f19733d ? 1 : 0);
    }
}
