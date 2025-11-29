package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p170a.Period;
import com.google.android.exoplayer2.source.dash.p170a.RangedUri;
import com.google.android.exoplayer2.source.dash.p170a.Representation;
import com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p169a.InitializationChunk;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.e */
/* loaded from: classes.dex */
public final class DashUtil {
    /* renamed from: a */
    public static DashManifest m21914a(DataSource hVar, Uri uri) throws IOException {
        return (DashManifest) ParsingLoadable.m20435a(hVar, new DashManifestParser(), uri);
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m21913a(DataSource hVar, Period fVar) throws IOException, InterruptedException {
        int i = 2;
        Representation a = m21917a(fVar, 2);
        if (a == null) {
            i = 1;
            a = m21917a(fVar, 1);
            if (a == null) {
                return null;
            }
        }
        Format format = a.f16039d;
        Format a2 = m21916a(hVar, i, a);
        if (a2 == null) {
            return format.f13190k;
        }
        return a2.m23792a(format).f13190k;
    }

    @Nullable
    /* renamed from: a */
    public static Format m21916a(DataSource hVar, int i, Representation hVar2) throws IOException, InterruptedException {
        ChunkExtractorWrapper a = m21915a(hVar, i, hVar2, false);
        if (a == null) {
            return null;
        }
        return a.m22196c()[0];
    }

    @Nullable
    /* renamed from: b */
    public static ChunkIndex m21911b(DataSource hVar, int i, Representation hVar2) throws IOException, InterruptedException {
        ChunkExtractorWrapper a = m21915a(hVar, i, hVar2, true);
        if (a == null) {
            return null;
        }
        return (ChunkIndex) a.m22197b();
    }

    @Nullable
    /* renamed from: a */
    private static ChunkExtractorWrapper m21915a(DataSource hVar, int i, Representation hVar2, boolean z) throws IOException, InterruptedException {
        RangedUri c = hVar2.m21993c();
        if (c == null) {
            return null;
        }
        ChunkExtractorWrapper a = m21918a(i, hVar2.f16039d);
        if (z) {
            RangedUri d = hVar2.mo21991d();
            if (d == null) {
                return null;
            }
            RangedUri a2 = c.m21999a(d, hVar2.f16040e);
            if (a2 == null) {
                m21912a(hVar, hVar2, a, c);
                c = d;
            } else {
                c = a2;
            }
        }
        m21912a(hVar, hVar2, a, c);
        return a;
    }

    /* renamed from: a */
    private static void m21912a(DataSource hVar, Representation hVar2, ChunkExtractorWrapper dVar, RangedUri gVar) throws IOException, InterruptedException {
        new InitializationChunk(hVar, new DataSpec(gVar.m21998a(hVar2.f16040e), gVar.f16032a, gVar.f16033b, hVar2.mo21989f()), hVar2.f16039d, 0, null, dVar).mo20434b();
    }

    /* renamed from: a */
    private static ChunkExtractorWrapper m21918a(int i, Format format) {
        String str = format.f13186g;
        return new ChunkExtractorWrapper(str != null && (str.startsWith(MimeTypes.f18432f) || str.startsWith(MimeTypes.f18445s)) ? new MatroskaExtractor() : new FragmentedMp4Extractor(), i, format);
    }

    @Nullable
    /* renamed from: a */
    private static Representation m21917a(Period fVar, int i) {
        int a = fVar.m22000a(i);
        if (a == -1) {
            return null;
        }
        List<Representation> list = fVar.f16030c.get(a).f15993d;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private DashUtil() {
    }
}
