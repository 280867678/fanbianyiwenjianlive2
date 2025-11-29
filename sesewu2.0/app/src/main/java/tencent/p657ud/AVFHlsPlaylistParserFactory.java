package tencent.p657ud;

import tencent.p185f6.HlsMasterPlaylist;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylist;
import tencent.p185f6.HlsPlaylistParserFactory;
import tencent.p712w6.ParsingLoadable;

/* renamed from: tencent.ud.c */
/* loaded from: classes.dex */
public final class AVFHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3041a(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        return new AVFHlsPlaylistParser(fVar, gVar);
    }

    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: b */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3040b() {
        return new AVFHlsPlaylistParser(HlsMasterPlaylist.f8822n, null);
    }
}
