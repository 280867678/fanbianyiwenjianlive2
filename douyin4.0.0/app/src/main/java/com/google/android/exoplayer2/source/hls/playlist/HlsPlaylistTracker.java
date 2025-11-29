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
    public interface AbstractC2710a {
        /* renamed from: a */
        boolean mo24282a(HlsMasterPlaylist.C2713a aVar, boolean z);

        /* renamed from: h */
        void mo24281h();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$b */
    /* loaded from: classes.dex */
    public interface AbstractC2711b {
        /* renamed from: a */
        void mo24280a(HlsMediaPlaylist hlsMediaPlaylist);
    }

    @Nullable
    /* renamed from: a */
    HlsMediaPlaylist mo24270a(HlsMasterPlaylist.C2713a aVar);

    /* renamed from: a */
    void mo24278a();

    /* renamed from: a */
    void mo24277a(Uri uri, MediaSourceEventListener.C2745a aVar, AbstractC2711b bVar);

    /* renamed from: a */
    void mo24275a(AbstractC2710a aVar);

    @Nullable
    /* renamed from: b */
    HlsMasterPlaylist mo24263b();

    /* renamed from: b */
    void mo24261b(AbstractC2710a aVar);

    /* renamed from: b */
    boolean mo24259b(HlsMasterPlaylist.C2713a aVar);

    /* renamed from: c */
    long mo24258c();

    /* renamed from: c */
    void mo24255c(HlsMasterPlaylist.C2713a aVar) throws IOException;

    /* renamed from: d */
    void mo24254d() throws IOException;

    /* renamed from: d */
    void mo24251d(HlsMasterPlaylist.C2713a aVar);

    /* renamed from: e */
    boolean mo24250e();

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
