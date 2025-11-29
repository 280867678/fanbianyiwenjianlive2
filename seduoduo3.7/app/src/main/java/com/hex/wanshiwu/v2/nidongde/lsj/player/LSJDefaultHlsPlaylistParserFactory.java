package com.hex.wanshiwu.v2.nidongde.lsj.player;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.upstream.ParsingLoadable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.player.LSJDefaultHlsPlaylistParserFactory */
/* loaded from: classes2.dex */
public final class LSJDefaultHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.Parser<HlsPlaylist> mo12125a() {
        return new LSJHlsPlaylistParser();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.Parser<HlsPlaylist> mo12124a(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        return new LSJHlsPlaylistParser(hlsMasterPlaylist, hlsMediaPlaylist);
    }
}
