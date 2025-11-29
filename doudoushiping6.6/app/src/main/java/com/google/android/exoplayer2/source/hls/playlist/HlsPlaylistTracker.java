package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import java.io.IOException;

/* loaded from: classes4.dex */
public interface HlsPlaylistTracker {

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6503a {
        /* renamed from: a */
        boolean mo49127a(C6507b.C6508a aVar, boolean z);

        /* renamed from: h */
        void mo49126h();
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6504b {
        /* renamed from: a */
        void mo49125a(C6509c cVar);
    }

    @AbstractC0209ag
    /* renamed from: a */
    C6509c mo49117a(C6507b.C6508a aVar);

    /* renamed from: a */
    void mo49124a();

    /* renamed from: a */
    void mo49123a(Uri uri, AbstractC6568t.C6569a aVar, AbstractC6504b bVar);

    /* renamed from: a */
    void mo49122a(AbstractC6503a aVar);

    @AbstractC0209ag
    /* renamed from: b */
    C6507b mo49109b();

    /* renamed from: b */
    void mo49108b(AbstractC6503a aVar);

    /* renamed from: b */
    boolean mo49106b(C6507b.C6508a aVar);

    /* renamed from: c */
    long mo49104c();

    /* renamed from: c */
    void mo49102c(C6507b.C6508a aVar) throws IOException;

    /* renamed from: d */
    void mo49100d() throws IOException;

    /* renamed from: d */
    void mo49098d(C6507b.C6508a aVar);

    /* renamed from: e */
    boolean mo49096e();

    /* loaded from: classes4.dex */
    public static final class PlaylistStuckException extends IOException {
        public final String url;

        public PlaylistStuckException(String str) {
            this.url = str;
        }
    }

    /* loaded from: classes4.dex */
    public static final class PlaylistResetException extends IOException {
        public final String url;

        public PlaylistResetException(String str) {
            this.url = str;
        }
    }
}
