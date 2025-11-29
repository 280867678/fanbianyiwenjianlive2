package com.google.android.exoplayer2.text.p175b;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.c */
/* loaded from: classes.dex */
final class DvbSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<Cue> f17290a;

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return 1;
    }

    public DvbSubtitle(List<Cue> list) {
        this.f17290a = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        return this.f17290a;
    }
}
