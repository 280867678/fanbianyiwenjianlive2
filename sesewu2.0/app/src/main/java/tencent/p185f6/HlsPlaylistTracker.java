package tencent.p185f6;

import android.net.Uri;
import java.io.IOException;

/* renamed from: tencent.f6.k */
/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: tencent.f6.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC1857a {
    }

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: tencent.f6.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC1858b {
        /* renamed from: a */
        void mo8685a();

        /* renamed from: g */
        boolean mo8684g(Uri uri, long j);
    }

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: tencent.f6.k$c */
    /* loaded from: classes.dex */
    public static final class C1859c extends IOException {
        public final Uri url;

        public C1859c(Uri uri) {
            this.url = uri;
        }
    }

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: tencent.f6.k$d */
    /* loaded from: classes.dex */
    public static final class C1860d extends IOException {
        public final Uri url;

        public C1860d(Uri uri) {
            this.url = uri;
        }
    }

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: tencent.f6.k$e */
    /* loaded from: classes.dex */
    public interface AbstractC1861e {
        /* renamed from: l */
        void mo3039l(HlsMediaPlaylist gVar);
    }
}
