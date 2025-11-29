package com.google.android.exoplayer2.source.dash.p191b;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.TrackKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.p190a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.dash.p190a.DashManifestParser;
import com.google.android.exoplayer2.source.dash.p190a.Representation;
import com.google.android.exoplayer2.source.dash.p190a.RepresentationKey;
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
    private final Uri f18112a;

    /* renamed from: b */
    private final DataSource.AbstractC2848a f18113b;
    @MonotonicNonNull

    /* renamed from: c */
    private DashManifest f18114c;

    public DashDownloadHelper(Uri uri, DataSource.AbstractC2848a aVar) {
        this.f18112a = uri;
        this.f18113b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo24122a() throws IOException {
        this.f18114c = (DashManifest) ParsingLoadable.m23020a(this.f18113b.mo23015a(), new DashManifestParser(), this.f18112a);
    }

    /* renamed from: c */
    public DashManifest m24553c() {
        Assertions.m22991a(this.f18114c);
        return this.f18114c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo24117b() {
        Assertions.m22991a(this.f18114c);
        return this.f18114c.m24645a();
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo24121a(int i) {
        Assertions.m22991a(this.f18114c);
        List<AdaptationSet> list = this.f18114c.m24644a(i).f18056c;
        TrackGroup[] trackGroupArr = new TrackGroup[list.size()];
        for (int i2 = 0; i2 < trackGroupArr.length; i2++) {
            List<Representation> list2 = list.get(i2).f18019d;
            Format[] formatArr = new Format[list2.size()];
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                formatArr[i3] = list2.get(i3).f18065d;
            }
            trackGroupArr[i2] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public DashDownloadAction mo24118a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new DashDownloadAction(this.f18112a, false, bArr, m24556a(list));
    }

    /* renamed from: b */
    public DashDownloadAction mo24119a(@Nullable byte[] bArr) {
        return new DashDownloadAction(this.f18112a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<RepresentationKey> m24556a(List<TrackKey> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new RepresentationKey(mVar.f17696a, mVar.f17697b, mVar.f17698c));
        }
        return arrayList;
    }
}
