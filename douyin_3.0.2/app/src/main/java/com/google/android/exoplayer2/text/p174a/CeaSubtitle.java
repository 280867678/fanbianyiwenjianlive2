package com.google.android.exoplayer2.text.p174a;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.a.e */
/* loaded from: classes.dex */
final class CeaSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<Cue> f17205a;

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return 1;
    }

    public CeaSubtitle(List<Cue> list) {
        this.f17205a = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        Assertions.m20402a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        return j >= 0 ? this.f17205a : Collections.emptyList();
    }
}
