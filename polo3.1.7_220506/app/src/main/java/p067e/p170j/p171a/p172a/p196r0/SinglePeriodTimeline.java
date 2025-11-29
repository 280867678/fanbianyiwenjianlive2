package p067e.p170j.p171a.p172a.p196r0;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.g0 */
/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {

    /* renamed from: k */
    public static final Object f14948k = new Object();

    /* renamed from: b */
    public final long f14949b;

    /* renamed from: c */
    public final long f14950c;

    /* renamed from: d */
    public final long f14951d;

    /* renamed from: e */
    public final long f14952e;

    /* renamed from: f */
    public final long f14953f;

    /* renamed from: g */
    public final long f14954g;

    /* renamed from: h */
    public final boolean f14955h;

    /* renamed from: i */
    public final boolean f14956i;
    @Nullable

    /* renamed from: j */
    public final Object f14957j;

    public SinglePeriodTimeline(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7037a() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r1 > r7) goto L_0x0027;
     */
    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Timeline.C4353c mo7048a(int i, Timeline.C4353c cVar, boolean z, long j) {
        Assertions.m6346a(i, 0, 1);
        Object obj = z ? this.f14957j : null;
        long j2 = this.f14954g;
        if (this.f14956i && j != 0) {
            long j3 = this.f14952e;
            if (j3 != -9223372036854775807L) {
                j2 += j;
            }
            j2 = -9223372036854775807L;
            cVar.m8738a(obj, this.f14949b, this.f14950c, this.f14955h, this.f14956i, j2, this.f14952e, 0, 0, this.f14953f);
            return cVar;
        }
        cVar.m8738a(obj, this.f14949b, this.f14950c, this.f14955h, this.f14956i, j2, this.f14952e, 0, 0, this.f14953f);
        return cVar;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: b */
    public int mo7036b() {
        return 1;
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.f14949b = j;
        this.f14950c = j2;
        this.f14951d = j3;
        this.f14952e = j4;
        this.f14953f = j5;
        this.f14954g = j6;
        this.f14955h = z;
        this.f14956i = z2;
        this.f14957j = obj;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public Timeline.C4352b mo7049a(int i, Timeline.C4352b bVar, boolean z) {
        Assertions.m6346a(i, 0, 1);
        bVar.m8752a(null, z ? f14948k : null, 0, this.f14951d, -this.f14953f);
        return bVar;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7047a(Object obj) {
        return f14948k.equals(obj) ? 0 : -1;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public Object mo7050a(int i) {
        Assertions.m6346a(i, 0, 1);
        return f14948k;
    }
}
