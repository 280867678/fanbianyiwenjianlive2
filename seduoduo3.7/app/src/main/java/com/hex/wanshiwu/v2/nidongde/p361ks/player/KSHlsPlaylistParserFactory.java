package com.hex.wanshiwu.v2.nidongde.p361ks.player;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.upstream.ParsingLoadable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.player.KSHlsPlaylistParserFactory */
/* loaded from: classes2.dex */
public final class KSHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.Parser<HlsPlaylist> mo12125a() {
        return new KSHlsPlaylistParser();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.Parser<HlsPlaylist> mo12124a(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        return new KSHlsPlaylistParser(hlsMasterPlaylist, hlsMediaPlaylist);
    }
}
