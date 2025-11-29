package p013c.p017b.p018a.p019a.p040j.p042b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import java.util.List;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.b.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0923a implements ChunkExtractor.Factory {

    /* renamed from: a */
    public static final /* synthetic */ C0923a f6819a = new C0923a();

    private /* synthetic */ C0923a() {
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    /* renamed from: a */
    public final ChunkExtractor mo27900a(int i, Format format, boolean z, List list, TrackOutput trackOutput) {
        return BundledChunkExtractor.m27906a(i, format, z, list, trackOutput);
    }
}
