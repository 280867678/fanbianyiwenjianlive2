package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.ads.b */
/* loaded from: classes.dex */
final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* renamed from: c */
    private final AdPlaybackState f17965c;

    public SinglePeriodAdTimeline(Timeline acVar, AdPlaybackState adPlaybackState) {
        super(acVar);
        boolean z = false;
        Assertions.m22985b(acVar.mo24141c() == 1);
        Assertions.m22985b(acVar.mo24144b() == 1 ? true : z);
        this.f17965c = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
        this.f18681b.mo24154a(i, aVar, z);
        aVar.m26237a(aVar.f15313a, aVar.f15314b, aVar.f15315c, aVar.f15316d, aVar.m26229d(), this.f17965c);
        return aVar;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
        Timeline.C2442b a = super.mo24153a(i, bVar, z, j);
        if (a.f15327i == C2423C.f15137b) {
            a.f15327i = this.f17965c.f17925k;
        }
        return a;
    }
}
