package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.a;
import java.util.Collections;
import java.util.List;

/* compiled from: Mp4WebvttSubtitle.java */
/* loaded from: classes.dex */
final class c implements com.google.android.exoplayer2.text.c {
    private final List<Cue> o0;

    public c(List<Cue> list) {
        this.o0 = Collections.unmodifiableList(list);
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        a.a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        return j >= 0 ? this.o0 : Collections.emptyList();
    }
}
