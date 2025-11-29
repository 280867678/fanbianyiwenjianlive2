package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p194p0.FilteringManifestParser;
import p067e.p170j.p171a.p172a.p194p0.StreamKey;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;

/* renamed from: e.j.a.a.r0.k0.q.b */
/* loaded from: classes.dex */
public final class DefaultHlsPlaylistParserFactory implements HlsPlaylistParserFactory {

    /* renamed from: a */
    public final List<StreamKey> f15423a;

    public DefaultHlsPlaylistParserFactory() {
        this(Collections.emptyList());
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC4630a<HlsPlaylist> mo7157a() {
        return new FilteringManifestParser(new HlsPlaylistParser(), this.f15423a);
    }

    public DefaultHlsPlaylistParserFactory(List<StreamKey> list) {
        this.f15423a = list;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC4630a<HlsPlaylist> mo7156a(HlsMasterPlaylist dVar) {
        return new FilteringManifestParser(new HlsPlaylistParser(dVar), this.f15423a);
    }
}
