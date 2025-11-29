package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsDataSourceFactory;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;

/* compiled from: lambda */
/* renamed from: e.j.a.a.r0.k0.q.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C4547a implements HlsPlaylistTracker.AbstractC1478a {

    /* renamed from: a */
    public static final /* synthetic */ C4547a f15422a = new C4547a();

    private /* synthetic */ C4547a() {
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC1478a
    /* renamed from: a */
    public final HlsPlaylistTracker mo7232a(HlsDataSourceFactory gVar, LoadErrorHandlingPolicy vVar, HlsPlaylistParserFactory hVar) {
        return new DefaultHlsPlaylistTracker(gVar, vVar, hVar);
    }
}
