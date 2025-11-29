package defpackage;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import defpackage.pe;
import java.io.IOException;

/* compiled from: HlsPlaylistTracker.java */
/* renamed from: te  reason: default package */
/* loaded from: classes.dex */
public interface te {

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: te$a */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: HlsPlaylistTracker.java */
    /* renamed from: te$b */
    /* loaded from: classes.dex */
    public interface b {
    }

    long a();

    @Nullable
    qe a(pe.a aVar);

    void a(Uri uri, k.a aVar, b bVar);

    void a(a aVar);

    void b(pe.a aVar);

    void b(a aVar);

    boolean b();

    @Nullable
    pe c();

    boolean c(pe.a aVar);

    void d() throws IOException;

    void d(pe.a aVar) throws IOException;

    void stop();
}
