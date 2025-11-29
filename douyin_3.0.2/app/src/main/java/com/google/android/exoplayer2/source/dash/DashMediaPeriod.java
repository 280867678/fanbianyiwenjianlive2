package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.p170a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.Descriptor;
import com.google.android.exoplayer2.source.dash.p170a.EventStream;
import com.google.android.exoplayer2.source.dash.p170a.Period;
import com.google.android.exoplayer2.source.dash.p170a.Representation;
import com.google.android.exoplayer2.source.p169a.ChunkSampleStream;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DashMediaPeriod implements ChunkSampleStream.AbstractC2275b<DashChunkSource>, MediaPeriod, SequenceableLoader.AbstractC2399a<ChunkSampleStream<DashChunkSource>> {

    /* renamed from: a */
    final int f15954a;

    /* renamed from: b */
    private final DashChunkSource.AbstractC2307a f15955b;

    /* renamed from: c */
    private final int f15956c;

    /* renamed from: d */
    private final long f15957d;

    /* renamed from: e */
    private final LoaderErrorThrower f15958e;

    /* renamed from: f */
    private final Allocator f15959f;

    /* renamed from: g */
    private final TrackGroupArray f15960g;

    /* renamed from: h */
    private final TrackGroupInfo[] f15961h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f15962i;

    /* renamed from: j */
    private final PlayerEmsgHandler f15963j;

    /* renamed from: l */
    private MediaSourceEventListener.C2383a f15965l;
    @Nullable

    /* renamed from: m */
    private MediaPeriod.AbstractC2366a f15966m;

    /* renamed from: p */
    private SequenceableLoader f15969p;

    /* renamed from: q */
    private DashManifest f15970q;

    /* renamed from: r */
    private int f15971r;

    /* renamed from: s */
    private List<EventStream> f15972s;

    /* renamed from: t */
    private boolean f15973t;

    /* renamed from: n */
    private ChunkSampleStream<DashChunkSource>[] f15967n = m22083a(0);

    /* renamed from: o */
    private EventSampleStream[] f15968o = new EventSampleStream[0];

    /* renamed from: k */
    private final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.C2324c> f15964k = new IdentityHashMap<>();

    public DashMediaPeriod(int i, DashManifest bVar, int i2, DashChunkSource.AbstractC2307a aVar, int i3, MediaSourceEventListener.C2383a aVar2, long j, LoaderErrorThrower rVar, Allocator bVar2, CompositeSequenceableLoaderFactory gVar, PlayerEmsgHandler.AbstractC2323b bVar3) {
        this.f15954a = i;
        this.f15970q = bVar;
        this.f15971r = i2;
        this.f15955b = aVar;
        this.f15956c = i3;
        this.f15965l = aVar2;
        this.f15957d = j;
        this.f15958e = rVar;
        this.f15959f = bVar2;
        this.f15962i = gVar;
        this.f15963j = new PlayerEmsgHandler(bVar, bVar3, bVar2);
        this.f15969p = gVar.mo21624a(this.f15967n);
        Period a = bVar.m22059a(i2);
        this.f15972s = a.f16031d;
        Pair<TrackGroupArray, TrackGroupInfo[]> a2 = m22076a(a.f16030c, this.f15972s);
        this.f15960g = (TrackGroupArray) a2.first;
        this.f15961h = (TrackGroupInfo[]) a2.second;
        aVar2.m21451a();
    }

    /* renamed from: a */
    public void m22078a(DashManifest bVar, int i) {
        EventSampleStream[] hVarArr;
        this.f15970q = bVar;
        if (this.f15971r != i) {
            MediaSourceEventListener.C2383a aVar = this.f15965l;
            this.f15965l = aVar.m21448a(0, aVar.f16838b.m21546a(i), bVar.m22059a(i).f16029b);
        }
        this.f15971r = i;
        this.f15963j.m21878a(bVar);
        ChunkSampleStream<DashChunkSource>[] fVarArr = this.f15967n;
        if (fVarArr != null) {
            for (ChunkSampleStream<DashChunkSource> fVar : fVarArr) {
                fVar.m22192a().mo21902a(bVar, i);
            }
            this.f15966m.mo21342a((MediaPeriod.AbstractC2366a) this);
        }
        this.f15972s = bVar.m22059a(i).f16031d;
        for (EventSampleStream hVar : this.f15968o) {
            Iterator<EventStream> it = this.f15972s.iterator();
            while (true) {
                if (it.hasNext()) {
                    EventStream next = it.next();
                    if (next.m22001a().equals(hVar.m21886a())) {
                        boolean z = true;
                        int a = bVar.m22060a() - 1;
                        if (!bVar.f15999d || i != a) {
                            z = false;
                        }
                        hVar.m21885a(next, z);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m22065f() {
        this.f15963j.m21875b();
        for (ChunkSampleStream<DashChunkSource> fVar : this.f15967n) {
            fVar.m22182a(this);
        }
        this.f15966m = null;
        this.f15965l.m21434b();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.p169a.ChunkSampleStream.AbstractC2275b
    /* renamed from: a */
    public synchronized void mo22080a(ChunkSampleStream<DashChunkSource> fVar) {
        PlayerEmsgHandler.C2324c remove = this.f15964k.remove(fVar);
        if (remove != null) {
            remove.m21860a();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f15966m = aVar;
        aVar.mo21424a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        this.f15958e.mo20438a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f15960g;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        int[] a = m22072a(fVarArr);
        m22069a(fVarArr, zArr, xVarArr);
        m22071a(fVarArr, xVarArr, a);
        m22070a(fVarArr, xVarArr, zArr2, j, a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream xVar : xVarArr) {
            if (xVar instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) xVar);
            } else if (xVar instanceof EventSampleStream) {
                arrayList2.add((EventSampleStream) xVar);
            }
        }
        this.f15967n = m22083a(arrayList.size());
        arrayList.toArray(this.f15967n);
        this.f15968o = new EventSampleStream[arrayList2.size()];
        arrayList2.toArray(this.f15968o);
        this.f15969p = this.f15962i.mo21624a(this.f15967n);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> fVar : this.f15967n) {
            fVar.m22187a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f15969p.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        return this.f15969p.mo21345c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return this.f15969p.mo21343e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (this.f15973t) {
            return C2061C.f13111b;
        }
        this.f15965l.m21429c();
        this.f15973t = true;
        return C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f15969p.mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        for (ChunkSampleStream<DashChunkSource> fVar : this.f15967n) {
            fVar.m22178b(j);
        }
        for (EventSampleStream hVar : this.f15968o) {
            hVar.m21884b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        ChunkSampleStream<DashChunkSource>[] fVarArr;
        for (ChunkSampleStream<DashChunkSource> fVar : this.f15967n) {
            if (fVar.f15791a == 2) {
                return fVar.m22188a(j, aaVar);
            }
        }
        return j;
    }

    /* renamed from: b */
    public void mo21342a(ChunkSampleStream<DashChunkSource> fVar) {
        this.f15966m.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* renamed from: a */
    private int[] m22072a(TrackSelection[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] != null) {
                iArr[i] = this.f15960g.m22209a(fVarArr[i].mo20902f());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private void m22069a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] == null || !zArr[i]) {
                if (xVarArr[i] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) xVarArr[i]).m22182a(this);
                } else if (xVarArr[i] instanceof ChunkSampleStream.C2274a) {
                    ((ChunkSampleStream.C2274a) xVarArr[i]).m22168a();
                }
                xVarArr[i] = null;
            }
        }
    }

    /* renamed from: a */
    private void m22071a(TrackSelection[] fVarArr, SampleStream[] xVarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < fVarArr.length; i++) {
            if ((xVarArr[i] instanceof EmptySampleStream) || (xVarArr[i] instanceof ChunkSampleStream.C2274a)) {
                int a = m22081a(i, iArr);
                if (a == -1) {
                    z = xVarArr[i] instanceof EmptySampleStream;
                } else {
                    z = (xVarArr[i] instanceof ChunkSampleStream.C2274a) && ((ChunkSampleStream.C2274a) xVarArr[i]).f15812a == xVarArr[a];
                }
                if (!z) {
                    if (xVarArr[i] instanceof ChunkSampleStream.C2274a) {
                        ((ChunkSampleStream.C2274a) xVarArr[i]).m22168a();
                    }
                    xVarArr[i] = null;
                }
            }
        }
    }

    /* renamed from: a */
    private void m22070a(TrackSelection[] fVarArr, SampleStream[] xVarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] == null && fVarArr[i] != null) {
                zArr[i] = true;
                TrackGroupInfo trackGroupInfo = this.f15961h[iArr[i]];
                if (trackGroupInfo.f15979c == 0) {
                    xVarArr[i] = m22079a(trackGroupInfo, fVarArr[i], j);
                } else if (trackGroupInfo.f15979c == 2) {
                    xVarArr[i] = new EventSampleStream(this.f15972s.get(trackGroupInfo.f15980d), fVarArr[i].mo20902f().m22215a(0), this.f15970q.f15999d);
                }
            }
        }
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (xVarArr[i2] == null && fVarArr[i2] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f15961h[iArr[i2]];
                if (trackGroupInfo2.f15979c == 1) {
                    int a = m22081a(i2, iArr);
                    if (a == -1) {
                        xVarArr[i2] = new EmptySampleStream();
                    } else {
                        xVarArr[i2] = ((ChunkSampleStream) xVarArr[a]).m22189a(j, trackGroupInfo2.f15978b);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private int m22081a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f15961h[i2].f15981e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f15961h[i5].f15979c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static Pair<TrackGroupArray, TrackGroupInfo[]> m22076a(List<AdaptationSet> list, List<EventStream> list2) {
        int[][] a = m22077a(list);
        int length = a.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a2 = m22082a(length, list, a, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a2];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[a2];
        m22074a(list2, trackGroupArr, trackGroupInfoArr, m22073a(list, a, length, zArr, zArr2, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    /* renamed from: a */
    private static int[][] m22077a(List<AdaptationSet> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f15991b, i);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                Descriptor b = m22067b(list.get(i3).f15995f);
                if (b == null) {
                    i2++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i3;
                    iArr[i2] = iArr2;
                } else {
                    String[] split = b.f16021b.split(",");
                    int[] iArr3 = new int[split.length + 1];
                    iArr3[0] = i3;
                    int i4 = 0;
                    while (i4 < split.length) {
                        int i5 = sparseIntArray.get(Integer.parseInt(split[i4]));
                        zArr[i5] = true;
                        i4++;
                        iArr3[i4] = i5;
                    }
                    i2++;
                    iArr[i2] = iArr3;
                }
            }
        }
        return i2 < size ? (int[][]) Arrays.copyOf(iArr, i2) : iArr;
    }

    /* renamed from: a */
    private static int m22082a(int i, List<AdaptationSet> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m22075a(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (m22066b(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static int m22073a(List<AdaptationSet> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr2) {
                arrayList.addAll(list.get(i5).f15993d);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i6 = 0; i6 < formatArr.length; i6++) {
                formatArr[i6] = ((Representation) arrayList.get(i6)).f16039d;
            }
            AdaptationSet aVar = list.get(iArr2[0]);
            int i7 = i3 + 1;
            if (zArr[i4]) {
                i2 = i7 + 1;
            } else {
                i2 = i7;
                i7 = -1;
            }
            if (zArr2[i4]) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i3] = new TrackGroup(formatArr);
            trackGroupInfoArr[i3] = TrackGroupInfo.m22063a(aVar.f15992c, iArr2, i3, i7, i2);
            if (i7 != -1) {
                trackGroupArr[i7] = new TrackGroup(Format.m23775a(aVar.f15991b + ":emsg", MimeTypes.f18424ai, (String) null, -1, (DrmInitData) null));
                trackGroupInfoArr[i7] = TrackGroupInfo.m22062a(iArr2, i3);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(Format.m23789a(aVar.f15991b + ":cea608", MimeTypes.f18411W, 0, null));
                trackGroupInfoArr[i2] = TrackGroupInfo.m22061b(iArr2, i3);
            }
        }
        return i3;
    }

    /* renamed from: a */
    private static void m22074a(List<EventStream> list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(Format.m23775a(list.get(i3).m22001a(), MimeTypes.f18424ai, (String) null, -1, (DrmInitData) null));
            i2++;
            trackGroupInfoArr[i2] = TrackGroupInfo.m22064a(i3);
        }
    }

    /* renamed from: a */
    private ChunkSampleStream<DashChunkSource> m22079a(TrackGroupInfo trackGroupInfo, TrackSelection fVar, long j) {
        int i;
        Format[] formatArr;
        int[] iArr;
        int[] iArr2 = new int[2];
        Format[] formatArr2 = new Format[2];
        boolean z = trackGroupInfo.f15982f != -1;
        if (z) {
            formatArr2[0] = this.f15960g.m22210a(trackGroupInfo.f15982f).m22215a(0);
            iArr2[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = trackGroupInfo.f15983g != -1;
        if (z2) {
            formatArr2[i] = this.f15960g.m22210a(trackGroupInfo.f15983g).m22215a(0);
            i++;
            iArr2[i] = 3;
        }
        if (i < iArr2.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr2, i);
            iArr = Arrays.copyOf(iArr2, i);
        } else {
            formatArr = formatArr2;
            iArr = iArr2;
        }
        PlayerEmsgHandler.C2324c a = (!this.f15970q.f15999d || !z) ? null : this.f15963j.m21883a();
        ChunkSampleStream<DashChunkSource> fVar2 = new ChunkSampleStream<>(trackGroupInfo.f15978b, iArr, formatArr, this.f15955b.mo21896a(this.f15958e, this.f15970q, this.f15971r, trackGroupInfo.f15977a, fVar, trackGroupInfo.f15978b, this.f15957d, z, z2, a), this, this.f15959f, j, this.f15956c, this.f15965l);
        synchronized (this) {
            this.f15964k.put(fVar2, a);
        }
        return fVar2;
    }

    /* renamed from: b */
    private static Descriptor m22067b(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f16020a)) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m22075a(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Representation> list2 = list.get(i).f15993d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f16042g.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m22066b(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Descriptor> list2 = list.get(i).f15994e;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i2).f16020a)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static ChunkSampleStream<DashChunkSource>[] m22083a(int i) {
        return new ChunkSampleStream[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackGroupInfo {

        /* renamed from: h */
        private static final int f15974h = 0;

        /* renamed from: i */
        private static final int f15975i = 1;

        /* renamed from: j */
        private static final int f15976j = 2;

        /* renamed from: a */
        public final int[] f15977a;

        /* renamed from: b */
        public final int f15978b;

        /* renamed from: c */
        public final int f15979c;

        /* renamed from: d */
        public final int f15980d;

        /* renamed from: e */
        public final int f15981e;

        /* renamed from: f */
        public final int f15982f;

        /* renamed from: g */
        public final int f15983g;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface TrackGroupCategory {
        }

        /* renamed from: a */
        public static TrackGroupInfo m22063a(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m22062a(int[] iArr, int i) {
            return new TrackGroupInfo(4, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static TrackGroupInfo m22061b(int[] iArr, int i) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m22064a(int i) {
            return new TrackGroupInfo(4, 2, null, -1, -1, -1, i);
        }

        private TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f15978b = i;
            this.f15977a = iArr;
            this.f15979c = i2;
            this.f15981e = i3;
            this.f15982f = i4;
            this.f15983g = i5;
            this.f15980d = i6;
        }
    }
}
