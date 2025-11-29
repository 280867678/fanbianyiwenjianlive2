package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;

/* compiled from: HlsSampleStream.java */
/* loaded from: classes.dex */
final class l implements x {
    private final int o0;
    private final m p0;
    private int q0 = -1;

    public l(m mVar, int i) {
        this.p0 = mVar;
        this.o0 = i;
    }

    @Override // com.google.android.exoplayer2.source.x
    public void a() throws IOException {
        if (this.q0 != -2) {
            this.p0.i();
            return;
        }
        throw new SampleQueueMappingException(this.p0.e().a(this.o0).a(0).t0);
    }

    public void b() {
        a.a(this.q0 == -1);
        this.q0 = this.p0.a(this.o0);
    }

    public void c() {
        if (this.q0 != -1) {
            this.p0.c(this.o0);
            this.q0 = -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.x
    public int d(long j) {
        if (d()) {
            return this.p0.a(this.q0, j);
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.source.x
    public boolean isReady() {
        return this.q0 == -3 || (d() && this.p0.b(this.q0));
    }

    private boolean d() {
        int i = this.q0;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.source.x
    public int a(com.google.android.exoplayer2.l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (d()) {
            return this.p0.a(this.q0, lVar, decoderInputBuffer, z);
        }
        return -3;
    }
}
