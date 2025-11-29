package p013c.p017b.p018a.p019a.p040j.p044d.p045a;

import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.d.a.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0931b implements HlsPlaylistTracker.Factory {

    /* renamed from: a */
    public static final /* synthetic */ C0931b f6831a = new C0931b();

    private /* synthetic */ C0931b() {
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory
    /* renamed from: a */
    public final HlsPlaylistTracker mo27365a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory);
    }
}
