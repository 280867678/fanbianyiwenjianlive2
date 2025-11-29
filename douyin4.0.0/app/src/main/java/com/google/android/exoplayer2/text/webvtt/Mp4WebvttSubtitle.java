package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.webvtt.c */
/* loaded from: classes.dex */
final class Mp4WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<Cue> f19554a;

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return 1;
    }

    public Mp4WebvttSubtitle(List<Cue> list) {
        this.f19554a = Collections.unmodifiableList(list);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        Assertions.m22987a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        return j >= 0 ? this.f19554a : Collections.emptyList();
    }
}
