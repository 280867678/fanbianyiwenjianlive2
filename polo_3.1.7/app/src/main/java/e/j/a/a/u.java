package e.j.a.a;

import android.support.annotation.Nullable;
import e.j.a.a.w0.e;

/* compiled from: PlaybackParameters.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: e  reason: collision with root package name */
    public static final u f10620e = new u(1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final float f10621a;

    /* renamed from: b  reason: collision with root package name */
    public final float f10622b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f10623c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10624d;

    public u(float f2) {
        this(f2, 1.0f, false);
    }

    public long a(long j) {
        return j * this.f10624d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.f10621a == uVar.f10621a && this.f10622b == uVar.f10622b && this.f10623c == uVar.f10623c;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f10621a)) * 31) + Float.floatToRawIntBits(this.f10622b)) * 31) + (this.f10623c ? 1 : 0);
    }

    public u(float f2, float f3) {
        this(f2, f3, false);
    }

    public u(float f2, float f3, boolean z) {
        boolean z2 = true;
        e.a(f2 > 0.0f);
        e.a(f3 <= 0.0f ? false : z2);
        this.f10621a = f2;
        this.f10622b = f3;
        this.f10623c = z;
        this.f10624d = Math.round(f2 * 1000.0f);
    }
}
