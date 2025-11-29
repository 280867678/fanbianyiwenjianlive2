package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.e;
import java.util.List;

/* compiled from: SubtitleOutputBuffer.java */
/* loaded from: classes.dex */
public abstract class g extends e implements c {
    private c r0;
    private long s0;

    public void a(long j, c cVar, long j2) {
        this.p0 = j;
        this.r0 = cVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.p0;
        }
        this.s0 = j2;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        return this.r0.b(j - this.s0);
    }

    @Override // com.google.android.exoplayer2.decoder.e
    public abstract void i();

    @Override // com.google.android.exoplayer2.decoder.a
    public void b() {
        super.b();
        this.r0 = null;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return this.r0.a();
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        return this.r0.a(i) + this.s0;
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        return this.r0.a(j - this.s0);
    }
}
