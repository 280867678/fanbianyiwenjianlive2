package com.google.android.exoplayer2.text.n;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.util.Collections;
import java.util.List;

/* compiled from: SubripSubtitle.java */
/* loaded from: classes.dex */
final class b implements c {
    private final Cue[] o0;
    private final long[] p0;

    public b(Cue[] cueArr, long[] jArr) {
        this.o0 = cueArr;
        this.p0 = jArr;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        int a2 = b0.a(this.p0, j, false, false);
        if (a2 < this.p0.length) {
            return a2;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        int b2 = b0.b(this.p0, j, true, false);
        if (b2 != -1) {
            Cue[] cueArr = this.o0;
            if (cueArr[b2] != null) {
                return Collections.singletonList(cueArr[b2]);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return this.p0.length;
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        boolean z = true;
        a.a(i >= 0);
        if (i >= this.p0.length) {
            z = false;
        }
        a.a(z);
        return this.p0[i];
    }
}
