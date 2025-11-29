package com.google.android.exoplayer2.transformer;

import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public abstract class TransformerBaseRenderer extends BaseRenderer {

    /* renamed from: m */
    public final MuxerWrapper f18659m;

    /* renamed from: n */
    public final TransformerMediaClock f18660n;

    /* renamed from: o */
    public final Transformation f18661o;

    /* renamed from: p */
    public boolean f18662p;

    public TransformerBaseRenderer(int i, MuxerWrapper muxerWrapper, TransformerMediaClock transformerMediaClock, Transformation transformation) {
        super(i);
        this.f18659m = muxerWrapper;
        this.f18660n = transformerMediaClock;
        this.f18661o = transformation;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo25067a(Format format) {
        String str = format.f13932l;
        if (MimeTypes.m25571g(str) != getTrackType()) {
            return RendererCapabilities.m36055a(0);
        }
        if (this.f18659m.m26468a(str)) {
            return RendererCapabilities.m36055a(4);
        }
        return RendererCapabilities.m36055a(1);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public final boolean mo25064b() {
        return m30777s();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: m */
    public final MediaClock mo26427m() {
        return this.f18660n;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public final void mo25128v() {
        this.f18662p = true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public final void mo25127w() {
        this.f18662p = false;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public final void mo25159a(boolean z, boolean z2) {
        this.f18659m.m26466b();
        this.f18660n.m26426a(getTrackType(), 0L);
    }
}
