package p013c.p017b.p018a.p019a.p040j.p042b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.MediaParserChunkExtractor;
import java.util.List;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.b.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0924b implements ChunkExtractor.Factory {

    /* renamed from: a */
    public static final /* synthetic */ C0924b f6820a = new C0924b();

    private /* synthetic */ C0924b() {
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    /* renamed from: a */
    public final ChunkExtractor mo27900a(int i, Format format, boolean z, List list, TrackOutput trackOutput) {
        return MediaParserChunkExtractor.m27862a(i, format, z, list, trackOutput);
    }
}
