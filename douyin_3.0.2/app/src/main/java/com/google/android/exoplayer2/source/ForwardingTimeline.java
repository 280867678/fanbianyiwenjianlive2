package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

/* renamed from: com.google.android.exoplayer2.source.p */
/* loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* renamed from: b */
    protected final Timeline f16655b;

    public ForwardingTimeline(Timeline acVar) {
        this.f16655b = acVar;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21559b() {
        return this.f16655b.mo21559b();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21562a(int i, int i2, boolean z) {
        return this.f16655b.mo21562a(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21561b(int i, int i2, boolean z) {
        return this.f16655b.mo21561b(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21566a(boolean z) {
        return this.f16655b.mo21566a(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo21565b(boolean z) {
        return this.f16655b.mo21565b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
        return this.f16655b.mo21568a(i, bVar, z, j);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: c */
    public int mo21556c() {
        return this.f16655b.mo21556c();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
        return this.f16655b.mo21569a(i, aVar, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo21567a(Object obj) {
        return this.f16655b.mo21567a(obj);
    }
}
