package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* renamed from: d */
    public final AdPlaybackState f16920d;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        boolean z = false;
        Assertions.m25710b(timeline.mo27798a() == 1);
        Assertions.m25710b(timeline.mo27793b() == 1 ? true : z);
        this.f16920d = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
        this.f16584c.mo27152a(i, period, z);
        long j = period.f14330e;
        if (j == -9223372036854775807L) {
            j = this.f16920d.f16892h;
        }
        period.m30074a(period.f14327b, period.f14328c, period.f14329d, j, period.m30064f(), this.f16920d, period.f14332g);
        return period;
    }
}
