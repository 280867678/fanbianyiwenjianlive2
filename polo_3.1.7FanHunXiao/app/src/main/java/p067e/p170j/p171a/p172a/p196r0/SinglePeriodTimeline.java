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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p171a.p172a.Timeline.C4353c mo7048a(int r19, p067e.p170j.p171a.p172a.Timeline.C4353c r20, boolean r21, long r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            r3 = r19
            p067e.p170j.p171a.p172a.p219w0.Assertions.m6346a(r3, r1, r2)
            if (r21 == 0) goto L_0x000e
            java.lang.Object r1 = r0.f14957j
            goto L_0x000f
        L_0x000e:
            r1 = 0
        L_0x000f:
            r3 = r1
            long r1 = r0.f14954g
            boolean r4 = r0.f14956i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L_0x0030
            r7 = 0
            int r4 = (r22 > r7 ? 1 : (r22 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0030
            long r7 = r0.f14952e
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0029
        L_0x0027:
            r10 = r5
            goto L_0x0031
        L_0x0029:
            long r1 = r1 + r22
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x0030
            goto L_0x0027
        L_0x0030:
            r10 = r1
        L_0x0031:
            long r4 = r0.f14949b
            long r6 = r0.f14950c
            boolean r8 = r0.f14955h
            boolean r9 = r0.f14956i
            long r12 = r0.f14952e
            r14 = 0
            r15 = 0
            long r1 = r0.f14953f
            r16 = r1
            r2 = r20
            r2.m8738a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p196r0.SinglePeriodTimeline.mo7048a(int, e.j.a.a.g0$c, boolean, long):e.j.a.a.g0$c");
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
