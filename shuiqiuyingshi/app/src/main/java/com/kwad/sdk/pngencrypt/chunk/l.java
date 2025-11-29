package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class l extends p {
    private long h;
    private long i;
    private int j;

    public l(com.kwad.sdk.pngencrypt.k kVar) {
        super("oFFs", kVar);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        if (dVar.f3671a != 9) {
            throw new PngjException("bad chunk length " + dVar);
        }
        long c = com.kwad.sdk.pngencrypt.n.c(dVar.d, 0);
        this.h = c;
        if (c < 0) {
            this.h = c + IjkMediaMeta.AV_CH_WIDE_RIGHT;
        }
        long c2 = com.kwad.sdk.pngencrypt.n.c(dVar.d, 4);
        this.i = c2;
        if (c2 < 0) {
            this.i = c2 + IjkMediaMeta.AV_CH_WIDE_RIGHT;
        }
        this.j = com.kwad.sdk.pngencrypt.n.a(dVar.d, 8);
    }
}
