package com.google.android.exoplayer2.text.p196c;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.c.b */
/* loaded from: classes.dex */
final class PgsSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<Cue> f19336a;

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

    public PgsSubtitle(List<Cue> list) {
        this.f19336a = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        return this.f19336a;
    }
}
