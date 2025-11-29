package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.j */
/* loaded from: classes.dex */
public final class HlsMediaPeriod implements HlsSampleStreamWrapper.AbstractC2707a, HlsPlaylistTracker.AbstractC2710a, MediaPeriod {

    /* renamed from: a */
    private final HlsExtractorFactory f18366a;

    /* renamed from: b */
    private final HlsPlaylistTracker f18367b;

    /* renamed from: c */
    private final HlsDataSourceFactory f18368c;

    /* renamed from: d */
    private final int f18369d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2745a f18370e;

    /* renamed from: f */
    private final Allocator f18371f;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f18374i;

    /* renamed from: j */
    private final boolean f18375j;
    @Nullable

    /* renamed from: k */
    private MediaPeriod.AbstractC2728a f18376k;

    /* renamed from: l */
    private int f18377l;

    /* renamed from: m */
    private TrackGroupArray f18378m;

    /* renamed from: p */
    private SequenceableLoader f18381p;

    /* renamed from: q */
    private boolean f18382q;

    /* renamed from: g */
    private final IdentityHashMap<SampleStream, Integer> f18372g = new IdentityHashMap<>();

    /* renamed from: h */
    private final TimestampAdjusterProvider f18373h = new TimestampAdjusterProvider();

    /* renamed from: n */
    private HlsSampleStreamWrapper[] f18379n = new HlsSampleStreamWrapper[0];

    /* renamed from: o */
    private HlsSampleStreamWrapper[] f18380o = new HlsSampleStreamWrapper[0];

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        return j;
    }

    public HlsMediaPeriod(HlsExtractorFactory gVar, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory fVar, int i, MediaSourceEventListener.C2745a aVar, Allocator bVar, CompositeSequenceableLoaderFactory gVar2, boolean z) {
        this.f18366a = gVar;
        this.f18367b = hlsPlaylistTracker;
        this.f18368c = fVar;
        this.f18369d = i;
        this.f18370e = aVar;
        this.f18371f = bVar;
        this.f18374i = gVar2;
        this.f18375j = z;
        this.f18381p = gVar2.mo24209a(new SequenceableLoader[0]);
        aVar.m24036a();
    }

    /* renamed from: f */
    public void m24349f() {
        this.f18367b.mo24261b(this);
        for (HlsSampleStreamWrapper mVar : this.f18379n) {
            mVar.m24308h();
        }
        this.f18376k = null;
        this.f18370e.m24019b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f18376k = aVar;
        this.f18367b.mo24275a(this);
        m24350d(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        for (HlsSampleStreamWrapper mVar : this.f18379n) {
            mVar.m24312c();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f18378m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
        if (r11 != r8[0]) goto L_0x00ee;
     */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo24008a(com.google.android.exoplayer2.trackselection.TrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaPeriod.mo24008a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        for (HlsSampleStreamWrapper mVar : this.f18380o) {
            mVar.m24332a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f18381p.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        if (this.f18378m != null) {
            return this.f18381p.mo23930c(j);
        }
        for (HlsSampleStreamWrapper mVar : this.f18379n) {
            mVar.m24318b();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return this.f18381p.mo23928e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (this.f18382q) {
            return C2423C.f15137b;
        }
        this.f18370e.m24014c();
        this.f18382q = true;
        return C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f18381p.mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        HlsSampleStreamWrapper[] mVarArr = this.f18380o;
        if (mVarArr.length > 0) {
            boolean b = mVarArr[0].m24314b(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] mVarArr2 = this.f18380o;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].m24314b(j, b);
                i++;
            }
            if (b) {
                this.f18373h.m24297a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.AbstractC2707a
    /* renamed from: g */
    public void mo24298g() {
        int i = this.f18377l - 1;
        this.f18377l = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper mVar : this.f18379n) {
                i2 += mVar.m24309f().f17781b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            HlsSampleStreamWrapper[] mVarArr = this.f18379n;
            int length = mVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                HlsSampleStreamWrapper mVar2 = mVarArr[i3];
                int i5 = mVar2.m24309f().f17781b;
                for (int i6 = 0; i6 < i5; i6++) {
                    i4++;
                    trackGroupArr[i4] = mVar2.m24309f().m24795a(i6);
                }
                i3++;
                i4 = i4;
            }
            this.f18378m = new TrackGroupArray(trackGroupArr);
            this.f18376k.mo24009a((MediaPeriod) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.AbstractC2707a
    /* renamed from: a */
    public void mo24299a(HlsMasterPlaylist.C2713a aVar) {
        this.f18367b.mo24251d(aVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23927a(HlsSampleStreamWrapper mVar) {
        this.f18376k.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2710a
    /* renamed from: h */
    public void mo24281h() {
        this.f18376k.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2710a
    /* renamed from: a */
    public boolean mo24282a(HlsMasterPlaylist.C2713a aVar, boolean z) {
        boolean z2 = true;
        for (HlsSampleStreamWrapper mVar : this.f18379n) {
            z2 &= mVar.m24322a(aVar, z);
        }
        this.f18376k.mo23927a((MediaPeriod.AbstractC2728a) this);
        return z2;
    }

    /* renamed from: d */
    private void m24350d(long j) {
        HlsMasterPlaylist b = this.f18367b.mo24263b();
        List<HlsMasterPlaylist.C2713a> list = b.f18522b;
        List<HlsMasterPlaylist.C2713a> list2 = b.f18523c;
        int size = list.size() + 1 + list2.size();
        this.f18379n = new HlsSampleStreamWrapper[size];
        this.f18377l = size;
        m24351a(b, j);
        char c = 0;
        int i = 0;
        int i2 = 1;
        while (i < list.size()) {
            HlsMasterPlaylist.C2713a aVar = list.get(i);
            HlsMasterPlaylist.C2713a[] aVarArr = new HlsMasterPlaylist.C2713a[1];
            aVarArr[c] = aVar;
            HlsSampleStreamWrapper a = m24355a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f18379n[i2] = a;
            Format format = aVar.f18527b;
            if (!this.f18375j || format.f15210e == null) {
                a.m24318b();
            } else {
                a.m24329a(new TrackGroupArray(new TrackGroup(aVar.f18527b)), 0, TrackGroupArray.f17780a);
            }
            i++;
            c = 0;
        }
        for (int i3 = 0; i3 < list2.size(); i3++) {
            HlsMasterPlaylist.C2713a aVar2 = list2.get(i3);
            HlsSampleStreamWrapper a2 = m24355a(3, new HlsMasterPlaylist.C2713a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f18379n[i2] = a2;
            a2.m24329a(new TrackGroupArray(new TrackGroup(aVar2.f18527b)), 0, TrackGroupArray.f17780a);
        }
        this.f18380o = this.f18379n;
    }

    /* renamed from: a */
    private void m24351a(HlsMasterPlaylist bVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(bVar.f18521a);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < arrayList2.size(); i++) {
            HlsMasterPlaylist.C2713a aVar = (HlsMasterPlaylist.C2713a) arrayList2.get(i);
            Format format = aVar.f18527b;
            if (format.f15219n > 0 || C2855ab.m22953a(format.f15210e, 2) != null) {
                arrayList3.add(aVar);
            } else if (C2855ab.m22953a(format.f15210e, 1) != null) {
                arrayList4.add(aVar);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList = arrayList3;
        } else {
            if (arrayList4.size() < arrayList2.size()) {
                arrayList2.removeAll(arrayList4);
            }
            arrayList = arrayList2;
        }
        Assertions.m22987a(!arrayList.isEmpty());
        HlsMasterPlaylist.C2713a[] aVarArr = (HlsMasterPlaylist.C2713a[]) arrayList.toArray(new HlsMasterPlaylist.C2713a[0]);
        String str = aVarArr[0].f18527b.f15210e;
        HlsSampleStreamWrapper a = m24355a(0, aVarArr, bVar.f18524d, bVar.f18525e, j);
        this.f18379n[0] = a;
        if (!this.f18375j || str == null) {
            a.m24321a(true);
            a.m24318b();
            return;
        }
        boolean z = C2855ab.m22953a(str, 2) != null;
        boolean z2 = C2855ab.m22953a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                formatArr[i2] = m24354a(aVarArr[i2].f18527b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (bVar.f18524d != null || bVar.f18522b.isEmpty())) {
                arrayList5.add(new TrackGroup(m24353a(aVarArr[0].f18527b, bVar.f18524d, -1)));
            }
            List<Format> list = bVar.f18525e;
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList5.add(new TrackGroup(list.get(i3)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i4 = 0; i4 < formatArr2.length; i4++) {
                Format format2 = aVarArr[i4].f18527b;
                formatArr2[i4] = m24353a(format2, bVar.f18524d, format2.f15209d);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.m26360a("ID3", MimeTypes.f20436V, (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a.m24329a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    /* renamed from: a */
    private HlsSampleStreamWrapper m24355a(int i, HlsMasterPlaylist.C2713a[] aVarArr, Format format, List<Format> list, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.f18366a, this.f18367b, aVarArr, this.f18368c, this.f18373h, list), this.f18371f, j, format, this.f18369d, this.f18370e);
    }

    /* renamed from: a */
    private static Format m24354a(Format format) {
        String a = C2855ab.m22953a(format.f15210e, 2);
        return Format.m26369a(format.f15208c, MimeTypes.m22826g(a), a, format.f15209d, -1, format.f15218m, format.f15219n, format.f15220o, (List<byte[]>) null, (DrmInitData) null);
    }

    /* renamed from: a */
    private static Format m24353a(Format format, Format format2, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        if (format2 != null) {
            String str3 = format2.f15210e;
            int i4 = format2.f15226u;
            int i5 = format2.f15231z;
            str = format2.f15205A;
            str2 = str3;
            i3 = i4;
            i2 = i5;
        } else {
            str2 = C2855ab.m22953a(format.f15210e, 1);
            str = null;
            i3 = -1;
            i2 = 0;
        }
        return Format.m26365a(format.f15208c, MimeTypes.m22826g(str2), str2, i, -1, i3, -1, null, null, i2, str);
    }
}
