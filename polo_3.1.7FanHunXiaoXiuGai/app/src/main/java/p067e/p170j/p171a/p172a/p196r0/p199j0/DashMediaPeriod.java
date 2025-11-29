package p067e.p170j.p171a.p172a.p196r0.p199j0;

import android.support.annotation.Nullable;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.EmptySampleStream;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSampleStream;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DashChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.PlayerEmsgHandler;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.AdaptationSet;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifest;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Descriptor;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.EventStream;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Period;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;

/* renamed from: e.j.a.a.r0.j0.d */
/* loaded from: classes.dex */
public final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC4494a<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream.AbstractC4504b<DashChunkSource> {

    /* renamed from: b */
    public final int f15058b;

    /* renamed from: c */
    public final DashChunkSource.AbstractC4509a f15059c;
    @Nullable

    /* renamed from: d */
    public final AbstractC4617a0 f15060d;

    /* renamed from: e */
    public final LoadErrorHandlingPolicy f15061e;

    /* renamed from: f */
    public final long f15062f;

    /* renamed from: g */
    public final LoaderErrorThrower f15063g;

    /* renamed from: h */
    public final Allocator f15064h;

    /* renamed from: i */
    public final TrackGroupArray f15065i;

    /* renamed from: j */
    public final C4510a[] f15066j;

    /* renamed from: k */
    public final CompositeSequenceableLoaderFactory f15067k;

    /* renamed from: l */
    public final PlayerEmsgHandler f15068l;

    /* renamed from: n */
    public final MediaSourceEventListener.C4483a f15070n;
    @Nullable

    /* renamed from: o */
    public MediaPeriod.AbstractC4573a f15071o;

    /* renamed from: r */
    public SequenceableLoader f15074r;

    /* renamed from: s */
    public DashManifest f15075s;

    /* renamed from: t */
    public int f15076t;

    /* renamed from: u */
    public List<EventStream> f15077u;

    /* renamed from: v */
    public boolean f15078v;

    /* renamed from: p */
    public ChunkSampleStream<DashChunkSource>[] f15072p = m7525a(0);

    /* renamed from: q */
    public EventSampleStream[] f15073q = new EventSampleStream[0];

    /* renamed from: m */
    public final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.C4526c> f15069m = new IdentityHashMap<>();

    /* compiled from: DashMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.j0.d$a */
    /* loaded from: classes.dex */
    public static final class C4510a {

        /* renamed from: a */
        public final int[] f15079a;

        /* renamed from: b */
        public final int f15080b;

        /* renamed from: c */
        public final int f15081c;

        /* renamed from: d */
        public final int f15082d;

        /* renamed from: e */
        public final int f15083e;

        /* renamed from: f */
        public final int f15084f;

        /* renamed from: g */
        public final int f15085g;

        public C4510a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f15080b = i;
            this.f15079a = iArr;
            this.f15081c = i2;
            this.f15083e = i3;
            this.f15084f = i4;
            this.f15085g = i5;
            this.f15082d = i6;
        }

        /* renamed from: a */
        public static C4510a m7506a(int i, int[] iArr, int i2, int i3, int i4) {
            return new C4510a(i, 0, iArr, i2, i3, i4, -1);
        }

        /* renamed from: b */
        public static C4510a m7504b(int[] iArr, int i) {
            return new C4510a(4, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static C4510a m7505a(int[] iArr, int i) {
            return new C4510a(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: a */
        public static C4510a m7507a(int i) {
            return new C4510a(4, 2, null, -1, -1, -1, i);
        }
    }

    public DashMediaPeriod(int i, DashManifest bVar, int i2, DashChunkSource.AbstractC4509a aVar, @Nullable AbstractC4617a0 a0Var, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar2, long j, LoaderErrorThrower wVar, Allocator dVar, CompositeSequenceableLoaderFactory rVar, PlayerEmsgHandler.AbstractC4525b bVar2) {
        this.f15058b = i;
        this.f15075s = bVar;
        this.f15076t = i2;
        this.f15059c = aVar;
        this.f15060d = a0Var;
        this.f15061e = vVar;
        this.f15070n = aVar2;
        this.f15062f = j;
        this.f15063g = wVar;
        this.f15064h = dVar;
        this.f15067k = rVar;
        this.f15068l = new PlayerEmsgHandler(bVar, bVar2, dVar);
        this.f15074r = rVar.mo7101a(this.f15072p);
        Period a = bVar.m7416a(i2);
        this.f15077u = a.f15230d;
        Pair<TrackGroupArray, C4510a[]> a2 = m7518a(a.f15229c, this.f15077u);
        this.f15065i = (TrackGroupArray) a2.first;
        this.f15066j = (C4510a[]) a2.second;
        aVar2.m7676a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        return this.f15074r.mo7022b(j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: c */
    public void mo7021c() throws IOException {
        this.f15063g.mo6412a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: d */
    public long mo7019d() {
        if (this.f15078v) {
            return -9223372036854775807L;
        }
        this.f15070n.m7647c();
        this.f15078v = true;
        return -9223372036854775807L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: e */
    public TrackGroupArray mo7018e() {
        return this.f15065i;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        return this.f15074r.mo7017f();
    }

    /* renamed from: a */
    public void m7520a(DashManifest bVar, int i) {
        EventSampleStream[] iVarArr;
        this.f15075s = bVar;
        this.f15076t = i;
        this.f15068l.m7440a(bVar);
        ChunkSampleStream<DashChunkSource>[] gVarArr = this.f15072p;
        if (gVarArr != null) {
            for (ChunkSampleStream<DashChunkSource> gVar : gVarArr) {
                gVar.m7536h().mo7467a(bVar, i);
            }
            this.f15071o.mo7111a((MediaPeriod.AbstractC4573a) this);
        }
        this.f15077u = bVar.m7416a(i).f15230d;
        for (EventSampleStream iVar : this.f15073q) {
            Iterator<EventStream> it = this.f15077u.iterator();
            while (true) {
                if (it.hasNext()) {
                    EventStream next = it.next();
                    if (next.m7358a().equals(iVar.m7447b())) {
                        boolean z = true;
                        int a = bVar.m7417a() - 1;
                        if (!bVar.f15198d || i != a) {
                            z = false;
                        }
                        iVar.m7448a(next, z);
                    }
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        return this.f15074r.mo7023b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
        this.f15074r.mo7020c(j);
    }

    /* renamed from: b */
    public void mo7111a(ChunkSampleStream<DashChunkSource> gVar) {
        this.f15071o.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    /* renamed from: b */
    public static int[][] m7509b(List<AdaptationSet> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f15190a, i);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                Descriptor a = m7519a(list.get(i3).f15194e);
                if (a == null) {
                    i2++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i3;
                    iArr[i2] = iArr2;
                } else {
                    String[] split = a.f15220b.split(",");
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
    public void m7526a() {
        this.f15068l.m7432d();
        for (ChunkSampleStream<DashChunkSource> gVar : this.f15072p) {
            gVar.m7545a(this);
        }
        this.f15071o = null;
        this.f15070n.m7654b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSampleStream.AbstractC4504b
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo7522a(ChunkSampleStream<DashChunkSource> gVar) {
        PlayerEmsgHandler.C4526c remove = this.f15069m.remove(gVar);
        if (remove != null) {
            remove.m7418c();
        }
    }

    /* renamed from: b */
    public static boolean m7508b(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Representation> list2 = list.get(i).f15192c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f15243d.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7025a(MediaPeriod.AbstractC4573a aVar, long j) {
        this.f15071o = aVar;
        aVar.mo7016a((MediaPeriod) this);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j) {
        int[] a = m7514a(fVarArr);
        m7511a(fVarArr, zArr, d0VarArr);
        m7513a(fVarArr, d0VarArr, a);
        m7512a(fVarArr, d0VarArr, zArr2, j, a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream d0Var : d0VarArr) {
            if (d0Var instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) d0Var);
            } else if (d0Var instanceof EventSampleStream) {
                arrayList2.add((EventSampleStream) d0Var);
            }
        }
        this.f15072p = m7525a(arrayList.size());
        arrayList.toArray(this.f15072p);
        this.f15073q = new EventSampleStream[arrayList2.size()];
        arrayList2.toArray(this.f15073q);
        this.f15074r = this.f15067k.mo7101a(this.f15072p);
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7026a(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> gVar : this.f15072p) {
            gVar.m7550a(j, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7028a(long j) {
        for (ChunkSampleStream<DashChunkSource> gVar : this.f15072p) {
            gVar.m7553a(j);
        }
        for (EventSampleStream iVar : this.f15073q) {
            iVar.m7449a(j);
        }
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7027a(long j, SeekParameters e0Var) {
        ChunkSampleStream<DashChunkSource>[] gVarArr;
        for (ChunkSampleStream<DashChunkSource> gVar : this.f15072p) {
            if (gVar.f15006b == 2) {
                return gVar.m7551a(j, e0Var);
            }
        }
        return j;
    }

    /* renamed from: a */
    public final int[] m7514a(AbstractC4604f[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] != null) {
                iArr[i] = this.f15065i.m19092a(fVarArr[i].mo6654a());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    public final void m7511a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] == null || !zArr[i]) {
                if (d0VarArr[i] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) d0VarArr[i]).m7545a(this);
                } else if (d0VarArr[i] instanceof ChunkSampleStream.C4503a) {
                    ((ChunkSampleStream.C4503a) d0VarArr[i]).m7530c();
                }
                d0VarArr[i] = null;
            }
        }
    }

    /* renamed from: a */
    public final void m7513a(AbstractC4604f[] fVarArr, SampleStream[] d0VarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < fVarArr.length; i++) {
            if ((d0VarArr[i] instanceof EmptySampleStream) || (d0VarArr[i] instanceof ChunkSampleStream.C4503a)) {
                int a = m7523a(i, iArr);
                if (a == -1) {
                    z = d0VarArr[i] instanceof EmptySampleStream;
                } else {
                    z = (d0VarArr[i] instanceof ChunkSampleStream.C4503a) && ((ChunkSampleStream.C4503a) d0VarArr[i]).f15028b == d0VarArr[a];
                }
                if (!z) {
                    if (d0VarArr[i] instanceof ChunkSampleStream.C4503a) {
                        ((ChunkSampleStream.C4503a) d0VarArr[i]).m7530c();
                    }
                    d0VarArr[i] = null;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m7512a(AbstractC4604f[] fVarArr, SampleStream[] d0VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (d0VarArr[i] == null && fVarArr[i] != null) {
                zArr[i] = true;
                C4510a aVar = this.f15066j[iArr[i]];
                int i2 = aVar.f15081c;
                if (i2 == 0) {
                    d0VarArr[i] = m7521a(aVar, fVarArr[i], j);
                } else if (i2 == 2) {
                    d0VarArr[i] = new EventSampleStream(this.f15077u.get(aVar.f15082d), fVarArr[i].mo6654a().m19095a(0), this.f15075s.f15198d);
                }
            }
        }
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (d0VarArr[i3] == null && fVarArr[i3] != null) {
                C4510a aVar2 = this.f15066j[iArr[i3]];
                if (aVar2.f15081c == 1) {
                    int a = m7523a(i3, iArr);
                    if (a == -1) {
                        d0VarArr[i3] = new EmptySampleStream();
                    } else {
                        d0VarArr[i3] = ((ChunkSampleStream) d0VarArr[a]).m7552a(j, aVar2.f15080b);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final int m7523a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f15066j[i2].f15083e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f15066j[i5].f15081c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static Pair<TrackGroupArray, C4510a[]> m7518a(List<AdaptationSet> list, List<EventStream> list2) {
        int[][] b = m7509b(list);
        int length = b.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a = m7524a(length, list, b, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a];
        C4510a[] aVarArr = new C4510a[a];
        m7516a(list2, trackGroupArr, aVarArr, m7515a(list, b, length, zArr, zArr2, trackGroupArr, aVarArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), aVarArr);
    }

    /* renamed from: a */
    public static int m7524a(int i, List<AdaptationSet> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m7508b(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (m7517a(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static int m7515a(List<AdaptationSet> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, C4510a[] aVarArr) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr2) {
                arrayList.addAll(list.get(i5).f15192c);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i6 = 0; i6 < formatArr.length; i6++) {
                formatArr[i6] = ((Representation) arrayList.get(i6)).f15240a;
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
            aVarArr[i3] = C4510a.m7506a(aVar.f15191b, iArr2, i3, i7, i2);
            if (i7 != -1) {
                trackGroupArr[i7] = new TrackGroup(Format.m19257a(aVar.f15190a + ":emsg", "application/x-emsg", (String) null, -1, (DrmInitData) null));
                aVarArr[i7] = C4510a.m7504b(iArr2, i3);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(Format.m19268a(aVar.f15190a + ":cea608", "application/cea-608", 0, null));
                aVarArr[i2] = C4510a.m7505a(iArr2, i3);
            }
        }
        return i3;
    }

    /* renamed from: a */
    public static void m7516a(List<EventStream> list, TrackGroup[] trackGroupArr, C4510a[] aVarArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(Format.m19257a(list.get(i3).m7358a(), "application/x-emsg", (String) null, -1, (DrmInitData) null));
            i2++;
            aVarArr[i2] = C4510a.m7507a(i3);
        }
    }

    /* renamed from: a */
    public final ChunkSampleStream<DashChunkSource> m7521a(C4510a aVar, AbstractC4604f fVar, long j) {
        int i;
        int[] iArr = new int[2];
        Format[] formatArr = new Format[2];
        boolean z = aVar.f15084f != -1;
        if (z) {
            formatArr[0] = this.f15065i.m19093a(aVar.f15084f).m19095a(0);
            iArr[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = aVar.f15085g != -1;
        if (z2) {
            formatArr[i] = this.f15065i.m19093a(aVar.f15085g).m19095a(0);
            i++;
            iArr[i] = 3;
        }
        if (i < iArr.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr, i);
            iArr = Arrays.copyOf(iArr, i);
        }
        PlayerEmsgHandler.C4526c b = (!this.f15075s.f15198d || !z) ? null : this.f15068l.m7438b();
        ChunkSampleStream<DashChunkSource> gVar = new ChunkSampleStream<>(aVar.f15080b, iArr, formatArr, this.f15059c.mo7464a(this.f15063g, this.f15075s, this.f15076t, aVar.f15079a, fVar, aVar.f15080b, this.f15062f, z, z2, b, this.f15060d), this, this.f15064h, j, this.f15061e, this.f15070n);
        synchronized (this) {
            this.f15069m.put(gVar, b);
        }
        return gVar;
    }

    /* renamed from: a */
    public static Descriptor m7519a(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f15219a)) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m7517a(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List<Descriptor> list2 = list.get(i).f15193d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i2).f15219a)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static ChunkSampleStream<DashChunkSource>[] m7525a(int i) {
        return new ChunkSampleStream[i];
    }
}
