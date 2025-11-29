package com.google.android.exoplayer2.text.tx3g;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Tx3gSubtitle implements Subtitle {

    /* renamed from: a */
    public static final Tx3gSubtitle f18361a = new Tx3gSubtitle();

    /* renamed from: b */
    public final List<Cue> f18362b;

    public Tx3gSubtitle(Cue cue) {
        this.f18362b = Collections.singletonList(cue);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        Assertions.m25714a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        return j >= 0 ? this.f18362b : Collections.emptyList();
    }

    public Tx3gSubtitle() {
        this.f18362b = Collections.emptyList();
    }
}
