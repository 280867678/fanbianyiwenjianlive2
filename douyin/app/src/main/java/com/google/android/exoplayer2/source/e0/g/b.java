package com.google.android.exoplayer2.source.e0.g;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.c;
import com.google.android.exoplayer2.offline.m;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* compiled from: SsDownloadHelper.java */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5213a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a f5214b;
    @MonotonicNonNull

    /* renamed from: c  reason: collision with root package name */
    private a f5215c;

    public b(Uri uri, h.a aVar) {
        this.f5213a = uri;
        this.f5214b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.c
    protected void b() throws IOException {
        this.f5215c = (a) s.a(this.f5214b.b(), new SsManifestParser(), this.f5213a);
    }

    public a c() {
        com.google.android.exoplayer2.util.a.a(this.f5215c);
        return this.f5215c;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public int a() {
        com.google.android.exoplayer2.util.a.a(this.f5215c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public TrackGroupArray a(int i) {
        com.google.android.exoplayer2.util.a.a(this.f5215c);
        a.b[] bVarArr = this.f5215c.f;
        TrackGroup[] trackGroupArr = new TrackGroup[bVarArr.length];
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            trackGroupArr[i2] = new TrackGroup(bVarArr[i2].j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr, List<m> list) {
        return new a(this.f5213a, false, bArr, a(list));
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr) {
        return new a(this.f5213a, true, bArr, Collections.emptyList());
    }

    private static List<com.google.android.exoplayer2.source.smoothstreaming.manifest.c> a(List<m> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            m mVar = list.get(i);
            arrayList.add(new com.google.android.exoplayer2.source.smoothstreaming.manifest.c(mVar.f5031b, mVar.f5032c));
        }
        return arrayList;
    }
}
