package com.google.android.exoplayer2.text.o;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.a;
import java.util.Collections;
import java.util.List;

/* compiled from: Tx3gSubtitle.java */
/* loaded from: classes.dex */
final class b implements c {
    public static final b p0 = new b();
    private final List<Cue> o0;

    public b(Cue cue) {
        this.o0 = Collections.singletonList(cue);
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

    private b() {
        this.o0 = Collections.emptyList();
    }
}
