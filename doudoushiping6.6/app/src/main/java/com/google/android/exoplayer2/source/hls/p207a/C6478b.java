package com.google.android.exoplayer2.source.hls.p207a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.AbstractC6309c;
import com.google.android.exoplayer2.offline.C6338n;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.AbstractC6512d;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.C6513e;
import com.google.android.exoplayer2.source.hls.playlist.C6515f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.hls.a.b */
/* loaded from: classes3.dex */
public final class C6478b extends AbstractC6309c {

    /* renamed from: a */
    private final Uri f20416a;

    /* renamed from: b */
    private final AbstractC6782h.AbstractC6783a f20417b;
    @MonotonicNonNull

    /* renamed from: c */
    private AbstractC6512d f20418c;

    /* renamed from: d */
    private int[] f20419d;

    public C6478b(Uri uri, AbstractC6782h.AbstractC6783a aVar) {
        this.f20416a = uri;
        this.f20417b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    protected void mo48962a() throws IOException {
        this.f20418c = (AbstractC6512d) C6800t.m47857a(this.f20417b.mo47852a(), new C6513e(), this.f20416a);
    }

    /* renamed from: c */
    public AbstractC6512d m49227c() {
        C6808a.m47828a(this.f20418c);
        return this.f20418c;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: b */
    public int mo48957b() {
        C6808a.m47828a(this.f20418c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public TrackGroupArray mo48961a(int i) {
        int i2;
        C6808a.m47828a(this.f20418c);
        AbstractC6512d dVar = this.f20418c;
        int i3 = 0;
        if (dVar instanceof C6509c) {
            this.f20419d = new int[0];
            return TrackGroupArray.f19903a;
        }
        C6507b bVar = (C6507b) dVar;
        TrackGroup[] trackGroupArr = new TrackGroup[3];
        this.f20419d = new int[3];
        if (!bVar.f20612a.isEmpty()) {
            this.f20419d[0] = 0;
            trackGroupArr[0] = new TrackGroup(m49231a(bVar.f20612a));
            i3 = 1;
        }
        if (!bVar.f20613b.isEmpty()) {
            this.f20419d[i3] = 1;
            i2 = i3 + 1;
            trackGroupArr[i3] = new TrackGroup(m49231a(bVar.f20613b));
        } else {
            i2 = i3;
        }
        if (!bVar.f20614c.isEmpty()) {
            this.f20419d[i2] = 2;
            i2++;
            trackGroupArr[i2] = new TrackGroup(m49231a(bVar.f20614c));
        }
        return new TrackGroupArray((TrackGroup[]) Arrays.copyOf(trackGroupArr, i2));
    }

    /* renamed from: b */
    public C6476a mo48958a(@AbstractC0209ag byte[] bArr, List<C6338n> list) {
        C6808a.m47828a(this.f20419d);
        return new C6476a(this.f20416a, false, bArr, m49230a(list, this.f20419d));
    }

    /* renamed from: b */
    public C6476a mo48959a(@AbstractC0209ag byte[] bArr) {
        return new C6476a(this.f20416a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static Format[] m49231a(List<C6507b.C6508a> list) {
        Format[] formatArr = new Format[list.size()];
        for (int i = 0; i < list.size(); i++) {
            formatArr[i] = list.get(i).f20618b;
        }
        return formatArr;
    }

    /* renamed from: a */
    private static List<C6515f> m49230a(List<C6338n> list, int[] iArr) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            C6338n nVar = list.get(i);
            arrayList.add(new C6515f(iArr[nVar.f19809b], nVar.f19810c));
        }
        return arrayList;
    }
}
