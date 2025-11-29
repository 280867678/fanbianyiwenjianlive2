package com.google.android.exoplayer2;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.util.a;

/* compiled from: PlaybackParameters.java */
/* loaded from: classes.dex */
public final class s {
    public static final s e = new s(1.0f);
    public final float a;
    public final float b;
    public final boolean c;
    private final int d;

    public s(float f) {
        this(f, 1.0f, false);
    }

    public long a(long j) {
        return j * this.d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && this.b == sVar.b && this.c == sVar.c;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b)) * 31) + (this.c ? 1 : 0);
    }

    public s(float f, float f2) {
        this(f, f2, false);
    }

    public s(float f, float f2, boolean z) {
        boolean z2 = true;
        a.a(f > 0.0f);
        a.a(f2 <= 0.0f ? false : z2);
        this.a = f;
        this.b = f2;
        this.c = z;
        this.d = Math.round(f * 1000.0f);
    }
}
