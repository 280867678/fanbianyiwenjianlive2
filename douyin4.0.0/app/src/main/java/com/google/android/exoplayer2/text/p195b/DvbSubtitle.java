package com.google.android.exoplayer2.text.p195b;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.c */
/* loaded from: classes.dex */
final class DvbSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<Cue> f19316a;

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return 1;
    }

    public DvbSubtitle(List<Cue> list) {
        this.f19316a = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        return this.f19316a;
    }
}
