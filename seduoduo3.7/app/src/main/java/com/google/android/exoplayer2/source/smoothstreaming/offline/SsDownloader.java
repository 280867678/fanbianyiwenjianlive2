package com.google.android.exoplayer2.source.smoothstreaming.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class SsDownloader extends SegmentDownloader<SsManifest> {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SsDownloader(com.google.android.exoplayer2.MediaItem r2, com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory r3, java.util.concurrent.Executor r4) {
        /*
            r1 = this;
            com.google.android.exoplayer2.MediaItem$Builder r0 = r2.m30459a()
            com.google.android.exoplayer2.MediaItem$PlaybackProperties r2 = r2.f13987c
            com.google.android.exoplayer2.util.Assertions.m25717a(r2)
            com.google.android.exoplayer2.MediaItem$PlaybackProperties r2 = (com.google.android.exoplayer2.MediaItem.PlaybackProperties) r2
            android.net.Uri r2 = r2.f14042a
            android.net.Uri r2 = com.google.android.exoplayer2.util.Util.m25350a(r2)
            com.google.android.exoplayer2.MediaItem$Builder r2 = r0.m30444b(r2)
            com.google.android.exoplayer2.MediaItem r2 = r2.m30457a()
            com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser r0 = new com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser
            r0.<init>()
            r1.<init>(r2, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader.<init>(com.google.android.exoplayer2.MediaItem, com.google.android.exoplayer2.upstream.cache.CacheDataSource$Factory, java.util.concurrent.Executor):void");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.Segment> mo26979a(DataSource dataSource, SsManifest ssManifest, boolean z) {
        SsManifest.StreamElement[] streamElementArr;
        ArrayList arrayList = new ArrayList();
        for (SsManifest.StreamElement streamElement : ssManifest.f17956f) {
            for (int i = 0; i < streamElement.f17971j.length; i++) {
                for (int i2 = 0; i2 < streamElement.f17972k; i2++) {
                    arrayList.add(new SegmentDownloader.Segment(streamElement.m27005b(i2), new DataSpec(streamElement.m27008a(i, i2))));
                }
            }
        }
        return arrayList;
    }

    public SsDownloader(MediaItem mediaItem, ParsingLoadable.Parser<SsManifest> parser, CacheDataSource.Factory factory, Executor executor) {
        super(mediaItem, parser, factory, executor);
    }
}
