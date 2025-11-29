package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* loaded from: classes.dex */
public final class HlsSampleStream implements SampleStream {

    /* renamed from: a */
    public final int f17369a;

    /* renamed from: b */
    public final HlsSampleStreamWrapper f17370b;

    /* renamed from: c */
    public int f17371c = -1;

    public HlsSampleStream(HlsSampleStreamWrapper hlsSampleStreamWrapper, int i) {
        this.f17370b = hlsSampleStreamWrapper;
        this.f17369a = i;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public void mo27158a() throws IOException {
        int i = this.f17371c;
        if (i == -2) {
            throw new SampleQueueMappingException(this.f17370b.m27512f().m27960a(this.f17369a).m27966a(0).f13932l);
        } else if (i == -1) {
            this.f17370b.m27502o();
        } else if (i != -3) {
            this.f17370b.m27510g(i);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo27156b() {
        return this.f17371c == -3 || (m27545d() && this.f17370b.m27511f(this.f17371c));
    }

    /* renamed from: c */
    public void m27546c() {
        Assertions.m25714a(this.f17371c == -1);
        this.f17371c = this.f17370b.m27543a(this.f17369a);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: d */
    public int mo27155d(long j) {
        if (m27545d()) {
            return this.f17370b.m27542a(this.f17371c, j);
        }
        return 0;
    }

    /* renamed from: e */
    public void m27544e() {
        if (this.f17371c != -1) {
            this.f17370b.m27509h(this.f17369a);
            this.f17371c = -1;
        }
    }

    /* renamed from: d */
    public final boolean m27545d() {
        int i = this.f17371c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if (this.f17371c == -3) {
            decoderInputBuffer.m29599b(4);
            return -4;
        } else if (m27545d()) {
            return this.f17370b.m27541a(this.f17371c, formatHolder, decoderInputBuffer, i);
        } else {
            return -3;
        }
    }
}
