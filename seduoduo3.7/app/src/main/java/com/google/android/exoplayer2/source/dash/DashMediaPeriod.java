package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.Descriptor;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream.ReleaseCallback<DashChunkSource> {

    /* renamed from: a */
    public static final Pattern f17013a = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: b */
    public static final Pattern f17014b = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: c */
    public final int f17015c;

    /* renamed from: d */
    public final DashChunkSource.Factory f17016d;
    @Nullable

    /* renamed from: e */
    public final TransferListener f17017e;

    /* renamed from: f */
    public final DrmSessionManager f17018f;

    /* renamed from: g */
    public final LoadErrorHandlingPolicy f17019g;

    /* renamed from: h */
    public final long f17020h;

    /* renamed from: i */
    public final LoaderErrorThrower f17021i;

    /* renamed from: j */
    public final Allocator f17022j;

    /* renamed from: k */
    public final TrackGroupArray f17023k;

    /* renamed from: l */
    public final TrackGroupInfo[] f17024l;

    /* renamed from: m */
    public final CompositeSequenceableLoaderFactory f17025m;

    /* renamed from: n */
    public final PlayerEmsgHandler f17026n;

    /* renamed from: p */
    public final MediaSourceEventListener.EventDispatcher f17028p;

    /* renamed from: q */
    public final DrmSessionEventListener.EventDispatcher f17029q;
    @Nullable

    /* renamed from: r */
    public MediaPeriod.Callback f17030r;

    /* renamed from: u */
    public SequenceableLoader f17033u;

    /* renamed from: v */
    public DashManifest f17034v;

    /* renamed from: w */
    public int f17035w;

    /* renamed from: x */
    public List<EventStream> f17036x;

    /* renamed from: s */
    public ChunkSampleStream<DashChunkSource>[] f17031s = m27852a(0);

    /* renamed from: t */
    public EventSampleStream[] f17032t = new EventSampleStream[0];

    /* renamed from: o */
    public final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.PlayerTrackEmsgHandler> f17027o = new IdentityHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackGroupInfo {

        /* renamed from: a */
        public final int[] f17037a;

        /* renamed from: b */
        public final int f17038b;

        /* renamed from: c */
        public final int f17039c;

        /* renamed from: d */
        public final int f17040d;

        /* renamed from: e */
        public final int f17041e;

        /* renamed from: f */
        public final int f17042f;

        /* renamed from: g */
        public final int f17043g;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface TrackGroupCategory {
        }

        public TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f17038b = i;
            this.f17037a = iArr;
            this.f17039c = i2;
            this.f17041e = i3;
            this.f17042f = i4;
            this.f17043g = i5;
            this.f17040d = i6;
        }

        /* renamed from: a */
        public static TrackGroupInfo m27830a(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1);
        }

        /* renamed from: b */
        public static TrackGroupInfo m27828b(int[] iArr, int i) {
            return new TrackGroupInfo(5, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m27829a(int[] iArr, int i) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m27831a(int i) {
            return new TrackGroupInfo(5, 2, new int[0], -1, -1, -1, i);
        }
    }

    public DashMediaPeriod(int i, DashManifest dashManifest, int i2, DashChunkSource.Factory factory, @Nullable TransferListener transferListener, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, long j, LoaderErrorThrower loaderErrorThrower, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback) {
        this.f17015c = i;
        this.f17034v = dashManifest;
        this.f17035w = i2;
        this.f17016d = factory;
        this.f17017e = transferListener;
        this.f17018f = drmSessionManager;
        this.f17029q = eventDispatcher;
        this.f17019g = loadErrorHandlingPolicy;
        this.f17028p = eventDispatcher2;
        this.f17020h = j;
        this.f17021i = loaderErrorThrower;
        this.f17022j = allocator;
        this.f17025m = compositeSequenceableLoaderFactory;
        this.f17026n = new PlayerEmsgHandler(dashManifest, playerEmsgCallback, allocator);
        this.f17033u = compositeSequenceableLoaderFactory.mo28216a(this.f17031s);
        Period a = dashManifest.m27728a(i2);
        this.f17036x = a.f17189d;
        Pair<TrackGroupArray, TrackGroupInfo[]> a2 = m27849a(drmSessionManager, a.f17188c, this.f17036x);
        this.f17023k = (TrackGroupArray) a2.first;
        this.f17024l = (TrackGroupInfo[]) a2.second;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        return this.f17033u.mo27023b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        this.f17033u.mo27021c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        this.f17021i.mo25917a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        return this.f17023k;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        return this.f17033u.mo27017g();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f17033u.isLoading();
    }

    /* renamed from: a */
    public void m27845a(DashManifest dashManifest, int i) {
        EventSampleStream[] eventSampleStreamArr;
        this.f17034v = dashManifest;
        this.f17035w = i;
        this.f17026n.m27750a(dashManifest);
        ChunkSampleStream<DashChunkSource>[] chunkSampleStreamArr = this.f17031s;
        if (chunkSampleStreamArr != null) {
            for (ChunkSampleStream<DashChunkSource> chunkSampleStream : chunkSampleStreamArr) {
                chunkSampleStream.m27876i().mo27775a(dashManifest, i);
            }
            this.f17030r.mo27029a((MediaPeriod.Callback) this);
        }
        this.f17036x = dashManifest.m27728a(i).f17189d;
        for (EventSampleStream eventSampleStream : this.f17032t) {
            Iterator<EventStream> it = this.f17036x.iterator();
            while (true) {
                if (it.hasNext()) {
                    EventStream next = it.next();
                    if (next.m27657a().equals(eventSampleStream.m27757c())) {
                        boolean z = true;
                        int a = dashManifest.m27729a() - 1;
                        if (!dashManifest.f17156d || i != a) {
                            z = false;
                        }
                        eventSampleStream.m27758a(next, z);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void mo27029a(ChunkSampleStream<DashChunkSource> chunkSampleStream) {
        this.f17030r.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return this.f17033u.mo27022c();
    }

    @Nullable
    /* renamed from: b */
    public static Descriptor m27834b(List<Descriptor> list) {
        return m27842a(list, "http://dashif.org/guidelines/trickmode");
    }

    /* renamed from: c */
    public static int[][] m27832c(List<AdaptationSet> list) {
        int i;
        Descriptor a;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(list.get(i2).f17147a, i2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i2));
            arrayList.add(arrayList2);
            sparseArray.put(i2, arrayList2);
        }
        for (int i3 = 0; i3 < size; i3++) {
            AdaptationSet adaptationSet = list.get(i3);
            Descriptor b = m27834b(adaptationSet.f17151e);
            if (b == null) {
                b = m27834b(adaptationSet.f17152f);
            }
            if (b == null || (i = sparseIntArray.get(Integer.parseInt(b.f17179b), -1)) == -1) {
                i = i3;
            }
            if (i == i3 && (a = m27843a(adaptationSet.f17152f)) != null) {
                int i4 = i;
                for (String str : Util.m25330a(a.f17179b, ",")) {
                    int i5 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i5 != -1) {
                        i4 = Math.min(i4, i5);
                    }
                }
                i = i4;
            }
            if (i != i3) {
                List list2 = (List) sparseArray.get(i3);
                List list3 = (List) sparseArray.get(i);
                list3.addAll(list2);
                sparseArray.put(i3, list3);
                arrayList.remove(list2);
            }
        }
        int[][] iArr = new int[arrayList.size()];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            iArr[i6] = Ints.m17128a((Collection) arrayList.get(i6));
            Arrays.sort(iArr[i6]);
        }
        return iArr;
    }

    /* renamed from: b */
    public static boolean m27833b(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Representation> list2 = list.get(i).f17149c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f17204e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m27853a() {
        this.f17026n.m27741d();
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.f17031s) {
            chunkSampleStream.m27887a(this);
        }
        this.f17030r = null;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSampleStream.ReleaseCallback
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo27847a(ChunkSampleStream<DashChunkSource> chunkSampleStream) {
        PlayerEmsgHandler.PlayerTrackEmsgHandler remove = this.f17027o.remove(chunkSampleStream);
        if (remove != null) {
            remove.m27730c();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f17030r = callback;
        callback.mo28136a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int[] a = m27839a(exoTrackSelectionArr);
        m27836a(exoTrackSelectionArr, zArr, sampleStreamArr);
        m27838a(exoTrackSelectionArr, sampleStreamArr, a);
        m27837a(exoTrackSelectionArr, sampleStreamArr, zArr2, j, a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) sampleStream);
            } else if (sampleStream instanceof EventSampleStream) {
                arrayList2.add((EventSampleStream) sampleStream);
            }
        }
        this.f17031s = m27852a(arrayList.size());
        arrayList.toArray(this.f17031s);
        this.f17032t = new EventSampleStream[arrayList2.size()];
        arrayList2.toArray(this.f17032t);
        this.f17033u = this.f17025m.mo28216a(this.f17031s);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.f17031s) {
            chunkSampleStream.m27892a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.f17031s) {
            chunkSampleStream.m27895a(j);
        }
        for (EventSampleStream eventSampleStream : this.f17032t) {
            eventSampleStream.m27759a(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        ChunkSampleStream<DashChunkSource>[] chunkSampleStreamArr;
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.f17031s) {
            if (chunkSampleStream.f16959a == 2) {
                return chunkSampleStream.m27893a(j, seekParameters);
            }
        }
        return j;
    }

    /* renamed from: a */
    public final int[] m27839a(ExoTrackSelection[] exoTrackSelectionArr) {
        int[] iArr = new int[exoTrackSelectionArr.length];
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (exoTrackSelectionArr[i] != null) {
                iArr[i] = this.f17023k.m27959a(exoTrackSelectionArr[i].mo26508e());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    public final void m27836a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (exoTrackSelectionArr[i] == null || !zArr[i]) {
                if (sampleStreamArr[i] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) sampleStreamArr[i]).m27887a(this);
                } else if (sampleStreamArr[i] instanceof ChunkSampleStream.EmbeddedSampleStream) {
                    ((ChunkSampleStream.EmbeddedSampleStream) sampleStreamArr[i]).m27869d();
                }
                sampleStreamArr[i] = null;
            }
        }
    }

    /* renamed from: a */
    public final void m27838a(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if ((sampleStreamArr[i] instanceof EmptySampleStream) || (sampleStreamArr[i] instanceof ChunkSampleStream.EmbeddedSampleStream)) {
                int a = m27850a(i, iArr);
                if (a == -1) {
                    z = sampleStreamArr[i] instanceof EmptySampleStream;
                } else {
                    z = (sampleStreamArr[i] instanceof ChunkSampleStream.EmbeddedSampleStream) && ((ChunkSampleStream.EmbeddedSampleStream) sampleStreamArr[i]).f16982a == sampleStreamArr[a];
                }
                if (!z) {
                    if (sampleStreamArr[i] instanceof ChunkSampleStream.EmbeddedSampleStream) {
                        ((ChunkSampleStream.EmbeddedSampleStream) sampleStreamArr[i]).m27869d();
                    }
                    sampleStreamArr[i] = null;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m27837a(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
            if (exoTrackSelection != null) {
                if (sampleStreamArr[i] == null) {
                    zArr[i] = true;
                    TrackGroupInfo trackGroupInfo = this.f17024l[iArr[i]];
                    int i2 = trackGroupInfo.f17039c;
                    if (i2 == 0) {
                        sampleStreamArr[i] = m27846a(trackGroupInfo, exoTrackSelection, j);
                    } else if (i2 == 2) {
                        sampleStreamArr[i] = new EventSampleStream(this.f17036x.get(trackGroupInfo.f17040d), exoTrackSelection.mo26508e().m27966a(0), this.f17034v.f17156d);
                    }
                } else if (sampleStreamArr[i] instanceof ChunkSampleStream) {
                    ((DashChunkSource) ((ChunkSampleStream) sampleStreamArr[i]).m27876i()).mo27774a(exoTrackSelection);
                }
            }
        }
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f17024l[iArr[i3]];
                if (trackGroupInfo2.f17039c == 1) {
                    int a = m27850a(i3, iArr);
                    if (a == -1) {
                        sampleStreamArr[i3] = new EmptySampleStream();
                    } else {
                        sampleStreamArr[i3] = ((ChunkSampleStream) sampleStreamArr[a]).m27894a(j, trackGroupInfo2.f17038b);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final int m27850a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f17024l[i2].f17041e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f17024l[i5].f17039c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static Pair<TrackGroupArray, TrackGroupInfo[]> m27849a(DrmSessionManager drmSessionManager, List<AdaptationSet> list, List<EventStream> list2) {
        int[][] c = m27832c(list);
        int length = c.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length];
        int a = m27851a(length, list, c, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[a];
        m27840a(list2, trackGroupArr, trackGroupInfoArr, m27848a(drmSessionManager, list, c, length, zArr, formatArr, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    /* renamed from: a */
    public static int m27851a(int i, List<AdaptationSet> list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m27833b(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            formatArr[i3] = m27841a(list, iArr[i3]);
            if (formatArr[i3].length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static int m27848a(DrmSessionManager drmSessionManager, List<AdaptationSet> list, int[][] iArr, int i, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f17149c);
            }
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i7 = 0; i7 < formatArr2.length; i7++) {
                Format format = ((Representation) arrayList.get(i7)).f17201b;
                formatArr2[i7] = format.m30539a(drmSessionManager.mo29467a(format));
            }
            AdaptationSet adaptationSet = list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i8 + 1;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (formatArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i5] = new TrackGroup(formatArr2);
            trackGroupInfoArr[i5] = TrackGroupInfo.m27830a(adaptationSet.f17148b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                Format.Builder builder = new Format.Builder();
                int i9 = adaptationSet.f17147a;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i9);
                sb.append(":emsg");
                trackGroupArr[i8] = new TrackGroup(builder.m30513c(sb.toString()).m30504f("application/x-emsg").m30531a());
                trackGroupInfoArr[i8] = TrackGroupInfo.m27828b(iArr2, i5);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(formatArr[i4]);
                trackGroupInfoArr[i2] = TrackGroupInfo.m27829a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* renamed from: a */
    public static void m27840a(List<EventStream> list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(new Format.Builder().m30513c(list.get(i3).m27657a()).m30504f("application/x-emsg").m30531a());
            i2++;
            trackGroupInfoArr[i2] = TrackGroupInfo.m27831a(i3);
        }
    }

    /* renamed from: a */
    public final ChunkSampleStream<DashChunkSource> m27846a(TrackGroupInfo trackGroupInfo, ExoTrackSelection exoTrackSelection, long j) {
        TrackGroup trackGroup;
        int i;
        TrackGroup trackGroup2;
        int i2;
        boolean z = trackGroupInfo.f17042f != -1;
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = null;
        if (z) {
            trackGroup = this.f17023k.m27960a(trackGroupInfo.f17042f);
            i = 1;
        } else {
            trackGroup = null;
            i = 0;
        }
        boolean z2 = trackGroupInfo.f17043g != -1;
        if (z2) {
            trackGroup2 = this.f17023k.m27960a(trackGroupInfo.f17043g);
            i += trackGroup2.f16877a;
        } else {
            trackGroup2 = null;
        }
        Format[] formatArr = new Format[i];
        int[] iArr = new int[i];
        if (z) {
            formatArr[0] = trackGroup.m27966a(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i3 = 0; i3 < trackGroup2.f16877a; i3++) {
                formatArr[i2] = trackGroup2.m27966a(i3);
                iArr[i2] = 3;
                arrayList.add(formatArr[i2]);
                i2++;
            }
        }
        if (this.f17034v.f17156d && z) {
            playerTrackEmsgHandler = this.f17026n.m27747b();
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler2 = playerTrackEmsgHandler;
        ChunkSampleStream<DashChunkSource> chunkSampleStream = new ChunkSampleStream<>(trackGroupInfo.f17038b, iArr, formatArr, this.f17016d.mo27772a(this.f17021i, this.f17034v, this.f17035w, trackGroupInfo.f17037a, exoTrackSelection, trackGroupInfo.f17038b, this.f17020h, z, arrayList, playerTrackEmsgHandler2, this.f17017e), this, this.f17022j, j, this.f17018f, this.f17029q, this.f17019g, this.f17028p);
        synchronized (this) {
            this.f17027o.put(chunkSampleStream, playerTrackEmsgHandler2);
        }
        return chunkSampleStream;
    }

    @Nullable
    /* renamed from: a */
    public static Descriptor m27843a(List<Descriptor> list) {
        return m27842a(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @Nullable
    /* renamed from: a */
    public static Descriptor m27842a(List<Descriptor> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if (str.equals(descriptor.f17178a)) {
                return descriptor;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Format[] m27841a(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            AdaptationSet adaptationSet = list.get(i);
            List<Descriptor> list2 = list.get(i).f17150d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                Descriptor descriptor = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.f17178a)) {
                    Format.Builder f = new Format.Builder().m30504f("application/cea-608");
                    int i3 = adaptationSet.f17147a;
                    StringBuilder sb = new StringBuilder(18);
                    sb.append(i3);
                    sb.append(":cea608");
                    return m27844a(descriptor, f17013a, f.m30513c(sb.toString()).m30531a());
                } else if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.f17178a)) {
                    Format.Builder f2 = new Format.Builder().m30504f("application/cea-708");
                    int i4 = adaptationSet.f17147a;
                    StringBuilder sb2 = new StringBuilder(18);
                    sb2.append(i4);
                    sb2.append(":cea708");
                    return m27844a(descriptor, f17014b, f2.m30513c(sb2.toString()).m30531a());
                }
            }
        }
        return new Format[0];
    }

    /* renamed from: a */
    public static Format[] m27844a(Descriptor descriptor, Pattern pattern, Format format) {
        String str = descriptor.f17179b;
        if (str == null) {
            return new Format[]{format};
        }
        String[] a = Util.m25330a(str, ";");
        Format[] formatArr = new Format[a.length];
        for (int i = 0; i < a.length; i++) {
            Matcher matcher = pattern.matcher(a[i]);
            if (!matcher.matches()) {
                return new Format[]{format};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            Format.Builder a2 = format.m30541a();
            String str2 = format.f13921a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(parseInt);
            formatArr[i] = a2.m30513c(sb.toString()).m30529a(parseInt).m30507e(matcher.group(2)).m30531a();
        }
        return formatArr;
    }

    /* renamed from: a */
    public static ChunkSampleStream<DashChunkSource>[] m27852a(int i) {
        return new ChunkSampleStream[i];
    }
}
