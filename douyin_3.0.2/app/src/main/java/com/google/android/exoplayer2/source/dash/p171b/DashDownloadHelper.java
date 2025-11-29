package com.google.android.exoplayer2.source.dash.p171b;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.TrackKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.p170a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p170a.Representation;
import com.google.android.exoplayer2.source.dash.p170a.RepresentationKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.dash.b.b */
/* loaded from: classes.dex */
public final class DashDownloadHelper extends DownloadHelper {

    /* renamed from: a */
    private final Uri f16086a;

    /* renamed from: b */
    private final DataSource.AbstractC2486a f16087b;
    @MonotonicNonNull

    /* renamed from: c */
    private DashManifest f16088c;

    public DashDownloadHelper(Uri uri, DataSource.AbstractC2486a aVar) {
        this.f16086a = uri;
        this.f16087b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo21537a() throws IOException {
        this.f16088c = (DashManifest) ParsingLoadable.m20435a(this.f16087b.mo20430a(), new DashManifestParser(), this.f16086a);
    }

    /* renamed from: c */
    public DashManifest m21968c() {
        Assertions.m20406a(this.f16088c);
        return this.f16088c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo21532b() {
        Assertions.m20406a(this.f16088c);
        return this.f16088c.m22060a();
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo21536a(int i) {
        Assertions.m20406a(this.f16088c);
        List<AdaptationSet> list = this.f16088c.m22059a(i).f16030c;
        TrackGroup[] trackGroupArr = new TrackGroup[list.size()];
        for (int i2 = 0; i2 < trackGroupArr.length; i2++) {
            List<Representation> list2 = list.get(i2).f15993d;
            Format[] formatArr = new Format[list2.size()];
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                formatArr[i3] = list2.get(i3).f16039d;
            }
            trackGroupArr[i2] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public DashDownloadAction mo21533a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new DashDownloadAction(this.f16086a, false, bArr, m21971a(list));
    }

    /* renamed from: b */
    public DashDownloadAction mo21534a(@Nullable byte[] bArr) {
        return new DashDownloadAction(this.f16086a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<RepresentationKey> m21971a(List<TrackKey> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new RepresentationKey(mVar.f15670a, mVar.f15671b, mVar.f15672c));
        }
        return arrayList;
    }
}
