package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.aa */
/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {

    /* renamed from: b */
    private static final Object f17863b = new Object();

    /* renamed from: c */
    private final long f17864c;

    /* renamed from: d */
    private final long f17865d;

    /* renamed from: e */
    private final long f17866e;

    /* renamed from: f */
    private final long f17867f;

    /* renamed from: g */
    private final long f17868g;

    /* renamed from: h */
    private final long f17869h;

    /* renamed from: i */
    private final boolean f17870i;

    /* renamed from: j */
    private final boolean f17871j;
    @Nullable

    /* renamed from: k */
    private final Object f17872k;

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24144b() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: c */
    public int mo24141c() {
        return 1;
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2) {
        this(j, z, z2, null);
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(C2423C.f15137b, C2423C.f15137b, j, j2, j3, j4, z, z2, obj);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.f17864c = j;
        this.f17865d = j2;
        this.f17866e = j3;
        this.f17867f = j4;
        this.f17868g = j5;
        this.f17869h = j6;
        this.f17870i = z;
        this.f17871j = z2;
        this.f17872k = obj;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
        long j2;
        Assertions.m22992a(i, 0, 1);
        Object obj = z ? this.f17872k : null;
        long j3 = this.f17869h;
        if (!this.f17871j || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.f17867f;
            if (j4 == C2423C.f15137b) {
                j2 = -9223372036854775807L;
            } else {
                long j5 = j3 + j;
                j2 = j5 > j4 ? -9223372036854775807L : j5;
            }
        }
        return bVar.m26224a(obj, this.f17864c, this.f17865d, this.f17870i, this.f17871j, j2, this.f17867f, 0, 0, this.f17868g);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
        Assertions.m22992a(i, 0, 1);
        return aVar.m26238a(null, z ? f17863b : null, 0, this.f17866e, -this.f17868g);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24152a(Object obj) {
        return f17863b.equals(obj) ? 0 : -1;
    }
}
