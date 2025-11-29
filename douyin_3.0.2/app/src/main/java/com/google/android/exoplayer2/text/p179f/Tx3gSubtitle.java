package com.google.android.exoplayer2.text.p179f;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.f.b */
/* loaded from: classes.dex */
final class Tx3gSubtitle implements Subtitle {

    /* renamed from: a */
    public static final Tx3gSubtitle f17355a = new Tx3gSubtitle();

    /* renamed from: b */
    private final List<Cue> f17356b;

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

    public Tx3gSubtitle(Cue cue) {
        this.f17356b = Collections.singletonList(cue);
    }

    private Tx3gSubtitle() {
        this.f17356b = Collections.emptyList();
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
        return j >= 0 ? this.f17356b : Collections.emptyList();
    }
}
