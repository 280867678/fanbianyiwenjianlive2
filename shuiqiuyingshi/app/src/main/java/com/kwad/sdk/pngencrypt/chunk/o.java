package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;

/* loaded from: classes6.dex */
public final class o extends p {
    private byte h;

    public o(com.kwad.sdk.pngencrypt.k kVar) {
        super("sTER", kVar);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        if (dVar.f3671a == 1) {
            this.h = dVar.d[0];
            return;
        }
        throw new PngjException("bad chunk length " + dVar);
    }
}
