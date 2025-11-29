package tencent.p804z5;

import android.net.Uri;
import java.util.Objects;
import tencent.p026a6.AdPlaybackState;
import tencent.p679v4.MediaItem;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.z5.o0 */
/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {

    /* renamed from: n */
    public static final Object f27172n = new Object();

    /* renamed from: b */
    public final long f27173b;

    /* renamed from: c */
    public final long f27174c;

    /* renamed from: d */
    public final long f27175d;

    /* renamed from: e */
    public final long f27176e;

    /* renamed from: f */
    public final long f27177f;

    /* renamed from: g */
    public final long f27178g;

    /* renamed from: h */
    public final boolean f27179h;

    /* renamed from: i */
    public final boolean f27180i;

    /* renamed from: j */
    public final boolean f27181j;

    /* renamed from: k */
    public final Object f27182k;

    /* renamed from: l */
    public final MediaItem f27183l;

    /* renamed from: m */
    public final MediaItem.C5724f f27184m;

    static {
        MediaItem.C5721c cVar = new MediaItem.C5721c();
        cVar.f21726a = "SinglePeriodTimeline";
        cVar.f21727b = Uri.EMPTY;
        cVar.m2844a();
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, boolean z3, Object obj, MediaItem d1Var) {
        this(j, j, 0L, 0L, z, z2, z3, null, d1Var);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: b */
    public int mo196b(Object obj) {
        return f27172n.equals(obj) ? 0 : -1;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: g */
    public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
        C5817h0.m2445k(i, 0, 1);
        Object obj = z ? f27172n : null;
        Objects.requireNonNull(bVar);
        bVar.m2561e(null, obj, 0, this.f27175d, -this.f27177f, AdPlaybackState.f5340g, false);
        return bVar;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: i */
    public int mo194i() {
        return 1;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: m */
    public Object mo193m(int i) {
        C5817h0.m2445k(i, 0, 1);
        return f27172n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r1 > r5) goto L12;
     */
    @Override // tencent.p679v4.Timeline
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p679v4.Timeline.C5791c mo192o(int r25, tencent.p679v4.Timeline.C5791c r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            tencent.p681v6.C5817h0.m2445k(r3, r1, r2)
            long r1 = r0.f27178g
            boolean r14 = r0.f27180i
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r14 == 0) goto L2e
            boolean r5 = r0.f27181j
            if (r5 != 0) goto L2e
            r5 = 0
            int r5 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r5 == 0) goto L2e
            long r5 = r0.f27176e
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 != 0) goto L25
            goto L2b
        L25:
            long r1 = r1 + r27
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto L2e
        L2b:
            r16 = r3
            goto L30
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = tencent.p679v4.Timeline.C5791c.f22269r
            tencent.v4.d1 r5 = r0.f27183l
            java.lang.Object r6 = r0.f27182k
            long r7 = r0.f27173b
            long r9 = r0.f27174c
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            boolean r13 = r0.f27179h
            tencent.v4.d1$f r15 = r0.f27184m
            long r1 = r0.f27176e
            r18 = r1
            r20 = 0
            r21 = 0
            long r1 = r0.f27177f
            r22 = r1
            r3 = r26
            r3.m2557d(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r26
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.SinglePeriodTimeline.mo192o(int, tencent.v4.z1$c, long):tencent.v4.z1$c");
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: p */
    public int mo191p() {
        return 1;
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, MediaItem d1Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, d1Var, z3 ? d1Var.f21720c : null);
    }

    @Deprecated
    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, Object obj, MediaItem d1Var, MediaItem.C5724f fVar) {
        this(j, j2, j3, j4, j5, j6, j7, z, z2, false, null, d1Var, fVar);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, Object obj, MediaItem d1Var, MediaItem.C5724f fVar) {
        this.f27173b = j;
        this.f27174c = j2;
        this.f27175d = j4;
        this.f27176e = j5;
        this.f27177f = j6;
        this.f27178g = j7;
        this.f27179h = z;
        this.f27180i = z2;
        this.f27181j = z3;
        this.f27182k = obj;
        Objects.requireNonNull(d1Var);
        this.f27183l = d1Var;
        this.f27184m = fVar;
    }
}
