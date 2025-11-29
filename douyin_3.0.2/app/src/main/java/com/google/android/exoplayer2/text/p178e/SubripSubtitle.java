package com.google.android.exoplayer2.text.p178e;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.e.b */
/* loaded from: classes.dex */
final class SubripSubtitle implements Subtitle {

    /* renamed from: a */
    private final Cue[] f17327a;

    /* renamed from: b */
    private final long[] f17328b;

    public SubripSubtitle(Cue[] cueArr, long[] jArr) {
        this.f17327a = cueArr;
        this.f17328b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        int b = C2493ab.m20338b(this.f17328b, j, false, false);
        if (b < this.f17328b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return this.f17328b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        boolean z = true;
        Assertions.m20402a(i >= 0);
        if (i >= this.f17328b.length) {
            z = false;
        }
        Assertions.m20402a(z);
        return this.f17328b[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        int a = C2493ab.m20354a(this.f17328b, j, true, false);
        if (a != -1) {
            Cue[] cueArr = this.f17327a;
            if (cueArr[a] != null) {
                return Collections.singletonList(cueArr[a]);
            }
        }
        return Collections.emptyList();
    }
}
