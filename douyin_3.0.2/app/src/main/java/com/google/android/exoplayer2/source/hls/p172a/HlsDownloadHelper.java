package com.google.android.exoplayer2.source.hls.p172a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.TrackKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.hls.a.b */
/* loaded from: classes.dex */
public final class HlsDownloadHelper extends DownloadHelper {

    /* renamed from: a */
    private final Uri f16267a;

    /* renamed from: b */
    private final DataSource.AbstractC2486a f16268b;
    @MonotonicNonNull

    /* renamed from: c */
    private HlsPlaylist f16269c;

    /* renamed from: d */
    private int[] f16270d;

    public HlsDownloadHelper(Uri uri, DataSource.AbstractC2486a aVar) {
        this.f16267a = uri;
        this.f16268b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo21537a() throws IOException {
        this.f16269c = (HlsPlaylist) ParsingLoadable.m20435a(this.f16268b.mo20430a(), new HlsPlaylistParser(), this.f16267a);
    }

    /* renamed from: c */
    public HlsPlaylist m21803c() {
        Assertions.m20406a(this.f16269c);
        return this.f16269c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo21532b() {
        Assertions.m20406a(this.f16269c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo21536a(int i) {
        int i2;
        Assertions.m20406a(this.f16269c);
        HlsPlaylist cVar = this.f16269c;
        int i3 = 0;
        if (cVar instanceof HlsMediaPlaylist) {
            this.f16270d = new int[0];
            return TrackGroupArray.f15754a;
        }
        HlsMasterPlaylist bVar = (HlsMasterPlaylist) cVar;
        TrackGroup[] trackGroupArr = new TrackGroup[3];
        this.f16270d = new int[3];
        if (!bVar.f16495a.isEmpty()) {
            this.f16270d[0] = 0;
            trackGroupArr[0] = new TrackGroup(m21807a(bVar.f16495a));
            i3 = 1;
        }
        if (!bVar.f16496b.isEmpty()) {
            this.f16270d[i3] = 1;
            i2 = i3 + 1;
            trackGroupArr[i3] = new TrackGroup(m21807a(bVar.f16496b));
        } else {
            i2 = i3;
        }
        if (!bVar.f16497c.isEmpty()) {
            this.f16270d[i2] = 2;
            i2++;
            trackGroupArr[i2] = new TrackGroup(m21807a(bVar.f16497c));
        }
        return new TrackGroupArray((TrackGroup[]) Arrays.copyOf(trackGroupArr, i2));
    }

    /* renamed from: b */
    public HlsDownloadAction mo21533a(@Nullable byte[] bArr, List<TrackKey> list) {
        Assertions.m20406a(this.f16270d);
        return new HlsDownloadAction(this.f16267a, false, bArr, m21806a(list, this.f16270d));
    }

    /* renamed from: b */
    public HlsDownloadAction mo21534a(@Nullable byte[] bArr) {
        return new HlsDownloadAction(this.f16267a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static Format[] m21807a(List<HlsMasterPlaylist.C2351a> list) {
        Format[] formatArr = new Format[list.size()];
        for (int i = 0; i < list.size(); i++) {
            formatArr[i] = list.get(i).f16501b;
        }
        return formatArr;
    }

    /* renamed from: a */
    private static List<RenditionKey> m21806a(List<TrackKey> list, int[] iArr) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new RenditionKey(iArr[mVar.f15671b], mVar.f15672c));
        }
        return arrayList;
    }
}
