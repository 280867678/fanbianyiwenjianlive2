package com.google.android.exoplayer2.source.dash.p206b;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.AbstractC6309c;
import com.google.android.exoplayer2.offline.C6338n;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h;
import com.google.android.exoplayer2.source.dash.p205a.C6406a;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6408c;
import com.google.android.exoplayer2.source.dash.p205a.C6418i;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.dash.b.b */
/* loaded from: classes3.dex */
public final class C6432b extends AbstractC6309c {

    /* renamed from: a */
    private final Uri f20205a;

    /* renamed from: b */
    private final AbstractC6782h.AbstractC6783a f20206b;
    @MonotonicNonNull

    /* renamed from: c */
    private C6407b f20207c;

    public C6432b(Uri uri, AbstractC6782h.AbstractC6783a aVar) {
        this.f20205a = uri;
        this.f20206b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    protected void mo48962a() throws IOException {
        this.f20207c = (C6407b) C6800t.m47857a(this.f20206b.mo47852a(), new C6408c(), this.f20205a);
    }

    /* renamed from: c */
    public C6407b m49415c() {
        C6808a.m47828a(this.f20207c);
        return this.f20207c;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: b */
    public int mo48957b() {
        C6808a.m47828a(this.f20207c);
        return this.f20207c.m49507a();
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public TrackGroupArray mo48961a(int i) {
        C6808a.m47828a(this.f20207c);
        List<C6406a> list = this.f20207c.m49506a(i).f20149c;
        TrackGroup[] trackGroupArr = new TrackGroup[list.size()];
        for (int i2 = 0; i2 < trackGroupArr.length; i2++) {
            List<AbstractC6414h> list2 = list.get(i2).f20112d;
            Format[] formatArr = new Format[list2.size()];
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                formatArr[i3] = list2.get(i3).f20158d;
            }
            trackGroupArr[i2] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public C6430a mo48958a(@AbstractC0209ag byte[] bArr, List<C6338n> list) {
        return new C6430a(this.f20205a, false, bArr, m49418a(list));
    }

    /* renamed from: b */
    public C6430a mo48959a(@AbstractC0209ag byte[] bArr) {
        return new C6430a(this.f20205a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<C6418i> m49418a(List<C6338n> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            C6338n nVar = list.get(i);
            arrayList.add(new C6418i(nVar.f19808a, nVar.f19809b, nVar.f19810c));
        }
        return arrayList;
    }
}
