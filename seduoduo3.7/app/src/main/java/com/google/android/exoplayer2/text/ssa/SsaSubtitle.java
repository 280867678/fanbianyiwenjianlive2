package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SsaSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<List<Cue>> f18274a;

    /* renamed from: b */
    public final List<Long> f18275b;

    public SsaSubtitle(List<List<Cue>> list, List<Long> list2) {
        this.f18274a = list;
        this.f18275b = list2;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        int a = Util.m25322a((List<? extends Comparable<? super Long>>) this.f18275b, Long.valueOf(j), false, false);
        if (a < this.f18275b.size()) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        int b = Util.m25292b((List<? extends Comparable<? super Long>>) this.f18275b, Long.valueOf(j), true, false);
        if (b == -1) {
            return Collections.emptyList();
        }
        return this.f18274a.get(b);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return this.f18275b.size();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        boolean z = true;
        Assertions.m25714a(i >= 0);
        if (i >= this.f18275b.size()) {
            z = false;
        }
        Assertions.m25714a(z);
        return this.f18275b.get(i).longValue();
    }
}
