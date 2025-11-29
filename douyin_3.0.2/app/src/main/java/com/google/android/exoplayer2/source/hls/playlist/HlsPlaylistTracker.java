package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import java.io.IOException;

/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$a */
    /* loaded from: classes.dex */
    public interface AbstractC2348a {
        /* renamed from: a */
        boolean mo21697a(HlsMasterPlaylist.C2351a aVar, boolean z);

        /* renamed from: h */
        void mo21696h();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$b */
    /* loaded from: classes.dex */
    public interface AbstractC2349b {
        /* renamed from: a */
        void mo21695a(HlsMediaPlaylist hlsMediaPlaylist);
    }

    @Nullable
    /* renamed from: a */
    HlsMediaPlaylist mo21685a(HlsMasterPlaylist.C2351a aVar);

    /* renamed from: a */
    void mo21693a();

    /* renamed from: a */
    void mo21692a(Uri uri, MediaSourceEventListener.C2383a aVar, AbstractC2349b bVar);

    /* renamed from: a */
    void mo21690a(AbstractC2348a aVar);

    @Nullable
    /* renamed from: b */
    HlsMasterPlaylist mo21678b();

    /* renamed from: b */
    void mo21676b(AbstractC2348a aVar);

    /* renamed from: b */
    boolean mo21674b(HlsMasterPlaylist.C2351a aVar);

    /* renamed from: c */
    long mo21673c();

    /* renamed from: c */
    void mo21670c(HlsMasterPlaylist.C2351a aVar) throws IOException;

    /* renamed from: d */
    void mo21669d() throws IOException;

    /* renamed from: d */
    void mo21666d(HlsMasterPlaylist.C2351a aVar);

    /* renamed from: e */
    boolean mo21665e();

    /* loaded from: classes.dex */
    public static final class PlaylistStuckException extends IOException {
        public final String url;

        public PlaylistStuckException(String str) {
            this.url = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class PlaylistResetException extends IOException {
        public final String url;

        public PlaylistResetException(String str) {
            this.url = str;
        }
    }
}
