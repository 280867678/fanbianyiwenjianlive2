package com.google.android.exoplayer2.source.smoothstreaming.p193a;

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
        super(SsUtil.m24038a(uri), list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SsManifest mo24113a(DataSource hVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 4, new SsManifestParser());
        sVar.mo23019b();
        return (SsManifest) sVar.m23018c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.C2625a> mo24112a(DataSource hVar, SsManifest aVar, boolean z) {
        SsManifest.C2744b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        for (SsManifest.C2744b bVar : aVar.f18836g) {
            for (int i = 0; i < bVar.f18854j.length; i++) {
                for (int i2 = 0; i2 < bVar.f18855k; i2++) {
                    arrayList.add(new SegmentDownloader.C2625a(bVar.m24043a(i2), new DataSpec(bVar.m24042a(i, i2))));
                }
            }
        }
        return arrayList;
    }
}
