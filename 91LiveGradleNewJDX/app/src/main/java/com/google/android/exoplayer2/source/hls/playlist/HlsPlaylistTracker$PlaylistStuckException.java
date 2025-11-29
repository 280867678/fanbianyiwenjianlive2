package com.google.android.exoplayer2.source.hls.playlist;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class HlsPlaylistTracker$PlaylistStuckException extends IOException {
    public final String url;

    public HlsPlaylistTracker$PlaylistStuckException(String str) {
        this.url = str;
    }
}
