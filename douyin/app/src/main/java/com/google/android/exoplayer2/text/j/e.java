package com.google.android.exoplayer2.text.j;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.a;
import java.util.Collections;
import java.util.List;

/* compiled from: CeaSubtitle.java */
/* loaded from: classes.dex */
final class e implements c {
    private final List<Cue> o0;

    public e(List<Cue> list) {
        this.o0 = list;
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
