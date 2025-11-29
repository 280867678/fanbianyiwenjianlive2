package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.j */
/* loaded from: classes.dex */
public final class HlsMediaPeriod implements HlsSampleStreamWrapper.AbstractC2345a, HlsPlaylistTracker.AbstractC2348a, MediaPeriod {

    /* renamed from: a */
    private final HlsExtractorFactory f16340a;

    /* renamed from: b */
    private final HlsPlaylistTracker f16341b;

    /* renamed from: c */
    private final HlsDataSourceFactory f16342c;

    /* renamed from: d */
    private final int f16343d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2383a f16344e;

    /* renamed from: f */
    private final Allocator f16345f;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f16348i;

    /* renamed from: j */
    private final boolean f16349j;
    @Nullable

    /* renamed from: k */
    private MediaPeriod.AbstractC2366a f16350k;

    /* renamed from: l */
    private int f16351l;

    /* renamed from: m */
    private TrackGroupArray f16352m;

    /* renamed from: p */
    private SequenceableLoader f16355p;

    /* renamed from: q */
    private boolean f16356q;

    /* renamed from: g */
    private final IdentityHashMap<SampleStream, Integer> f16346g = new IdentityHashMap<>();

    /* renamed from: h */
    private final TimestampAdjusterProvider f16347h = new TimestampAdjusterProvider();

    /* renamed from: n */
    private HlsSampleStreamWrapper[] f16353n = new HlsSampleStreamWrapper[0];

    /* renamed from: o */
    private HlsSampleStreamWrapper[] f16354o = new HlsSampleStreamWrapper[0];

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        return j;
    }

    public HlsMediaPeriod(HlsExtractorFactory gVar, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory fVar, int i, MediaSourceEventListener.C2383a aVar, Allocator bVar, CompositeSequenceableLoaderFactory gVar2, boolean z) {
        this.f16340a = gVar;
        this.f16341b = hlsPlaylistTracker;
        this.f16342c = fVar;
        this.f16343d = i;
        this.f16344e = aVar;
        this.f16345f = bVar;
        this.f16348i = gVar2;
        this.f16349j = z;
        this.f16355p = gVar2.mo21624a(new SequenceableLoader[0]);
        aVar.m21451a();
    }

    /* renamed from: f */
    public void m21764f() {
        this.f16341b.mo21676b(this);
        for (HlsSampleStreamWrapper mVar : this.f16353n) {
            mVar.m21723h();
        }
        this.f16350k = null;
        this.f16344e.m21434b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f16350k = aVar;
        this.f16341b.mo21690a(this);
        m21765d(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        for (HlsSampleStreamWrapper mVar : this.f16353n) {
            mVar.m21727c();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f16352m;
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
    public long mo21423a(com.google.android.exoplayer2.trackselection.TrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaPeriod.mo21423a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        for (HlsSampleStreamWrapper mVar : this.f16354o) {
            mVar.m21747a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f16355p.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        if (this.f16352m != null) {
            return this.f16355p.mo21345c(j);
        }
        for (HlsSampleStreamWrapper mVar : this.f16353n) {
            mVar.m21733b();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return this.f16355p.mo21343e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (this.f16356q) {
            return C2061C.f13111b;
        }
        this.f16344e.m21429c();
        this.f16356q = true;
        return C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f16355p.mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        HlsSampleStreamWrapper[] mVarArr = this.f16354o;
        if (mVarArr.length > 0) {
            boolean b = mVarArr[0].m21729b(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] mVarArr2 = this.f16354o;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].m21729b(j, b);
                i++;
            }
            if (b) {
                this.f16347h.m21712a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.AbstractC2345a
    /* renamed from: g */
    public void mo21713g() {
        int i = this.f16351l - 1;
        this.f16351l = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper mVar : this.f16353n) {
                i2 += mVar.m21724f().f15755b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            HlsSampleStreamWrapper[] mVarArr = this.f16353n;
            int length = mVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                HlsSampleStreamWrapper mVar2 = mVarArr[i3];
                int i5 = mVar2.m21724f().f15755b;
                for (int i6 = 0; i6 < i5; i6++) {
                    i4++;
                    trackGroupArr[i4] = mVar2.m21724f().m22210a(i6);
                }
                i3++;
                i4 = i4;
            }
            this.f16352m = new TrackGroupArray(trackGroupArr);
            this.f16350k.mo21424a((MediaPeriod) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.AbstractC2345a
    /* renamed from: a */
    public void mo21714a(HlsMasterPlaylist.C2351a aVar) {
        this.f16341b.mo21666d(aVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21342a(HlsSampleStreamWrapper mVar) {
        this.f16350k.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2348a
    /* renamed from: h */
    public void mo21696h() {
        this.f16350k.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2348a
    /* renamed from: a */
    public boolean mo21697a(HlsMasterPlaylist.C2351a aVar, boolean z) {
        boolean z2 = true;
        for (HlsSampleStreamWrapper mVar : this.f16353n) {
            z2 &= mVar.m21737a(aVar, z);
        }
        this.f16350k.mo21342a((MediaPeriod.AbstractC2366a) this);
        return z2;
    }

    /* renamed from: d */
    private void m21765d(long j) {
        HlsMasterPlaylist b = this.f16341b.mo21678b();
        List<HlsMasterPlaylist.C2351a> list = b.f16496b;
        List<HlsMasterPlaylist.C2351a> list2 = b.f16497c;
        int size = list.size() + 1 + list2.size();
        this.f16353n = new HlsSampleStreamWrapper[size];
        this.f16351l = size;
        m21766a(b, j);
        char c = 0;
        int i = 0;
        int i2 = 1;
        while (i < list.size()) {
            HlsMasterPlaylist.C2351a aVar = list.get(i);
            HlsMasterPlaylist.C2351a[] aVarArr = new HlsMasterPlaylist.C2351a[1];
            aVarArr[c] = aVar;
            HlsSampleStreamWrapper a = m21770a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f16353n[i2] = a;
            Format format = aVar.f16501b;
            if (!this.f16349j || format.f13184e == null) {
                a.m21733b();
            } else {
                a.m21744a(new TrackGroupArray(new TrackGroup(aVar.f16501b)), 0, TrackGroupArray.f15754a);
            }
            i++;
            c = 0;
        }
        for (int i3 = 0; i3 < list2.size(); i3++) {
            HlsMasterPlaylist.C2351a aVar2 = list2.get(i3);
            HlsSampleStreamWrapper a2 = m21770a(3, new HlsMasterPlaylist.C2351a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f16353n[i2] = a2;
            a2.m21744a(new TrackGroupArray(new TrackGroup(aVar2.f16501b)), 0, TrackGroupArray.f15754a);
        }
        this.f16354o = this.f16353n;
    }

    /* renamed from: a */
    private void m21766a(HlsMasterPlaylist bVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(bVar.f16495a);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < arrayList2.size(); i++) {
            HlsMasterPlaylist.C2351a aVar = (HlsMasterPlaylist.C2351a) arrayList2.get(i);
            Format format = aVar.f16501b;
            if (format.f13193n > 0 || C2493ab.m20368a(format.f13184e, 2) != null) {
                arrayList3.add(aVar);
            } else if (C2493ab.m20368a(format.f13184e, 1) != null) {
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
        Assertions.m20402a(!arrayList.isEmpty());
        HlsMasterPlaylist.C2351a[] aVarArr = (HlsMasterPlaylist.C2351a[]) arrayList.toArray(new HlsMasterPlaylist.C2351a[0]);
        String str = aVarArr[0].f16501b.f13184e;
        HlsSampleStreamWrapper a = m21770a(0, aVarArr, bVar.f16498d, bVar.f16499e, j);
        this.f16353n[0] = a;
        if (!this.f16349j || str == null) {
            a.m21736a(true);
            a.m21733b();
            return;
        }
        boolean z = C2493ab.m20368a(str, 2) != null;
        boolean z2 = C2493ab.m20368a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                formatArr[i2] = m21769a(aVarArr[i2].f16501b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (bVar.f16498d != null || bVar.f16496b.isEmpty())) {
                arrayList5.add(new TrackGroup(m21768a(aVarArr[0].f16501b, bVar.f16498d, -1)));
            }
            List<Format> list = bVar.f16499e;
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList5.add(new TrackGroup(list.get(i3)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i4 = 0; i4 < formatArr2.length; i4++) {
                Format format2 = aVarArr[i4].f16501b;
                formatArr2[i4] = m21768a(format2, bVar.f16498d, format2.f13183d);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.m23775a("ID3", MimeTypes.f18410V, (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a.m21744a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    /* renamed from: a */
    private HlsSampleStreamWrapper m21770a(int i, HlsMasterPlaylist.C2351a[] aVarArr, Format format, List<Format> list, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.f16340a, this.f16341b, aVarArr, this.f16342c, this.f16347h, list), this.f16345f, j, format, this.f16343d, this.f16344e);
    }

    /* renamed from: a */
    private static Format m21769a(Format format) {
        String a = C2493ab.m20368a(format.f13184e, 2);
        return Format.m23784a(format.f13182c, MimeTypes.m20241g(a), a, format.f13183d, -1, format.f13192m, format.f13193n, format.f13194o, (List<byte[]>) null, (DrmInitData) null);
    }

    /* renamed from: a */
    private static Format m21768a(Format format, Format format2, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        if (format2 != null) {
            String str3 = format2.f13184e;
            int i4 = format2.f13200u;
            int i5 = format2.f13205z;
            str = format2.f13179A;
            str2 = str3;
            i3 = i4;
            i2 = i5;
        } else {
            str2 = C2493ab.m20368a(format.f13184e, 1);
            str = null;
            i3 = -1;
            i2 = 0;
        }
        return Format.m23780a(format.f13182c, MimeTypes.m20241g(str2), str2, i, -1, i3, -1, null, null, i2, str);
    }
}
