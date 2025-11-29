package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.hls.l */
/* loaded from: classes.dex */
final class HlsSampleStream implements SampleStream {

    /* renamed from: a */
    private final int f18401a;

    /* renamed from: b */
    private final HlsSampleStreamWrapper f18402b;

    /* renamed from: c */
    private int f18403c = -1;

    public HlsSampleStream(HlsSampleStreamWrapper mVar, int i) {
        this.f18402b = mVar;
        this.f18401a = i;
    }

    /* renamed from: a */
    public void m24339a() {
        Assertions.m22987a(this.f18403c == -1);
        this.f18403c = this.f18402b.m24336a(this.f18401a);
    }

    /* renamed from: d */
    public void m24338d() {
        if (this.f18403c != -1) {
            this.f18402b.m24317b(this.f18401a);
            this.f18403c = -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo23933b() {
        return this.f18403c == -3 || (m24337e() && this.f18402b.m24311c(this.f18403c));
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo23932c() throws IOException {
        if (this.f18403c != -2) {
            this.f18402b.m24307i();
            return;
        }
        throw new SampleQueueMappingException(this.f18402b.m24309f().m24795a(this.f18401a).m24800a(0).f15213h);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m24337e()) {
            return this.f18402b.m24334a(this.f18403c, mVar, decoderInputBuffer, z);
        }
        return -3;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo23934a_(long j) {
        if (m24337e()) {
            return this.f18402b.m24335a(this.f18403c, j);
        }
        return 0;
    }

    /* renamed from: e */
    private boolean m24337e() {
        int i = this.f18403c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }
}
