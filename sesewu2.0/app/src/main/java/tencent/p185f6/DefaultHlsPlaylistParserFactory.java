package tencent.p185f6;

import tencent.p712w6.ParsingLoadable;

/* renamed from: tencent.f6.c */
/* loaded from: classes.dex */
public final class DefaultHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: a */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3041a(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        return new HlsPlaylistParser(fVar, gVar);
    }

    @Override // tencent.p185f6.HlsPlaylistParserFactory
    /* renamed from: b */
    public ParsingLoadable.AbstractC6151a<HlsPlaylist> mo3040b() {
        return new HlsPlaylistParser();
    }
}
