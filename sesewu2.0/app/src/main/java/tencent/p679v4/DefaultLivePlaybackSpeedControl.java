package tencent.p679v4;

/* renamed from: tencent.v4.n0 */
/* loaded from: classes.dex */
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {

    /* renamed from: a */
    public final long f21949a;

    /* renamed from: b */
    public final long f21950b;

    /* renamed from: c */
    public final float f21951c;

    /* renamed from: j */
    public float f21958j;

    /* renamed from: k */
    public float f21959k;

    /* renamed from: d */
    public long f21952d = -9223372036854775807L;

    /* renamed from: e */
    public long f21953e = -9223372036854775807L;

    /* renamed from: g */
    public long f21955g = -9223372036854775807L;

    /* renamed from: h */
    public long f21956h = -9223372036854775807L;

    /* renamed from: l */
    public float f21960l = 1.0f;

    /* renamed from: m */
    public long f21961m = -9223372036854775807L;

    /* renamed from: f */
    public long f21954f = -9223372036854775807L;

    /* renamed from: i */
    public long f21957i = -9223372036854775807L;

    /* renamed from: n */
    public long f21962n = -9223372036854775807L;

    /* renamed from: o */
    public long f21963o = -9223372036854775807L;

    public DefaultLivePlaybackSpeedControl(float f, float f2, long j, float f3, long j2, long j3, float f4, C5746a aVar) {
        this.f21949a = j2;
        this.f21950b = j3;
        this.f21951c = f4;
        this.f21959k = f;
        this.f21958j = f2;
    }

    /* renamed from: a */
    public final void m2770a() {
        long j = this.f21952d;
        if (j != -9223372036854775807L) {
            long j2 = this.f21953e;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f21955g;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f21956h;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f21954f != j) {
            this.f21954f = j;
            this.f21957i = j;
            this.f21962n = -9223372036854775807L;
            this.f21963o = -9223372036854775807L;
            this.f21961m = -9223372036854775807L;
        }
    }
}
