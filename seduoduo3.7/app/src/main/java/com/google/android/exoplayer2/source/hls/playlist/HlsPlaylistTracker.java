package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;

/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    /* loaded from: classes.dex */
    public interface Factory {
        /* renamed from: a */
        HlsPlaylistTracker mo27365a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory);
    }

    /* loaded from: classes.dex */
    public interface PlaylistEventListener {
        /* renamed from: a */
        void mo27364a();

        /* renamed from: a */
        boolean mo27363a(Uri uri, long j);
    }

    /* loaded from: classes.dex */
    public static final class PlaylistResetException extends IOException {

        /* renamed from: a */
        public final Uri f17611a;

        public PlaylistResetException(Uri uri) {
            this.f17611a = uri;
        }
    }

    /* loaded from: classes.dex */
    public static final class PlaylistStuckException extends IOException {

        /* renamed from: a */
        public final Uri f17612a;

        public PlaylistStuckException(Uri uri) {
            this.f17612a = uri;
        }
    }

    /* loaded from: classes.dex */
    public interface PrimaryPlaylistListener {
        /* renamed from: a */
        void mo12164a(HlsMediaPlaylist hlsMediaPlaylist);
    }

    /* renamed from: a */
    long mo27376a();

    @Nullable
    /* renamed from: a */
    HlsMediaPlaylist mo27373a(Uri uri, boolean z);

    /* renamed from: a */
    void mo27375a(Uri uri) throws IOException;

    /* renamed from: a */
    void mo27374a(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, PrimaryPlaylistListener primaryPlaylistListener);

    /* renamed from: a */
    void mo27372a(PlaylistEventListener playlistEventListener);

    @Nullable
    /* renamed from: b */
    HlsMasterPlaylist mo27371b();

    /* renamed from: b */
    void mo27370b(Uri uri);

    /* renamed from: b */
    void mo27369b(PlaylistEventListener playlistEventListener);

    /* renamed from: c */
    boolean mo27368c();

    /* renamed from: c */
    boolean mo27367c(Uri uri);

    /* renamed from: d */
    void mo27366d() throws IOException;

    void stop();
}
