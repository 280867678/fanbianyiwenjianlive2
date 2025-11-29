package com.google.android.exoplayer2.transformer;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class TransformerVideoRenderer extends TransformerBaseRenderer {

    /* renamed from: q */
    public final DecoderInputBuffer f18665q = new DecoderInputBuffer(2);
    @Nullable

    /* renamed from: r */
    public SampleTransformer f18666r;

    /* renamed from: s */
    public boolean f18667s;

    /* renamed from: t */
    public boolean f18668t;

    /* renamed from: u */
    public boolean f18669u;

    public TransformerVideoRenderer(MuxerWrapper muxerWrapper, TransformerMediaClock transformerMediaClock, Transformation transformation) {
        super(2, muxerWrapper, transformerMediaClock, transformation);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) {
        if (this.f18662p && !mo25063c()) {
            if (!this.f18667s) {
                FormatHolder p = m30780p();
                if (m30785a(p, this.f18665q, 2) == -5) {
                    Format format = p.f13978b;
                    Assertions.m25717a(format);
                    Format format2 = format;
                    this.f18667s = true;
                    if (this.f18661o.f18629c) {
                        this.f18666r = new SefSlowMotionVideoSampleTransformer(format2);
                    }
                    this.f18659m.m26469a(format2);
                } else {
                    return;
                }
            }
            do {
                if (this.f18668t || m26425x()) {
                    MuxerWrapper muxerWrapper = this.f18659m;
                    int trackType = getTrackType();
                    DecoderInputBuffer decoderInputBuffer = this.f18665q;
                    this.f18668t = !muxerWrapper.m26470a(trackType, decoderInputBuffer.f14851c, decoderInputBuffer.m29592g(), this.f18665q.f14853e);
                } else {
                    return;
                }
            } while (!this.f18668t);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f18669u;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TransformerVideoRenderer";
    }

    /* renamed from: x */
    public final boolean m26425x() {
        this.f18665q.mo26949c();
        int a = m30785a(m30780p(), this.f18665q, 0);
        if (a == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        } else if (a == -3) {
            return false;
        } else {
            if (this.f18665q.m29593f()) {
                this.f18669u = true;
                this.f18659m.m26465b(getTrackType());
                return false;
            }
            this.f18660n.m26426a(getTrackType(), this.f18665q.f14853e);
            ByteBuffer byteBuffer = this.f18665q.f14851c;
            Assertions.m25717a(byteBuffer);
            byteBuffer.flip();
            SampleTransformer sampleTransformer = this.f18666r;
            if (sampleTransformer != null) {
                sampleTransformer.mo26461a(this.f18665q);
            }
            return true;
        }
    }
}
