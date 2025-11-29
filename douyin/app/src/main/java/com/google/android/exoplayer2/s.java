package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.a;

/* compiled from: PlaybackParameters.java */
/* loaded from: classes.dex */
public final class s {
    public static final s e = new s(1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final float f5041a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5042b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5043c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5044d;

    public s(float f) {
        this(f, 1.0f, false);
    }

    public long a(long j) {
        return j * this.f5044d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f5041a == sVar.f5041a && this.f5042b == sVar.f5042b && this.f5043c == sVar.f5043c;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f5041a)) * 31) + Float.floatToRawIntBits(this.f5042b)) * 31) + (this.f5043c ? 1 : 0);
    }

    public s(float f, float f2) {
        this(f, f2, false);
    }

    public s(float f, float f2, boolean z) {
        boolean z2 = true;
        a.a(f > 0.0f);
        a.a(f2 <= 0.0f ? false : z2);
        this.f5041a = f;
        this.f5042b = f2;
        this.f5043c = z;
        this.f5044d = Math.round(f * 1000.0f);
    }
}
