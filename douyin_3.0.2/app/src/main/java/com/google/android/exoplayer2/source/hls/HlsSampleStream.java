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
    private final int f16375a;

    /* renamed from: b */
    private final HlsSampleStreamWrapper f16376b;

    /* renamed from: c */
    private int f16377c = -1;

    public HlsSampleStream(HlsSampleStreamWrapper mVar, int i) {
        this.f16376b = mVar;
        this.f16375a = i;
    }

    /* renamed from: a */
    public void m21754a() {
        Assertions.m20402a(this.f16377c == -1);
        this.f16377c = this.f16376b.m21751a(this.f16375a);
    }

    /* renamed from: d */
    public void m21753d() {
        if (this.f16377c != -1) {
            this.f16376b.m21732b(this.f16375a);
            this.f16377c = -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo21348b() {
        return this.f16377c == -3 || (m21752e() && this.f16376b.m21726c(this.f16377c));
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo21347c() throws IOException {
        if (this.f16377c != -2) {
            this.f16376b.m21722i();
            return;
        }
        throw new SampleQueueMappingException(this.f16376b.m21724f().m22210a(this.f16375a).m22215a(0).f13187h);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m21752e()) {
            return this.f16376b.m21749a(this.f16377c, mVar, decoderInputBuffer, z);
        }
        return -3;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo21349a_(long j) {
        if (m21752e()) {
            return this.f16376b.m21750a(this.f16377c, j);
        }
        return 0;
    }

    /* renamed from: e */
    private boolean m21752e() {
        int i = this.f16377c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }
}
