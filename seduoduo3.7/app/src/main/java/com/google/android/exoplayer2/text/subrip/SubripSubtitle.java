package com.google.android.exoplayer2.text.subrip;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SubripSubtitle implements Subtitle {

    /* renamed from: a */
    public final Cue[] f18280a;

    /* renamed from: b */
    public final long[] f18281b;

    public SubripSubtitle(Cue[] cueArr, long[] jArr) {
        this.f18280a = cueArr;
        this.f18281b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        int a = Util.m25314a(this.f18281b, j, false, false);
        if (a < this.f18281b.length) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        int b = Util.m25288b(this.f18281b, j, true, false);
        if (b != -1) {
            Cue[] cueArr = this.f18280a;
            if (cueArr[b] != Cue.f18010a) {
                return Collections.singletonList(cueArr[b]);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return this.f18281b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        boolean z = true;
        Assertions.m25714a(i >= 0);
        if (i >= this.f18281b.length) {
            z = false;
        }
        Assertions.m25714a(z);
        return this.f18281b[i];
    }
}
