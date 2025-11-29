package com.google.android.exoplayer2.source.smoothstreaming.p208a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6309c;
import com.google.android.exoplayer2.offline.C6338n;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6567c;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.b */
/* loaded from: classes3.dex */
public final class C6547b extends AbstractC6309c {

    /* renamed from: a */
    private final Uri f20825a;

    /* renamed from: b */
    private final AbstractC6782h.AbstractC6783a f20826b;
    @MonotonicNonNull

    /* renamed from: c */
    private C6563a f20827c;

    public C6547b(Uri uri, AbstractC6782h.AbstractC6783a aVar) {
        this.f20825a = uri;
        this.f20826b = aVar;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    protected void mo48962a() throws IOException {
        this.f20827c = (C6563a) C6800t.m47857a(this.f20826b.mo47852a(), new SsManifestParser(), this.f20825a);
    }

    /* renamed from: c */
    public C6563a m48954c() {
        C6808a.m47828a(this.f20827c);
        return this.f20827c;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: b */
    public int mo48957b() {
        C6808a.m47828a(this.f20827c);
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public TrackGroupArray mo48961a(int i) {
        C6808a.m47828a(this.f20827c);
        C6563a.C6565b[] bVarArr = this.f20827c.f20959g;
        TrackGroup[] trackGroupArr = new TrackGroup[bVarArr.length];
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            trackGroupArr[i2] = new TrackGroup(bVarArr[i2].f20977j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: b */
    public C6545a mo48958a(@AbstractC0209ag byte[] bArr, List<C6338n> list) {
        return new C6545a(this.f20825a, false, bArr, m48960a(list));
    }

    /* renamed from: b */
    public C6545a mo48959a(@AbstractC0209ag byte[] bArr) {
        return new C6545a(this.f20825a, true, bArr, Collections.emptyList());
    }

    /* renamed from: a */
    private static List<C6567c> m48960a(List<C6338n> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            C6338n nVar = list.get(i);
            arrayList.add(new C6567c(nVar.f19809b, nVar.f19810c));
        }
        return arrayList;
    }
}
