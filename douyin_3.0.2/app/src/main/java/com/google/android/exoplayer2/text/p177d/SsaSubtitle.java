package com.google.android.exoplayer2.text.p177d;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.d.b */
/* loaded from: classes.dex */
final class SsaSubtitle implements Subtitle {

    /* renamed from: a */
    private final Cue[] f17320a;

    /* renamed from: b */
    private final long[] f17321b;

    public SsaSubtitle(Cue[] cueArr, long[] jArr) {
        this.f17320a = cueArr;
        this.f17321b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        int b = C2493ab.m20338b(this.f17321b, j, false, false);
        if (b < this.f17321b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return this.f17321b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        boolean z = true;
        Assertions.m20402a(i >= 0);
        if (i >= this.f17321b.length) {
            z = false;
        }
        Assertions.m20402a(z);
        return this.f17321b[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        int a = C2493ab.m20354a(this.f17321b, j, true, false);
        if (a != -1) {
            Cue[] cueArr = this.f17320a;
            if (cueArr[a] != null) {
                return Collections.singletonList(cueArr[a]);
            }
        }
        return Collections.emptyList();
    }
}
