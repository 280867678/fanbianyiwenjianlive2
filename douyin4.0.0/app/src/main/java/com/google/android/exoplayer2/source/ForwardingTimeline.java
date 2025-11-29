package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

/* renamed from: com.google.android.exoplayer2.source.p */
/* loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* renamed from: b */
    protected final Timeline f18681b;

    public ForwardingTimeline(Timeline acVar) {
        this.f18681b = acVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24144b() {
        return this.f18681b.mo24144b();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24147a(int i, int i2, boolean z) {
        return this.f18681b.mo24147a(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24146b(int i, int i2, boolean z) {
        return this.f18681b.mo24146b(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24151a(boolean z) {
        return this.f18681b.mo24151a(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo24150b(boolean z) {
        return this.f18681b.mo24150b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
        return this.f18681b.mo24153a(i, bVar, z, j);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: c */
    public int mo24141c() {
        return this.f18681b.mo24141c();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
        return this.f18681b.mo24154a(i, aVar, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo24152a(Object obj) {
        return this.f18681b.mo24152a(obj);
    }
}
