package com.google.android.exoplayer2.source.dash.l;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.c;
import com.google.android.exoplayer2.offline.m;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.k.i;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* compiled from: DashDownloadHelper.java */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5194a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a f5195b;
    @MonotonicNonNull

    /* renamed from: c  reason: collision with root package name */
    private com.google.android.exoplayer2.source.dash.k.b f5196c;

    public b(Uri uri, h.a aVar) {
        this.f5194a = uri;
        this.f5195b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.c
    protected void b() throws IOException {
        this.f5196c = (com.google.android.exoplayer2.source.dash.k.b) s.a(this.f5195b.b(), new com.google.android.exoplayer2.source.dash.k.c(), this.f5194a);
    }

    public com.google.android.exoplayer2.source.dash.k.b c() {
        a.a(this.f5196c);
        return this.f5196c;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public int a() {
        a.a(this.f5196c);
        return this.f5196c.a();
    }

    @Override // com.google.android.exoplayer2.offline.c
    public TrackGroupArray a(int i) {
        a.a(this.f5196c);
        List<com.google.android.exoplayer2.source.dash.k.a> list = this.f5196c.a(i).f5171c;
        TrackGroup[] trackGroupArr = new TrackGroup[list.size()];
        for (int i2 = 0; i2 < trackGroupArr.length; i2++) {
            List<com.google.android.exoplayer2.source.dash.k.h> list2 = list.get(i2).f5148c;
            Format[] formatArr = new Format[list2.size()];
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                formatArr[i3] = list2.get(i3).f5179d;
            }
            trackGroupArr[i2] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr, List<m> list) {
        return new a(this.f5194a, false, bArr, a(list));
    }

    @Override // com.google.android.exoplayer2.offline.c
    public a a(@Nullable byte[] bArr) {
        return new a(this.f5194a, true, bArr, Collections.emptyList());
    }

    private static List<i> a(List<m> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            m mVar = list.get(i);
            arrayList.add(new i(mVar.f5030a, mVar.f5031b, mVar.f5032c));
        }
        return arrayList;
    }
}
