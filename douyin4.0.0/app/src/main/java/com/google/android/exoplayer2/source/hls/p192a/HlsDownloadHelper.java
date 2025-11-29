package com.google.android.exoplayer2.source.hls.p192a;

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
    private final Uri f18293a;

    /* renamed from: b */
    private final DataSource.AbstractC2848a f18294b;
    @MonotonicNonNull

    /* renamed from: c */
    private HlsPlaylist f18295c;

    /* renamed from: d */
    private int[] f18296d;

    public HlsDownloadHelper(Uri uri, DataSource.AbstractC2848a aVar) {
        this.f18293a = uri;
        this.f18294b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo24122a() throws IOException {
        this.f18295c = (HlsPlaylist) ParsingLoadable.m23020a(this.f18294b.mo23015a(), new HlsPlaylistParser(), this.f18293a);
    }

    /* renamed from: c */
    public HlsPlaylist m24388c() {
        Assertions.m22991a(this.f18295c);
        return this.f18295c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo24117b() {
        Assertions.m22991a(this.f18295c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo24121a(int i) {
        int i2;
        Assertions.m22991a(this.f18295c);
        HlsPlaylist cVar = this.f18295c;
        int i3 = 0;
        if (cVar instanceof HlsMediaPlaylist) {
            this.f18296d = new int[0];
            return TrackGroupArray.f17780a;
        }
        HlsMasterPlaylist bVar = (HlsMasterPlaylist) cVar;
        TrackGroup[] trackGroupArr = new TrackGroup[3];
        this.f18296d = new int[3];
        if (!bVar.f18521a.isEmpty()) {
            this.f18296d[0] = 0;
            trackGroupArr[0] = new TrackGroup(m24392a(bVar.f18521a));
            i3 = 1;
        }
        if (!bVar.f18522b.isEmpty()) {
            this.f18296d[i3] = 1;
            i2 = i3 + 1;
            trackGroupArr[i3] = new TrackGroup(m24392a(bVar.f18522b));
        } else {
            i2 = i3;
        }
        if (!bVar.f18523c.isEmpty()) {
            this.f18296d[i2] = 2;
            i2++;
            trackGroupArr[i2] = new TrackGroup(m24392a(bVar.f18523c));
        }
        return new TrackGroupArray((TrackGroup[]) Arrays.copyOf(trackGroupArr, i2));
    }

    /* renamed from: b */
    public HlsDownloadAction mo24118a(@Nullable byte[] bArr, List<TrackKey> list) {
        Assertions.m22991a(this.f18296d);
        return new HlsDownloadAction(this.f18293a, false, bArr, m24391a(list, this.f18296d));
    }

    /* renamed from: b */
    public HlsDownloadAction mo24119a(@Nullable byte[] bArr) {
        return new HlsDownloadAction(this.f18293a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static Format[] m24392a(List<HlsMasterPlaylist.C2713a> list) {
        Format[] formatArr = new Format[list.size()];
        for (int i = 0; i < list.size(); i++) {
            formatArr[i] = list.get(i).f18527b;
        }
        return formatArr;
    }

    /* renamed from: a */
    private static List<RenditionKey> m24391a(List<TrackKey> list, int[] iArr) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TrackKey mVar = list.get(i);
            arrayList.add(new RenditionKey(iArr[mVar.f17697b], mVar.f17698c));
        }
        return arrayList;
    }
}
