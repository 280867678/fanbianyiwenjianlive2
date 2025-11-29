package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.m;
import java.io.IOException;

/* compiled from: EmptySampleStream.java */
/* loaded from: classes.dex */
public final class f implements n {
    @Override // com.google.android.exoplayer2.source.n
    public int a(m mVar, db dbVar, boolean z) {
        dbVar.e(4);
        return -4;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.n
    public int d(long j) {
        return 0;
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean isReady() {
        return true;
    }
}
