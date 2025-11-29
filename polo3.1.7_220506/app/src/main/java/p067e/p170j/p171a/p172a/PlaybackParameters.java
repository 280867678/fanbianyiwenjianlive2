package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.u */
/* loaded from: classes.dex */
public final class PlaybackParameters {

    /* renamed from: e */
    public static final PlaybackParameters f16112e = new PlaybackParameters(1.0f);

    /* renamed from: a */
    public final float f16113a;

    /* renamed from: b */
    public final float f16114b;

    /* renamed from: c */
    public final boolean f16115c;

    /* renamed from: d */
    public final int f16116d;

    public PlaybackParameters(float f) {
        this(f, 1.0f, false);
    }

    /* renamed from: a */
    public long m6627a(long j) {
        return j * this.f16116d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters uVar = (PlaybackParameters) obj;
        return this.f16113a == uVar.f16113a && this.f16114b == uVar.f16114b && this.f16115c == uVar.f16115c;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f16113a)) * 31) + Float.floatToRawIntBits(this.f16114b)) * 31) + (this.f16115c ? 1 : 0);
    }

    public PlaybackParameters(float f, float f2) {
        this(f, f2, false);
    }

    public PlaybackParameters(float f, float f2, boolean z) {
        boolean z2 = true;
        Assertions.m6343a(f > 0.0f);
        Assertions.m6343a(f2 <= 0.0f ? false : z2);
        this.f16113a = f;
        this.f16114b = f2;
        this.f16115c = z;
        this.f16116d = Math.round(f * 1000.0f);
    }
}
