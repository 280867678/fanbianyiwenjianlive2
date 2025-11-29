package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.k0.g;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.r0.k0.q.e;
import e.j.a.a.r0.k0.q.h;
import e.j.a.a.v0.v;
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
        HlsPlaylistTracker a(g gVar, v vVar, h hVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        boolean a(d.a aVar, long j);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(e eVar);
    }

    long a();

    @Nullable
    e a(d.a aVar, boolean z);

    void a(Uri uri, a0.a aVar, c cVar);

    void a(b bVar);

    void a(d.a aVar);

    void b(b bVar);

    boolean b();

    boolean b(d.a aVar);

    @Nullable
    d c();

    void c(d.a aVar) throws IOException;

    void d() throws IOException;

    void stop();
}
