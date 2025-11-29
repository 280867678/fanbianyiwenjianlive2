package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class MediaPeriodInfo {

    /* renamed from: a */
    public final MediaSource.MediaPeriodId f14109a;

    /* renamed from: b */
    public final long f14110b;

    /* renamed from: c */
    public final long f14111c;

    /* renamed from: d */
    public final long f14112d;

    /* renamed from: e */
    public final long f14113e;

    /* renamed from: f */
    public final boolean f14114f;

    /* renamed from: g */
    public final boolean f14115g;

    /* renamed from: h */
    public final boolean f14116h;

    public MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.f14109a = mediaPeriodId;
        this.f14110b = j;
        this.f14111c = j2;
        this.f14112d = j3;
        this.f14113e = j4;
        this.f14114f = z;
        this.f14115g = z2;
        this.f14116h = z3;
    }

    /* renamed from: a */
    public MediaPeriodInfo m30379a(long j) {
        if (j == this.f14111c) {
            return this;
        }
        return new MediaPeriodInfo(this.f14109a, this.f14110b, j, this.f14112d, this.f14113e, this.f14114f, this.f14115g, this.f14116h);
    }

    /* renamed from: b */
    public MediaPeriodInfo m30378b(long j) {
        if (j == this.f14110b) {
            return this;
        }
        return new MediaPeriodInfo(this.f14109a, j, this.f14111c, this.f14112d, this.f14113e, this.f14114f, this.f14115g, this.f14116h);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaPeriodInfo.class != obj.getClass()) {
            return false;
        }
        MediaPeriodInfo mediaPeriodInfo = (MediaPeriodInfo) obj;
        return this.f14110b == mediaPeriodInfo.f14110b && this.f14111c == mediaPeriodInfo.f14111c && this.f14112d == mediaPeriodInfo.f14112d && this.f14113e == mediaPeriodInfo.f14113e && this.f14114f == mediaPeriodInfo.f14114f && this.f14115g == mediaPeriodInfo.f14115g && this.f14116h == mediaPeriodInfo.f14116h && Util.m25334a(this.f14109a, mediaPeriodInfo.f14109a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f14109a.hashCode()) * 31) + ((int) this.f14110b)) * 31) + ((int) this.f14111c)) * 31) + ((int) this.f14112d)) * 31) + ((int) this.f14113e)) * 31) + (this.f14114f ? 1 : 0)) * 31) + (this.f14115g ? 1 : 0)) * 31) + (this.f14116h ? 1 : 0);
    }
}
