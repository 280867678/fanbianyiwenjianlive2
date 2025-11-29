package com.google.android.exoplayer2.source.dash.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.offline.DownloadException;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.DashUtil;
import com.google.android.exoplayer2.source.dash.DashWrappingSegmentIndex;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class DashDownloader extends SegmentDownloader<DashManifest> {
    public DashDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new DashManifestParser(), factory, executor);
    }

    public DashDownloader(MediaItem mediaItem, ParsingLoadable.Parser<DashManifest> parser, CacheDataSource.Factory factory, Executor executor) {
        super(mediaItem, parser, factory, executor);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.Segment> mo26979a(DataSource dataSource, DashManifest dashManifest, boolean z) throws IOException, InterruptedException {
        ArrayList<SegmentDownloader.Segment> arrayList = new ArrayList<>();
        for (int i = 0; i < dashManifest.m27729a(); i++) {
            Period a = dashManifest.m27728a(i);
            long a2 = C2980C.m30775a(a.f17187b);
            long c = dashManifest.m27725c(i);
            List<AdaptationSet> list = a.f17188c;
            for (int i2 = 0; i2 < list.size(); i2++) {
                list = list;
                m27618a(dataSource, list.get(i2), a2, c, z, arrayList);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m27618a(DataSource dataSource, AdaptationSet adaptationSet, long j, long j2, boolean z, ArrayList<SegmentDownloader.Segment> arrayList) throws IOException, InterruptedException {
        IOException e;
        DashSegmentIndex a;
        AdaptationSet adaptationSet2 = adaptationSet;
        int i = 0;
        while (i < adaptationSet2.f17149c.size()) {
            Representation representation = adaptationSet2.f17149c.get(i);
            try {
                a = m27619a(dataSource, adaptationSet2.f17148b, representation, z);
            } catch (IOException e2) {
                e = e2;
            }
            if (a != null) {
                long c = a.mo27627c(j2);
                if (c != -1) {
                    String str = representation.f17202c;
                    RangedUri f = representation.m27650f();
                    if (f != null) {
                        m27620a(j, str, f, arrayList);
                    }
                    RangedUri e3 = representation.mo27647e();
                    if (e3 != null) {
                        m27620a(j, str, e3, arrayList);
                    }
                    long b = a.mo27630b();
                    long j3 = (c + b) - 1;
                    for (long j4 = b; j4 <= j3; j4++) {
                        m27620a(j + a.mo27632a(j4), str, a.mo27629b(j4), arrayList);
                    }
                    i++;
                    adaptationSet2 = adaptationSet;
                } else {
                    throw new DownloadException("Unbounded segment index");
                }
            } else {
                try {
                    throw new DownloadException("Missing segment index");
                    break;
                } catch (IOException e4) {
                    e = e4;
                    if (z) {
                        i++;
                        adaptationSet2 = adaptationSet;
                    } else {
                        throw e;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m27620a(long j, String str, RangedUri rangedUri, ArrayList<SegmentDownloader.Segment> arrayList) {
        arrayList.add(new SegmentDownloader.Segment(j, new DataSpec(rangedUri.m27654a(str), rangedUri.f17196a, rangedUri.f17197b)));
    }

    @Nullable
    /* renamed from: a */
    public final DashSegmentIndex m27619a(final DataSource dataSource, final int i, final Representation representation, boolean z) throws IOException, InterruptedException {
        DashSegmentIndex d = representation.mo27648d();
        if (d != null) {
            return d;
        }
        ChunkIndex chunkIndex = (ChunkIndex) m28319a(new RunnableFutureTask<ChunkIndex, IOException>(this) { // from class: com.google.android.exoplayer2.source.dash.offline.DashDownloader.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* renamed from: d */
            public ChunkIndex mo25455d() throws IOException {
                return DashUtil.m27782a(dataSource, i, representation);
            }
        }, z);
        if (chunkIndex == null) {
            return null;
        }
        return new DashWrappingSegmentIndex(chunkIndex, representation.f17203d);
    }
}
