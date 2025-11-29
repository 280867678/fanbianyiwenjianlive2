package com.google.android.exoplayer2.text.l;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import java.util.List;

/* compiled from: PgsSubtitle.java */
/* loaded from: classes.dex */
final class b implements c {
    private final List<Cue> o0;

    public b(List<Cue> list) {
        this.o0 = list;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        return this.o0;
    }
}
