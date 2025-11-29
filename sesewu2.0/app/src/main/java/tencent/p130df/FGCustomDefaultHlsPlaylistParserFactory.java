package tencent.p130df;

import tencent.p185f6.HlsMasterPlaylist;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylist;
import tencent.p185f6.HlsPlaylistParserFactory;
import tencent.p712w6.ParsingLoadable;

/* renamed from: tencent.df.a */
/* loaded from: classes.dex */
public final class FGCustomDefaultHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3041a(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        return new FGCustomHlsPlaylistParser(fVar, gVar);
    }

    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: b */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3040b() {
        return new FGCustomHlsPlaylistParser(HlsMasterPlaylist.f8822n, null);
    }
}
