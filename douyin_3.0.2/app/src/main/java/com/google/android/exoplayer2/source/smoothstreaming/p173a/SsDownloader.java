package com.google.android.exoplayer2.source.smoothstreaming.p173a;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsUtil;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.StreamKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.c */
/* loaded from: classes.dex */
public final class SsDownloader extends SegmentDownloader<SsManifest, StreamKey> {
    public SsDownloader(Uri uri, List<StreamKey> list, DownloaderConstructorHelper eVar) {
        super(SsUtil.m21453a(uri), list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SsManifest mo21528a(DataSource hVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 4, new SsManifestParser());
        sVar.mo20434b();
        return (SsManifest) sVar.m20433c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.C2263a> mo21527a(DataSource hVar, SsManifest aVar, boolean z) {
        SsManifest.C2382b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        for (SsManifest.C2382b bVar : aVar.f16810g) {
            for (int i = 0; i < bVar.f16828j.length; i++) {
                for (int i2 = 0; i2 < bVar.f16829k; i2++) {
                    arrayList.add(new SegmentDownloader.C2263a(bVar.m21458a(i2), new DataSpec(bVar.m21457a(i, i2))));
                }
            }
        }
        return arrayList;
    }
}
