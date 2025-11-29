package com.google.android.exoplayer2.source.smoothstreaming.p173a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.TrackKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.StreamKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.b */
/* loaded from: classes.dex */
public final class SsDownloadHelper extends DownloadHelper {

    /* renamed from: a */
    private final Uri f16676a;

    /* renamed from: b */
    private final DataSource.AbstractC2486a f16677b;
    @MonotonicNonNull

    /* renamed from: c */
    private SsManifest f16678c;

    public SsDownloadHelper(Uri uri, DataSource.AbstractC2486a aVar) {
        this.f16676a = uri;
        this.f16677b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo21537a() throws IOException {
        this.f16678c = (SsManifest) ParsingLoadable.m20435a(this.f16677b.mo20430a(), new SsManifestParser(), this.f16676a);
    }

    /* renamed from: c */
    public SsManifest m21529c() {
        Assertions.m20406a(this.f16678c);
        return this.f16678c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo21532b() {
        Assertions.m20406a(this.f16678c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo21536a(int i) {
        Assertions.m20406a(this.f16678c);
        SsManifest.C2382b[] bVarArr = this.f16678c.f16810g;
        TrackGroup[] trackGroupArr = new TrackGroup[bVarArr.length];
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            trackGroupArr[i2] = new TrackGroup(bVarArr[i2].f16828j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public SsDownloadAction mo21533a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new SsDownloadAction(this.f16676a, false, bArr, m21535a(list));
    }

    /* renamed from: b */
    public SsDownloadAction mo21534a(@Nullable byte[] bArr) {
        return new SsDownloadAction(this.f16676a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<StreamKey> m21535a(List<TrackKey> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new StreamKey(mVar.f15671b, mVar.f15672c));
        }
        return arrayList;
    }
}
