package com.google.android.exoplayer2.text.pgs;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

/* loaded from: classes.dex */
public final class PgsSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<Cue> f18234a;

    public PgsSubtitle(List<Cue> list) {
        this.f18234a = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        return this.f18234a;
    }
}
