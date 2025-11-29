package com.google.android.exoplayer2.source.dash;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* loaded from: classes.dex */
public final class DashUtil {
    /* renamed from: a */
    public static DataSpec m27783a(Representation representation, RangedUri rangedUri, int i) {
        return new DataSpec.Builder().m26005a(rangedUri.m27654a(representation.f17202c)).m26000b(rangedUri.f17196a).m26006a(rangedUri.f17197b).m26004a(representation.mo27649c()).m26007a(i).m26008a();
    }

    /* JADX WARN: Finally extract failed */
    @Nullable
    /* renamed from: a */
    public static ChunkIndex m27782a(DataSource dataSource, int i, Representation representation) throws IOException {
        if (representation.m27650f() == null) {
            return null;
        }
        ChunkExtractor a = m27785a(i, representation.f17201b);
        try {
            m27784a(a, dataSource, representation, true);
            a.release();
            return a.mo27857b();
        } catch (Throwable th) {
            a.release();
            throw th;
        }
    }

    /* renamed from: a */
    public static void m27784a(ChunkExtractor chunkExtractor, DataSource dataSource, Representation representation, boolean z) throws IOException {
        RangedUri f = representation.m27650f();
        Assertions.m25717a(f);
        RangedUri rangedUri = f;
        if (z) {
            RangedUri e = representation.mo27647e();
            if (e != null) {
                RangedUri a = rangedUri.m27655a(e, representation.f17202c);
                if (a == null) {
                    m27781a(dataSource, representation, chunkExtractor, rangedUri);
                    rangedUri = e;
                } else {
                    rangedUri = a;
                }
            } else {
                return;
            }
        }
        m27781a(dataSource, representation, chunkExtractor, rangedUri);
    }

    /* renamed from: a */
    public static void m27781a(DataSource dataSource, Representation representation, ChunkExtractor chunkExtractor, RangedUri rangedUri) throws IOException {
        new InitializationChunk(dataSource, m27783a(representation, rangedUri, 0), representation.f17201b, 0, null, chunkExtractor).mo25426a();
    }

    /* renamed from: a */
    public static ChunkExtractor m27785a(int i, Format format) {
        String str = format.f13931k;
        return new BundledChunkExtractor(str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm")) ? new MatroskaExtractor() : new FragmentedMp4Extractor(), i, format);
    }
}
