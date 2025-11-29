package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {

    /* renamed from: c */
    public static final Object f16825c = new Object();

    /* renamed from: d */
    public static final MediaItem f16826d = new MediaItem.Builder().m30443b("SinglePeriodTimeline").m30444b(Uri.EMPTY).m30457a();

    /* renamed from: e */
    public final long f16827e;

    /* renamed from: f */
    public final long f16828f;

    /* renamed from: g */
    public final long f16829g;

    /* renamed from: h */
    public final long f16830h;

    /* renamed from: i */
    public final long f16831i;

    /* renamed from: j */
    public final long f16832j;

    /* renamed from: k */
    public final long f16833k;

    /* renamed from: l */
    public final boolean f16834l;

    /* renamed from: m */
    public final boolean f16835m;

    /* renamed from: n */
    public final boolean f16836n;
    @Nullable

    /* renamed from: o */
    public final Object f16837o;
    @Nullable

    /* renamed from: p */
    public final MediaItem f16838p;
    @Nullable

    /* renamed from: q */
    public final MediaItem.LiveConfiguration f16839q;

    public SinglePeriodTimeline(long j, boolean z, boolean z2, boolean z3, @Nullable Object obj, MediaItem mediaItem) {
        this(j, j, 0L, 0L, z, z2, z3, obj, mediaItem);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo27798a() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r1 > r6) goto L10;
     */
    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.Timeline.Window mo27151a(int r28, com.google.android.exoplayer2.Timeline.Window r29, long r30) {
        /*
            r27 = this;
            r0 = r27
            r1 = 0
            r2 = 1
            r3 = r28
            com.google.android.exoplayer2.util.Assertions.m25718a(r3, r1, r2)
            long r1 = r0.f16833k
            boolean r3 = r0.f16835m
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L2e
            boolean r3 = r0.f16836n
            if (r3 != 0) goto L2e
            r6 = 0
            int r3 = (r30 > r6 ? 1 : (r30 == r6 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r6 = r0.f16831i
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L27
        L24:
            r19 = r4
            goto L30
        L27:
            long r1 = r1 + r30
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r19 = r1
        L30:
            java.lang.Object r7 = com.google.android.exoplayer2.Timeline.Window.f14338a
            com.google.android.exoplayer2.MediaItem r8 = r0.f16838p
            java.lang.Object r9 = r0.f16837o
            long r10 = r0.f16827e
            long r12 = r0.f16828f
            long r14 = r0.f16829g
            boolean r1 = r0.f16834l
            r16 = r1
            boolean r1 = r0.f16835m
            r17 = r1
            com.google.android.exoplayer2.MediaItem$LiveConfiguration r1 = r0.f16839q
            r18 = r1
            long r1 = r0.f16831i
            r21 = r1
            r23 = 0
            r24 = 0
            long r1 = r0.f16832j
            r25 = r1
            r6 = r29
            com.google.android.exoplayer2.Timeline$Window r1 = r6.m30062a(r7, r8, r9, r10, r12, r14, r16, r17, r18, r19, r21, r23, r24, r25)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.SinglePeriodTimeline.mo27151a(int, com.google.android.exoplayer2.Timeline$Window, long):com.google.android.exoplayer2.Timeline$Window");
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo27793b() {
        return 1;
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @Nullable Object obj, MediaItem mediaItem) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, mediaItem, z3 ? mediaItem.f13988d : null);
    }

    @Deprecated
    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this(j, j2, j3, j4, j5, j6, j7, z, z2, false, obj, mediaItem, liveConfiguration);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this.f16827e = j;
        this.f16828f = j2;
        this.f16829g = j3;
        this.f16830h = j4;
        this.f16831i = j5;
        this.f16832j = j6;
        this.f16833k = j7;
        this.f16834l = z;
        this.f16835m = z2;
        this.f16836n = z3;
        this.f16837o = obj;
        Assertions.m25717a(mediaItem);
        this.f16838p = mediaItem;
        this.f16839q = liveConfiguration;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
        Assertions.m25718a(i, 0, 1);
        return period.m30075a(null, z ? f16825c : null, 0, this.f16830h, -this.f16832j);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo27794a(Object obj) {
        return f16825c.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Object mo27797a(int i) {
        Assertions.m25718a(i, 0, 1);
        return f16825c;
    }
}
