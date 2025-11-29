package com.kwad.sdk.pngencrypt.chunk;

import java.util.List;

/* loaded from: classes6.dex */
public final class f extends e {
    private final List<PngChunk> d;

    @Override // com.kwad.sdk.pngencrypt.chunk.e
    public final String toString() {
        return "ChunkList: written: " + a().size() + " queue: " + this.d.size();
    }
}
