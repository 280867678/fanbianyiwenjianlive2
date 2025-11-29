package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.source.dash.p190a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.dash.p190a.Descriptor;
import com.google.android.exoplayer2.source.dash.p190a.EventStream;
import com.google.android.exoplayer2.source.dash.p190a.Period;
import com.google.android.exoplayer2.source.dash.p190a.Representation;
import com.google.android.exoplayer2.source.p189a.ChunkSampleStream;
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
public final class DashMediaPeriod implements ChunkSampleStream.AbstractC2637b<DashChunkSource>, MediaPeriod, SequenceableLoader.AbstractC2761a<ChunkSampleStream<DashChunkSource>> {

    /* renamed from: a */
    final int f17980a;

    /* renamed from: b */
    private final DashChunkSource.AbstractC2669a f17981b;

    /* renamed from: c */
    private final int f17982c;

    /* renamed from: d */
    private final long f17983d;

    /* renamed from: e */
    private final LoaderErrorThrower f17984e;

    /* renamed from: f */
    private final Allocator f17985f;

    /* renamed from: g */
    private final TrackGroupArray f17986g;

    /* renamed from: h */
    private final TrackGroupInfo[] f17987h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f17988i;

    /* renamed from: j */
    private final PlayerEmsgHandler f17989j;

    /* renamed from: l */
    private MediaSourceEventListener.C2745a f17991l;
    @Nullable

    /* renamed from: m */
    private MediaPeriod.AbstractC2728a f17992m;

    /* renamed from: p */
    private SequenceableLoader f17995p;

    /* renamed from: q */
    private DashManifest f17996q;

    /* renamed from: r */
    private int f17997r;

    /* renamed from: s */
    private List<EventStream> f17998s;

    /* renamed from: t */
    private boolean f17999t;

    /* renamed from: n */
    private ChunkSampleStream<DashChunkSource>[] f17993n = m24668a(0);

    /* renamed from: o */
    private EventSampleStream[] f17994o = new EventSampleStream[0];

    /* renamed from: k */
    private final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.C2686c> f17990k = new IdentityHashMap<>();

    public DashMediaPeriod(int i, DashManifest bVar, int i2, DashChunkSource.AbstractC2669a aVar, int i3, MediaSourceEventListener.C2745a aVar2, long j, LoaderErrorThrower rVar, Allocator bVar2, CompositeSequenceableLoaderFactory gVar, PlayerEmsgHandler.AbstractC2685b bVar3) {
        this.f17980a = i;
        this.f17996q = bVar;
        this.f17997r = i2;
        this.f17981b = aVar;
        this.f17982c = i3;
        this.f17991l = aVar2;
        this.f17983d = j;
        this.f17984e = rVar;
        this.f17985f = bVar2;
        this.f17988i = gVar;
        this.f17989j = new PlayerEmsgHandler(bVar, bVar3, bVar2);
        this.f17995p = gVar.mo24209a(this.f17993n);
        Period a = bVar.m24644a(i2);
        this.f17998s = a.f18057d;
        Pair<TrackGroupArray, TrackGroupInfo[]> a2 = m24661a(a.f18056c, this.f17998s);
        this.f17986g = (TrackGroupArray) a2.first;
        this.f17987h = (TrackGroupInfo[]) a2.second;
        aVar2.m24036a();
    }

    /* renamed from: a */
    public void m24663a(DashManifest bVar, int i) {
        EventSampleStream[] hVarArr;
        this.f17996q = bVar;
        if (this.f17997r != i) {
            MediaSourceEventListener.C2745a aVar = this.f17991l;
            this.f17991l = aVar.m24033a(0, aVar.f18864b.m24131a(i), bVar.m24644a(i).f18055b);
        }
        this.f17997r = i;
        this.f17989j.m24463a(bVar);
        ChunkSampleStream<DashChunkSource>[] fVarArr = this.f17993n;
        if (fVarArr != null) {
            for (ChunkSampleStream<DashChunkSource> fVar : fVarArr) {
                fVar.m24777a().mo24487a(bVar, i);
            }
            this.f17992m.mo23927a((MediaPeriod.AbstractC2728a) this);
        }
        this.f17998s = bVar.m24644a(i).f18057d;
        for (EventSampleStream hVar : this.f17994o) {
            Iterator<EventStream> it = this.f17998s.iterator();
            while (true) {
                if (it.hasNext()) {
                    EventStream next = it.next();
                    if (next.m24586a().equals(hVar.m24471a())) {
                        boolean z = true;
                        int a = bVar.m24645a() - 1;
                        if (!bVar.f18025d || i != a) {
                            z = false;
                        }
                        hVar.m24470a(next, z);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m24650f() {
        this.f17989j.m24460b();
        for (ChunkSampleStream<DashChunkSource> fVar : this.f17993n) {
            fVar.m24767a(this);
        }
        this.f17992m = null;
        this.f17991l.m24019b();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.p189a.ChunkSampleStream.AbstractC2637b
    /* renamed from: a */
    public synchronized void mo24665a(ChunkSampleStream<DashChunkSource> fVar) {
        PlayerEmsgHandler.C2686c remove = this.f17990k.remove(fVar);
        if (remove != null) {
            remove.m24445a();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f17992m = aVar;
        aVar.mo24009a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        this.f17984e.mo23023a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f17986g;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        int[] a = m24657a(fVarArr);
        m24654a(fVarArr, zArr, xVarArr);
        m24656a(fVarArr, xVarArr, a);
        m24655a(fVarArr, xVarArr, zArr2, j, a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream xVar : xVarArr) {
            if (xVar instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) xVar);
            } else if (xVar instanceof EventSampleStream) {
                arrayList2.add((EventSampleStream) xVar);
            }
        }
        this.f17993n = m24668a(arrayList.size());
        arrayList.toArray(this.f17993n);
        this.f17994o = new EventSampleStream[arrayList2.size()];
        arrayList2.toArray(this.f17994o);
        this.f17995p = this.f17988i.mo24209a(this.f17993n);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> fVar : this.f17993n) {
            fVar.m24772a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f17995p.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        return this.f17995p.mo23930c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return this.f17995p.mo23928e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (this.f17999t) {
            return C2423C.f15137b;
        }
        this.f17991l.m24014c();
        this.f17999t = true;
        return C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f17995p.mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        for (ChunkSampleStream<DashChunkSource> fVar : this.f17993n) {
            fVar.m24763b(j);
        }
        for (EventSampleStream hVar : this.f17994o) {
            hVar.m24469b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        ChunkSampleStream<DashChunkSource>[] fVarArr;
        for (ChunkSampleStream<DashChunkSource> fVar : this.f17993n) {
            if (fVar.f17817a == 2) {
                return fVar.m24773a(j, aaVar);
            }
        }
        return j;
    }

    /* renamed from: b */
    public void mo23927a(ChunkSampleStream<DashChunkSource> fVar) {
        this.f17992m.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* renamed from: a */
    private int[] m24657a(TrackSelection[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] != null) {
                iArr[i] = this.f17986g.m24794a(fVarArr[i].mo23487f());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private void m24654a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] == null || !zArr[i]) {
                if (xVarArr[i] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) xVarArr[i]).m24767a(this);
                } else if (xVarArr[i] instanceof ChunkSampleStream.C2636a) {
                    ((ChunkSampleStream.C2636a) xVarArr[i]).m24753a();
                }
                xVarArr[i] = null;
            }
        }
    }

    /* renamed from: a */
    private void m24656a(TrackSelection[] fVarArr, SampleStream[] xVarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < fVarArr.length; i++) {
            if ((xVarArr[i] instanceof EmptySampleStream) || (xVarArr[i] instanceof ChunkSampleStream.C2636a)) {
                int a = m24666a(i, iArr);
                if (a == -1) {
                    z = xVarArr[i] instanceof EmptySampleStream;
                } else {
                    z = (xVarArr[i] instanceof ChunkSampleStream.C2636a) && ((ChunkSampleStream.C2636a) xVarArr[i]).f17838a == xVarArr[a];
                }
                if (!z) {
                    if (xVarArr[i] instanceof ChunkSampleStream.C2636a) {
                        ((ChunkSampleStream.C2636a) xVarArr[i]).m24753a();
                    }
                    xVarArr[i] = null;
                }
            }
        }
    }

    /* renamed from: a */
    private void m24655a(TrackSelection[] fVarArr, SampleStream[] xVarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] == null && fVarArr[i] != null) {
                zArr[i] = true;
                TrackGroupInfo trackGroupInfo = this.f17987h[iArr[i]];
                if (trackGroupInfo.f18005c == 0) {
                    xVarArr[i] = m24664a(trackGroupInfo, fVarArr[i], j);
                } else if (trackGroupInfo.f18005c == 2) {
                    xVarArr[i] = new EventSampleStream(this.f17998s.get(trackGroupInfo.f18006d), fVarArr[i].mo23487f().m24800a(0), this.f17996q.f18025d);
                }
            }
        }
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (xVarArr[i2] == null && fVarArr[i2] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f17987h[iArr[i2]];
                if (trackGroupInfo2.f18005c == 1) {
                    int a = m24666a(i2, iArr);
                    if (a == -1) {
                        xVarArr[i2] = new EmptySampleStream();
                    } else {
                        xVarArr[i2] = ((ChunkSampleStream) xVarArr[a]).m24774a(j, trackGroupInfo2.f18004b);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private int m24666a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f17987h[i2].f18007e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f17987h[i5].f18005c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static Pair<TrackGroupArray, TrackGroupInfo[]> m24661a(List<AdaptationSet> list, List<EventStream> list2) {
        int[][] a = m24662a(list);
        int length = a.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a2 = m24667a(length, list, a, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a2];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[a2];
        m24659a(list2, trackGroupArr, trackGroupInfoArr, m24658a(list, a, length, zArr, zArr2, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    /* renamed from: a */
    private static int[][] m24662a(List<AdaptationSet> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f18017b, i);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                Descriptor b = m24652b(list.get(i3).f18021f);
                if (b == null) {
                    i2++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i3;
                    iArr[i2] = iArr2;
                } else {
                    String[] split = b.f18047b.split(",");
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
    private static int m24667a(int i, List<AdaptationSet> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m24660a(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (m24651b(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static int m24658a(List<AdaptationSet> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr2) {
                arrayList.addAll(list.get(i5).f18019d);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i6 = 0; i6 < formatArr.length; i6++) {
                formatArr[i6] = ((Representation) arrayList.get(i6)).f18065d;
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
            trackGroupInfoArr[i3] = TrackGroupInfo.m24648a(aVar.f18018c, iArr2, i3, i7, i2);
            if (i7 != -1) {
                trackGroupArr[i7] = new TrackGroup(Format.m26360a(aVar.f18017b + ":emsg", MimeTypes.f20450ai, (String) null, -1, (DrmInitData) null));
                trackGroupInfoArr[i7] = TrackGroupInfo.m24647a(iArr2, i3);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(Format.m26374a(aVar.f18017b + ":cea608", MimeTypes.f20437W, 0, null));
                trackGroupInfoArr[i2] = TrackGroupInfo.m24646b(iArr2, i3);
            }
        }
        return i3;
    }

    /* renamed from: a */
    private static void m24659a(List<EventStream> list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(Format.m26360a(list.get(i3).m24586a(), MimeTypes.f20450ai, (String) null, -1, (DrmInitData) null));
            i2++;
            trackGroupInfoArr[i2] = TrackGroupInfo.m24649a(i3);
        }
    }

    /* renamed from: a */
    private ChunkSampleStream<DashChunkSource> m24664a(TrackGroupInfo trackGroupInfo, TrackSelection fVar, long j) {
        int i;
        Format[] formatArr;
        int[] iArr;
        int[] iArr2 = new int[2];
        Format[] formatArr2 = new Format[2];
        boolean z = trackGroupInfo.f18008f != -1;
        if (z) {
            formatArr2[0] = this.f17986g.m24795a(trackGroupInfo.f18008f).m24800a(0);
            iArr2[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = trackGroupInfo.f18009g != -1;
        if (z2) {
            formatArr2[i] = this.f17986g.m24795a(trackGroupInfo.f18009g).m24800a(0);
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
        PlayerEmsgHandler.C2686c a = (!this.f17996q.f18025d || !z) ? null : this.f17989j.m24468a();
        ChunkSampleStream<DashChunkSource> fVar2 = new ChunkSampleStream<>(trackGroupInfo.f18004b, iArr, formatArr, this.f17981b.mo24481a(this.f17984e, this.f17996q, this.f17997r, trackGroupInfo.f18003a, fVar, trackGroupInfo.f18004b, this.f17983d, z, z2, a), this, this.f17985f, j, this.f17982c, this.f17991l);
        synchronized (this) {
            this.f17990k.put(fVar2, a);
        }
        return fVar2;
    }

    /* renamed from: b */
    private static Descriptor m24652b(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f18046a)) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m24660a(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Representation> list2 = list.get(i).f18019d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f18068g.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m24651b(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Descriptor> list2 = list.get(i).f18020e;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i2).f18046a)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static ChunkSampleStream<DashChunkSource>[] m24668a(int i) {
        return new ChunkSampleStream[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackGroupInfo {

        /* renamed from: h */
        private static final int f18000h = 0;

        /* renamed from: i */
        private static final int f18001i = 1;

        /* renamed from: j */
        private static final int f18002j = 2;

        /* renamed from: a */
        public final int[] f18003a;

        /* renamed from: b */
        public final int f18004b;

        /* renamed from: c */
        public final int f18005c;

        /* renamed from: d */
        public final int f18006d;

        /* renamed from: e */
        public final int f18007e;

        /* renamed from: f */
        public final int f18008f;

        /* renamed from: g */
        public final int f18009g;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface TrackGroupCategory {
        }

        /* renamed from: a */
        public static TrackGroupInfo m24648a(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m24647a(int[] iArr, int i) {
            return new TrackGroupInfo(4, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static TrackGroupInfo m24646b(int[] iArr, int i) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static TrackGroupInfo m24649a(int i) {
            return new TrackGroupInfo(4, 2, null, -1, -1, -1, i);
        }

        private TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f18004b = i;
            this.f18003a = iArr;
            this.f18005c = i2;
            this.f18007e = i3;
            this.f18008f = i4;
            this.f18009g = i5;
            this.f18006d = i6;
        }
    }
}
