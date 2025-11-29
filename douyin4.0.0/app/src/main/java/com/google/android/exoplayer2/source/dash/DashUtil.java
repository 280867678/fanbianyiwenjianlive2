package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.dash.p190a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p190a.Period;
import com.google.android.exoplayer2.source.dash.p190a.RangedUri;
import com.google.android.exoplayer2.source.dash.p190a.Representation;
import com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p189a.InitializationChunk;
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
    public static DashManifest m24499a(DataSource hVar, Uri uri) throws IOException {
        return (DashManifest) ParsingLoadable.m23020a(hVar, new DashManifestParser(), uri);
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m24498a(DataSource hVar, Period fVar) throws IOException, InterruptedException {
        int i = 2;
        Representation a = m24502a(fVar, 2);
        if (a == null) {
            i = 1;
            a = m24502a(fVar, 1);
            if (a == null) {
                return null;
            }
        }
        Format format = a.f18065d;
        Format a2 = m24501a(hVar, i, a);
        if (a2 == null) {
            return format.f15216k;
        }
        return a2.m26377a(format).f15216k;
    }

    @Nullable
    /* renamed from: a */
    public static Format m24501a(DataSource hVar, int i, Representation hVar2) throws IOException, InterruptedException {
        ChunkExtractorWrapper a = m24500a(hVar, i, hVar2, false);
        if (a == null) {
            return null;
        }
        return a.m24781c()[0];
    }

    @Nullable
    /* renamed from: b */
    public static ChunkIndex m24496b(DataSource hVar, int i, Representation hVar2) throws IOException, InterruptedException {
        ChunkExtractorWrapper a = m24500a(hVar, i, hVar2, true);
        if (a == null) {
            return null;
        }
        return (ChunkIndex) a.m24782b();
    }

    @Nullable
    /* renamed from: a */
    private static ChunkExtractorWrapper m24500a(DataSource hVar, int i, Representation hVar2, boolean z) throws IOException, InterruptedException {
        RangedUri c = hVar2.m24578c();
        if (c == null) {
            return null;
        }
        ChunkExtractorWrapper a = m24503a(i, hVar2.f18065d);
        if (z) {
            RangedUri d = hVar2.mo24576d();
            if (d == null) {
                return null;
            }
            RangedUri a2 = c.m24584a(d, hVar2.f18066e);
            if (a2 == null) {
                m24497a(hVar, hVar2, a, c);
                c = d;
            } else {
                c = a2;
            }
        }
        m24497a(hVar, hVar2, a, c);
        return a;
    }

    /* renamed from: a */
    private static void m24497a(DataSource hVar, Representation hVar2, ChunkExtractorWrapper dVar, RangedUri gVar) throws IOException, InterruptedException {
        new InitializationChunk(hVar, new DataSpec(gVar.m24583a(hVar2.f18066e), gVar.f18058a, gVar.f18059b, hVar2.mo24574f()), hVar2.f18065d, 0, null, dVar).mo23019b();
    }

    /* renamed from: a */
    private static ChunkExtractorWrapper m24503a(int i, Format format) {
        String str = format.f15212g;
        return new ChunkExtractorWrapper(str != null && (str.startsWith(MimeTypes.f20458f) || str.startsWith(MimeTypes.f20471s)) ? new MatroskaExtractor() : new FragmentedMp4Extractor(), i, format);
    }

    @Nullable
    /* renamed from: a */
    private static Representation m24502a(Period fVar, int i) {
        int a = fVar.m24585a(i);
        if (a == -1) {
            return null;
        }
        List<Representation> list = fVar.f18056c.get(a).f18019d;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private DashUtil() {
    }
}
