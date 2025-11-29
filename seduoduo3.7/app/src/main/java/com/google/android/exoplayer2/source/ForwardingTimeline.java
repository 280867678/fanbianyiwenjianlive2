package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

/* loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* renamed from: c */
    public final Timeline f16584c;

    public ForwardingTimeline(Timeline timeline) {
        this.f16584c = timeline;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo28205a(int i, int i2, boolean z) {
        return this.f16584c.mo28205a(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo27793b() {
        return this.f16584c.mo27793b();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo28211a(boolean z) {
        return this.f16584c.mo28211a(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo28204b(int i, int i2, boolean z) {
        return this.f16584c.mo28204b(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
        return this.f16584c.mo27151a(i, window, j);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo28210b(boolean z) {
        return this.f16584c.mo28210b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo27798a() {
        return this.f16584c.mo27798a();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
        return this.f16584c.mo27152a(i, period, z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo27794a(Object obj) {
        return this.f16584c.mo27794a(obj);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public Object mo27797a(int i) {
        return this.f16584c.mo27797a(i);
    }
}
