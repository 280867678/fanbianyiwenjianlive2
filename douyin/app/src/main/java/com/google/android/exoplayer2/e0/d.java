package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: DummyTrackOutput.java */
/* loaded from: classes.dex */
public final class d implements o {
    @Override // com.google.android.exoplayer2.e0.o
    public int a(f fVar, int i, boolean z) throws IOException, InterruptedException {
        int b2 = fVar.b(i);
        if (b2 != -1) {
            return b2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(long j, int i, int i2, int i3, o.a aVar) {
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(Format format) {
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(q qVar, int i) {
        qVar.f(i);
    }
}
