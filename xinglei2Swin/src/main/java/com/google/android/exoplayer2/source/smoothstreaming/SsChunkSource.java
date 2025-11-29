package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;

public interface SsChunkSource extends ChunkSource {
    void updateManifest(SsManifest ssManifest);
}
