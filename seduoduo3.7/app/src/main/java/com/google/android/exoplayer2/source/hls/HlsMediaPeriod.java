package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.metadata.Metadata;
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
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HlsMediaPeriod implements MediaPeriod, HlsSampleStreamWrapper.Callback, HlsPlaylistTracker.PlaylistEventListener {

    /* renamed from: a */
    public final HlsExtractorFactory f17319a;

    /* renamed from: b */
    public final HlsPlaylistTracker f17320b;

    /* renamed from: c */
    public final HlsDataSourceFactory f17321c;
    @Nullable

    /* renamed from: d */
    public final TransferListener f17322d;

    /* renamed from: e */
    public final DrmSessionManager f17323e;

    /* renamed from: f */
    public final DrmSessionEventListener.EventDispatcher f17324f;

    /* renamed from: g */
    public final LoadErrorHandlingPolicy f17325g;

    /* renamed from: h */
    public final MediaSourceEventListener.EventDispatcher f17326h;

    /* renamed from: i */
    public final Allocator f17327i;

    /* renamed from: l */
    public final CompositeSequenceableLoaderFactory f17330l;

    /* renamed from: m */
    public final boolean f17331m;

    /* renamed from: n */
    public final int f17332n;

    /* renamed from: o */
    public final boolean f17333o;
    @Nullable

    /* renamed from: p */
    public MediaPeriod.Callback f17334p;

    /* renamed from: q */
    public int f17335q;

    /* renamed from: r */
    public TrackGroupArray f17336r;

    /* renamed from: v */
    public int f17340v;

    /* renamed from: w */
    public SequenceableLoader f17341w;

    /* renamed from: j */
    public final IdentityHashMap<SampleStream, Integer> f17328j = new IdentityHashMap<>();

    /* renamed from: k */
    public final TimestampAdjusterProvider f17329k = new TimestampAdjusterProvider();

    /* renamed from: s */
    public HlsSampleStreamWrapper[] f17337s = new HlsSampleStreamWrapper[0];

    /* renamed from: t */
    public HlsSampleStreamWrapper[] f17338t = new HlsSampleStreamWrapper[0];

    /* renamed from: u */
    public int[][] f17339u = new int[0];

    public HlsMediaPeriod(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory hlsDataSourceFactory, @Nullable TransferListener transferListener, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, boolean z, int i, boolean z2) {
        this.f17319a = hlsExtractorFactory;
        this.f17320b = hlsPlaylistTracker;
        this.f17321c = hlsDataSourceFactory;
        this.f17322d = transferListener;
        this.f17323e = drmSessionManager;
        this.f17324f = eventDispatcher;
        this.f17325g = loadErrorHandlingPolicy;
        this.f17326h = eventDispatcher2;
        this.f17327i = allocator;
        this.f17330l = compositeSequenceableLoaderFactory;
        this.f17331m = z;
        this.f17332n = i;
        this.f17333o = z2;
        this.f17341w = compositeSequenceableLoaderFactory.mo28216a(new SequenceableLoader[0]);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        return j;
    }

    /* renamed from: b */
    public void m27557b() {
        this.f17320b.mo27372a(this);
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            hlsSampleStreamWrapper.m27498s();
        }
        this.f17334p = null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        this.f17341w.mo27021c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public final void m27556d(long j) {
        Map<String, DrmInitData> map;
        HlsMasterPlaylist b = this.f17320b.mo27371b();
        Assertions.m25717a(b);
        HlsMasterPlaylist hlsMasterPlaylist = b;
        if (this.f17333o) {
            map = m27558a(hlsMasterPlaylist.f17498n);
        } else {
            map = Collections.emptyMap();
        }
        Map<String, DrmInitData> map2 = map;
        boolean z = !hlsMasterPlaylist.f17490f.isEmpty();
        List<HlsMasterPlaylist.Rendition> list = hlsMasterPlaylist.f17492h;
        List<HlsMasterPlaylist.Rendition> list2 = hlsMasterPlaylist.f17493i;
        this.f17335q = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            m27559a(hlsMasterPlaylist, j, arrayList, arrayList2, map2);
        }
        m27563a(j, list, arrayList, arrayList2, map2);
        this.f17340v = arrayList.size();
        int i = 0;
        while (i < list2.size()) {
            HlsMasterPlaylist.Rendition rendition = list2.get(i);
            int i2 = i;
            HlsSampleStreamWrapper a = m27564a(3, new Uri[]{rendition.f17499a}, new Format[]{rendition.f17500b}, null, Collections.emptyList(), map2, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(a);
            a.m27527a(new TrackGroup[]{new TrackGroup(rendition.f17500b)}, 0, new int[0]);
            i = i2 + 1;
        }
        this.f17337s = (HlsSampleStreamWrapper[]) arrayList.toArray(new HlsSampleStreamWrapper[0]);
        this.f17339u = (int[][]) arrayList2.toArray(new int[0]);
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f17337s;
        this.f17335q = hlsSampleStreamWrapperArr.length;
        hlsSampleStreamWrapperArr[0].m27530a(true);
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            hlsSampleStreamWrapper.m27507j();
        }
        this.f17338t = this.f17337s;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            hlsSampleStreamWrapper.m27515e();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        TrackGroupArray trackGroupArray = this.f17336r;
        Assertions.m25717a(trackGroupArray);
        return trackGroupArray;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        return this.f17341w.mo27017g();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f17341w.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
    public void onPrepared() {
        int i = this.f17335q - 1;
        this.f17335q = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
                i2 += hlsSampleStreamWrapper.m27512f().f16881b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f17337s;
            int length = hlsSampleStreamWrapperArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper2 = hlsSampleStreamWrapperArr[i3];
                int i5 = hlsSampleStreamWrapper2.m27512f().f16881b;
                int i6 = i4;
                for (int i7 = 0; i7 < i5; i7++) {
                    i6++;
                    trackGroupArr[i6] = hlsSampleStreamWrapper2.m27512f().m27960a(i7);
                }
                i3++;
                i4 = i6;
            }
            this.f17336r = new TrackGroupArray(trackGroupArr);
            this.f17334p.mo28136a((MediaPeriod) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f17334p = callback;
        this.f17320b.mo27369b(this);
        m27556d(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return this.f17341w.mo27022c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00df, code lost:
        if (r11 == r8[0]) goto L59;
     */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo27024a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaPeriod.mo27024a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        if (this.f17336r != null) {
            return this.f17341w.mo27023b(j);
        }
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            hlsSampleStreamWrapper.m27507j();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17338t) {
            hlsSampleStreamWrapper.m27540a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f17338t;
        if (hlsSampleStreamWrapperArr.length > 0) {
            boolean b = hlsSampleStreamWrapperArr[0].m27522b(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = this.f17338t;
                if (i >= hlsSampleStreamWrapperArr2.length) {
                    break;
                }
                hlsSampleStreamWrapperArr2[i].m27522b(j, b);
                i++;
            }
            if (b) {
                this.f17329k.m27469a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
    /* renamed from: a */
    public void mo27495a(Uri uri) {
        this.f17320b.mo27370b(uri);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo27029a(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.f17334p.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* renamed from: a */
    public void mo27364a() {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            hlsSampleStreamWrapper.m27500q();
        }
        this.f17334p.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* renamed from: a */
    public boolean mo27363a(Uri uri, long j) {
        boolean z = true;
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f17337s) {
            z &= hlsSampleStreamWrapper.m27539a(uri, j);
        }
        this.f17334p.mo27029a((MediaPeriod.Callback) this);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m27559a(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r19, long r20, java.util.List<com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper> r22, java.util.List<int[]> r23, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r24) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaPeriod.m27559a(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist, long, java.util.List, java.util.List, java.util.Map):void");
    }

    /* renamed from: a */
    public final void m27563a(long j, List<HlsMasterPlaylist.Rendition> list, List<HlsSampleStreamWrapper> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).f17502d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (Util.m25334a((Object) str, (Object) list.get(i2).f17502d)) {
                        HlsMasterPlaylist.Rendition rendition = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(rendition.f17499a);
                        arrayList2.add(rendition.f17500b);
                        z &= Util.m25332a(rendition.f17500b.f13929i, 1) == 1;
                    }
                }
                Uri[] uriArr = new Uri[0];
                Util.m25313a((Object[]) uriArr);
                HlsSampleStreamWrapper a = m27564a(1, (Uri[]) arrayList.toArray(uriArr), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j);
                list3.add(Ints.m17128a(arrayList3));
                list2.add(a);
                if (this.f17331m && z) {
                    a.m27527a(new TrackGroup[]{new TrackGroup((Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* renamed from: a */
    public final HlsSampleStreamWrapper m27564a(int i, Uri[] uriArr, Format[] formatArr, @Nullable Format format, @Nullable List<Format> list, Map<String, DrmInitData> map, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.f17319a, this.f17320b, uriArr, formatArr, this.f17321c, this.f17322d, this.f17329k, list), map, this.f17327i, j, format, this.f17323e, this.f17324f, this.f17325g, this.f17326h, this.f17332n);
    }

    /* renamed from: a */
    public static Map<String, DrmInitData> m27558a(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitData = list.get(i);
            String str = drmInitData.f14958c;
            i++;
            DrmInitData drmInitData2 = drmInitData;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData3 = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData3.f14958c, str)) {
                    drmInitData2 = drmInitData2.m29491a(drmInitData3);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            hashMap.put(str, drmInitData2);
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Format m27562a(Format format) {
        String b = Util.m25295b(format.f13929i, 2);
        return new Format.Builder().m30513c(format.f13921a).m30510d(format.f13922b).m30516b(format.f13931k).m30504f(MimeTypes.m25577c(b)).m30522a(b).m30525a(format.f13930j).m30518b(format.f13926f).m30497j(format.f13927g).m30485p(format.f13937q).m30506f(format.f13938r).m30530a(format.f13939s).m30489n(format.f13924d).m30495k(format.f13925e).m30531a();
    }

    /* renamed from: a */
    public static Format m27561a(Format format, @Nullable Format format2, boolean z) {
        String str;
        String str2;
        int i;
        int i2;
        Metadata metadata;
        int i3;
        String str3 = null;
        int i4 = -1;
        if (format2 != null) {
            String str4 = format2.f13929i;
            Metadata metadata2 = format2.f13930j;
            int i5 = format2.f13945y;
            i2 = format2.f13924d;
            i = format2.f13925e;
            str2 = format2.f13923c;
            str3 = format2.f13922b;
            str = str4;
            metadata = metadata2;
            i3 = i5;
        } else {
            str = Util.m25295b(format.f13929i, 1);
            metadata = format.f13930j;
            if (z) {
                int i6 = format.f13945y;
                int i7 = format.f13924d;
                int i8 = format.f13925e;
                String str5 = format.f13923c;
                i3 = i6;
                str3 = format.f13922b;
                str2 = str5;
                i = i8;
                i2 = i7;
            } else {
                str2 = null;
                i3 = -1;
                i2 = 0;
                i = 0;
            }
        }
        String c = MimeTypes.m25577c(str);
        int i9 = z ? format.f13926f : -1;
        if (z) {
            i4 = format.f13927g;
        }
        return new Format.Builder().m30513c(format.f13921a).m30510d(str3).m30516b(format.f13931k).m30504f(c).m30522a(str).m30525a(metadata).m30518b(i9).m30497j(i4).m30515c(i3).m30489n(i2).m30495k(i).m30507e(str2).m30531a();
    }
}
