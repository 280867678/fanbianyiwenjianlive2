package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.aa */
/* loaded from: classes.dex */
public final class SinglePeriodTimeline extends Timeline {

    /* renamed from: b */
    private static final Object f15837b = new Object();

    /* renamed from: c */
    private final long f15838c;

    /* renamed from: d */
    private final long f15839d;

    /* renamed from: e */
    private final long f15840e;

    /* renamed from: f */
    private final long f15841f;

    /* renamed from: g */
    private final long f15842g;

    /* renamed from: h */
    private final long f15843h;

    /* renamed from: i */
    private final boolean f15844i;

    /* renamed from: j */
    private final boolean f15845j;
    @Nullable

    /* renamed from: k */
    private final Object f15846k;

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21559b() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: c */
    public int mo21556c() {
        return 1;
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2) {
        this(j, z, z2, null);
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(C2061C.f13111b, C2061C.f13111b, j, j2, j3, j4, z, z2, obj);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.f15838c = j;
        this.f15839d = j2;
        this.f15840e = j3;
        this.f15841f = j4;
        this.f15842g = j5;
        this.f15843h = j6;
        this.f15844i = z;
        this.f15845j = z2;
        this.f15846k = obj;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
        long j2;
        Assertions.m20407a(i, 0, 1);
        Object obj = z ? this.f15846k : null;
        long j3 = this.f15843h;
        if (!this.f15845j || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.f15841f;
            if (j4 == C2061C.f13111b) {
                j2 = -9223372036854775807L;
            } else {
                long j5 = j3 + j;
                j2 = j5 > j4 ? -9223372036854775807L : j5;
            }
        }
        return bVar.m23639a(obj, this.f15838c, this.f15839d, this.f15844i, this.f15845j, j2, this.f15841f, 0, 0, this.f15842g);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
        Assertions.m20407a(i, 0, 1);
        return aVar.m23653a(null, z ? f15837b : null, 0, this.f15840e, -this.f15842g);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21567a(Object obj) {
        return f15837b.equals(obj) ? 0 : -1;
    }
}
