package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.ads.b */
/* loaded from: classes.dex */
final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* renamed from: c */
    private final AdPlaybackState f15939c;

    public SinglePeriodAdTimeline(Timeline acVar, AdPlaybackState adPlaybackState) {
        super(acVar);
        boolean z = false;
        Assertions.m20400b(acVar.mo21556c() == 1);
        Assertions.m20400b(acVar.mo21559b() == 1 ? true : z);
        this.f15939c = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
        this.f16655b.mo21569a(i, aVar, z);
        aVar.m23652a(aVar.f13287a, aVar.f13288b, aVar.f13289c, aVar.f13290d, aVar.m23644d(), this.f15939c);
        return aVar;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
        Timeline.C2080b a = super.mo21568a(i, bVar, z, j);
        if (a.f13301i == C2061C.f13111b) {
            a.f13301i = this.f15939c.f15899k;
        }
        return a;
    }
}
