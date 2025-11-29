package com.google.android.exoplayer2.source.smoothstreaming.p193a;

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
    private final Uri f18702a;

    /* renamed from: b */
    private final DataSource.AbstractC2848a f18703b;
    @MonotonicNonNull

    /* renamed from: c */
    private SsManifest f18704c;

    public SsDownloadHelper(Uri uri, DataSource.AbstractC2848a aVar) {
        this.f18702a = uri;
        this.f18703b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo24122a() throws IOException {
        this.f18704c = (SsManifest) ParsingLoadable.m23020a(this.f18703b.mo23015a(), new SsManifestParser(), this.f18702a);
    }

    /* renamed from: c */
    public SsManifest m24114c() {
        Assertions.m22991a(this.f18704c);
        return this.f18704c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo24117b() {
        Assertions.m22991a(this.f18704c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo24121a(int i) {
        Assertions.m22991a(this.f18704c);
        SsManifest.C2744b[] bVarArr = this.f18704c.f18836g;
        TrackGroup[] trackGroupArr = new TrackGroup[bVarArr.length];
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            trackGroupArr[i2] = new TrackGroup(bVarArr[i2].f18854j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public SsDownloadAction mo24118a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new SsDownloadAction(this.f18702a, false, bArr, m24120a(list));
    }

    /* renamed from: b */
    public SsDownloadAction mo24119a(@Nullable byte[] bArr) {
        return new SsDownloadAction(this.f18702a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<StreamKey> m24120a(List<TrackKey> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new StreamKey(mVar.f17697b, mVar.f17698c));
        }
        return arrayList;
    }
}
