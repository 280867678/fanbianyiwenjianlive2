package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.t;
import java.io.IOException;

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

    /* loaded from: classes.dex */
    public interface a {
        boolean a(b.a aVar, boolean z);

        void g();
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(HlsMediaPlaylist hlsMediaPlaylist);
    }

    long a();

    @Nullable
    HlsMediaPlaylist a(b.a aVar);

    void a(Uri uri, t.a aVar, b bVar);

    void a(a aVar);

    void b(a aVar);

    void b(b.a aVar);

    boolean b();

    @Nullable
    com.google.android.exoplayer2.source.hls.playlist.b c();

    boolean c(b.a aVar);

    void d() throws IOException;

    void d(b.a aVar) throws IOException;

    void stop();
}
