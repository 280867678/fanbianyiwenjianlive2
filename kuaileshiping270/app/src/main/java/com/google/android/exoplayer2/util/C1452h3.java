package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.h3 */
/* loaded from: classes3.dex */
public class C1452h3 implements HlsPlaylistParserFactory {
    public final List<StreamKey> OooO00o;

    public C1452h3() {
        this(Collections.emptyList());
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    @NonNull
    public ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser() {
        return new FilteringManifestParser(new C1486i3(), this.OooO00o);
    }

    public C1452h3(List<StreamKey> list) {
        this.OooO00o = list;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    @NonNull
    public ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser(@NonNull HlsMasterPlaylist hlsMasterPlaylist) {
        return new FilteringManifestParser(new C1486i3(hlsMasterPlaylist), this.OooO00o);
    }
}
