package tencent.p185f6;

import java.util.List;
import tencent.p712w6.ParsingLoadable;
import tencent.p773y5.FilteringManifestParser;
import tencent.p773y5.StreamKey;

/* renamed from: tencent.f6.e */
/* loaded from: classes.dex */
public final class FilteringHlsPlaylistParserFactory implements HlsPlaylistParserFactory {

    /* renamed from: a */
    public final HlsPlaylistParserFactory f8820a;

    /* renamed from: b */
    public final List<StreamKey> f8821b;

    public FilteringHlsPlaylistParserFactory(HlsPlaylistParserFactory jVar, List<StreamKey> list) {
        this.f8820a = jVar;
        this.f8821b = list;
    }

    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3041a(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        return new FilteringManifestParser(this.f8820a.mo3041a(fVar, gVar), this.f8821b);
    }

    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: b */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3040b() {
        return new FilteringManifestParser(this.f8820a.mo3040b(), this.f8821b);
    }
}
