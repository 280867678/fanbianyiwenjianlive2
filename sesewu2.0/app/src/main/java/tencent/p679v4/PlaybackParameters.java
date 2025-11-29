package tencent.p679v4;

import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.m1 */
/* loaded from: classes.dex */
public final class PlaybackParameters {

    /* renamed from: d */
    public static final PlaybackParameters f21942d = new PlaybackParameters(1.0f, 1.0f);

    /* renamed from: a */
    public final float f21943a;

    /* renamed from: b */
    public final float f21944b;

    /* renamed from: c */
    public final int f21945c;

    public PlaybackParameters(float f, float f2) {
        boolean z = true;
        C5817h0.m2460f(f > 0.0f);
        C5817h0.m2460f(f2 <= 0.0f ? false : z);
        this.f21943a = f;
        this.f21944b = f2;
        this.f21945c = Math.round(f * 1000.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters m1Var = (PlaybackParameters) obj;
        return this.f21943a == m1Var.f21943a && this.f21944b == m1Var.f21944b;
    }

    public int hashCode() {
        return Float.floatToRawIntBits(this.f21944b) + ((Float.floatToRawIntBits(this.f21943a) + 527) * 31);
    }

    public String toString() {
        return C6958m0.m615n("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f21943a), Float.valueOf(this.f21944b));
    }
}
