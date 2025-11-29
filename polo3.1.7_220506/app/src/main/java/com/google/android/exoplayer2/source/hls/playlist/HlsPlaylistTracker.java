package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsDataSourceFactory;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMediaPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsPlaylistParserFactory;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;

/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    /* loaded from: classes.dex */
    public static final class PlaylistResetException extends IOException {
        public final String url;

        public PlaylistResetException(String str) {
            this.url = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class PlaylistStuckException extends IOException {
        public final String url;

        public PlaylistStuckException(String str) {
            this.url = str;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$a */
    /* loaded from: classes.dex */
    public interface AbstractC1478a {
        /* renamed from: a */
        HlsPlaylistTracker mo7232a(HlsDataSourceFactory gVar, LoadErrorHandlingPolicy vVar, HlsPlaylistParserFactory hVar);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$b */
    /* loaded from: classes.dex */
    public interface AbstractC1479b {
        /* renamed from: a */
        void mo7293a();

        /* renamed from: a */
        boolean mo7288a(HlsMasterPlaylist.C4549a aVar, long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$c */
    /* loaded from: classes.dex */
    public interface AbstractC1480c {
        /* renamed from: a */
        void mo7284a(HlsMediaPlaylist eVar);
    }

    /* renamed from: a */
    long mo7231a();

    @Nullable
    /* renamed from: a */
    HlsMediaPlaylist mo7221a(HlsMasterPlaylist.C4549a aVar, boolean z);

    /* renamed from: a */
    void mo7230a(Uri uri, MediaSourceEventListener.C4483a aVar, AbstractC1480c cVar);

    /* renamed from: a */
    void mo7229a(AbstractC1479b bVar);

    /* renamed from: a */
    void mo7224a(HlsMasterPlaylist.C4549a aVar);

    /* renamed from: b */
    void mo7214b(AbstractC1479b bVar);

    /* renamed from: b */
    boolean mo7215b();

    /* renamed from: b */
    boolean mo7212b(HlsMasterPlaylist.C4549a aVar);

    @Nullable
    /* renamed from: c */
    HlsMasterPlaylist mo7210c();

    /* renamed from: c */
    void mo7208c(HlsMasterPlaylist.C4549a aVar) throws IOException;

    /* renamed from: d */
    void mo7206d() throws IOException;

    void stop();
}
