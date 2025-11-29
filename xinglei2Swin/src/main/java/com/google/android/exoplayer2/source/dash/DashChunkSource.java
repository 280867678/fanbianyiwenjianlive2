package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;

public interface DashChunkSource extends ChunkSource {
    void updateManifest(DashManifest dashManifest, int i);
}
