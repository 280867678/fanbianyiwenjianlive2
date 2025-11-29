package com.google.android.exoplayer2.source.hls.q;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.c;
import com.google.android.exoplayer2.offline.m;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* compiled from: HlsDownloadHelper.java */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5265a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a f5266b;
    @MonotonicNonNull

    /* renamed from: c  reason: collision with root package name */
    private com.google.android.exoplayer2.source.hls.playlist.c f5267c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f5268d;

    public b(Uri uri, h.a aVar) {
        this.f5265a = uri;
        this.f5266b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.c
    protected void b() throws IOException {
        this.f5267c = (com.google.android.exoplayer2.source.hls.playlist.c) s.a(this.f5266b.b(), new d(), this.f5265a);
    }

    public com.google.android.exoplayer2.source.hls.playlist.c c() {
        a.a(this.f5267c);
        return this.f5267c;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public int a() {
        a.a(this.f5267c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public TrackGroupArray a(int i) {
        int i2;
        a.a(this.f5267c);
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.f5267c;
        int i3 = 0;
        if (cVar instanceof HlsMediaPlaylist) {
            this.f5268d = new int[0];
            return TrackGroupArray.r0;
        }
        com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) cVar;
        TrackGroup[] trackGroupArr = new TrackGroup[3];
        this.f5268d = new int[3];
        if (!bVar.f5252c.isEmpty()) {
            this.f5268d[0] = 0;
            trackGroupArr[0] = new TrackGroup(a(bVar.f5252c));
            i3 = 1;
        }
        if (!bVar.f5253d.isEmpty()) {
            this.f5268d[i3] = 1;
            i2 = i3 + 1;
            trackGroupArr[i3] = new TrackGroup(a(bVar.f5253d));
        } else {
            i2 = i3;
        }
        if (!bVar.e.isEmpty()) {
            this.f5268d[i2] = 2;
            i2++;
            trackGroupArr[i2] = new TrackGroup(a(bVar.e));
        }
        return new TrackGroupArray((TrackGroup[]) Arrays.copyOf(trackGroupArr, i2));
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr, List<m> list) {
        a.a(this.f5268d);
        return new a(this.f5265a, false, bArr, a(list, this.f5268d));
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr) {
        return new a(this.f5265a, true, bArr, Collections.emptyList());
    }

    private static Format[] a(List<b.a> list) {
        Format[] formatArr = new Format[list.size()];
        for (int i = 0; i < list.size(); i++) {
            formatArr[i] = list.get(i).f5255b;
        }
        return formatArr;
    }

    private static List<RenditionKey> a(List<m> list, int[] iArr) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            m mVar = list.get(i);
            arrayList.add(new RenditionKey(iArr[mVar.f5031b], mVar.f5032c));
        }
        return arrayList;
    }
}
