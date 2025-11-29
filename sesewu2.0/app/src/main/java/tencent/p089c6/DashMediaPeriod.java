package tencent.p089c6;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p057b6.ChunkSampleStream;
import tencent.p089c6.DashChunkSource;
import tencent.p089c6.PlayerEmsgHandler;
import tencent.p121d6.AdaptationSet;
import tencent.p121d6.DashManifest;
import tencent.p121d6.Descriptor;
import tencent.p121d6.EventStream;
import tencent.p121d6.Period;
import tencent.p121d6.Representation;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p679v4.SeekParameters;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.CompositeSequenceableLoader;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.EmptySampleStream;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleStream;
import tencent.p804z5.SequenceableLoader;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.c6.e */
/* loaded from: classes.dex */
public final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC7160a<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream.AbstractC1039b<DashChunkSource> {

    /* renamed from: w */
    public static final Pattern f6509w = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: x */
    public static final Pattern f6510x = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: a */
    public final int f6511a;

    /* renamed from: b */
    public final DashChunkSource.AbstractC1245a f6512b;

    /* renamed from: c */
    public final TransferListener f6513c;

    /* renamed from: d */
    public final DrmSessionManager f6514d;

    /* renamed from: e */
    public final LoadErrorHandlingPolicy f6515e;

    /* renamed from: f */
    public final long f6516f;

    /* renamed from: g */
    public final LoaderErrorThrower f6517g;

    /* renamed from: h */
    public final DefaultAllocator f6518h;

    /* renamed from: i */
    public final TrackGroupArray f6519i;

    /* renamed from: j */
    public final C1246a[] f6520j;

    /* renamed from: k */
    public final DefaultCompositeSequenceableLoaderFactory f6521k;

    /* renamed from: l */
    public final PlayerEmsgHandler f6522l;

    /* renamed from: n */
    public final MediaSourceEventListener.C7138a f6524n;

    /* renamed from: o */
    public final DrmSessionEventListener.C1030a f6525o;

    /* renamed from: p */
    public MediaPeriod.AbstractC7131a f6526p;

    /* renamed from: s */
    public SequenceableLoader f6529s;

    /* renamed from: t */
    public DashManifest f6530t;

    /* renamed from: u */
    public int f6531u;

    /* renamed from: v */
    public List<EventStream> f6532v;

    /* renamed from: q */
    public ChunkSampleStream<DashChunkSource>[] f6527q = new ChunkSampleStream[0];

    /* renamed from: r */
    public EventSampleStream[] f6528r = new EventSampleStream[0];

    /* renamed from: m */
    public final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.C1252c> f6523m = new IdentityHashMap<>();

    /* compiled from: DashMediaPeriod.java */
    /* renamed from: tencent.c6.e$a */
    /* loaded from: classes.dex */
    public static final class C1246a {

        /* renamed from: a */
        public final int[] f6533a;

        /* renamed from: b */
        public final int f6534b;

        /* renamed from: c */
        public final int f6535c;

        /* renamed from: d */
        public final int f6536d;

        /* renamed from: e */
        public final int f6537e;

        /* renamed from: f */
        public final int f6538f;

        /* renamed from: g */
        public final int f6539g;

        public C1246a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f6534b = i;
            this.f6533a = iArr;
            this.f6535c = i2;
            this.f6537e = i3;
            this.f6538f = i4;
            this.f6539g = i5;
            this.f6536d = i6;
        }
    }

    public DashMediaPeriod(int i, DashManifest bVar, int i2, DashChunkSource.AbstractC1245a aVar, TransferListener d0Var, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar2, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar3, long j, LoaderErrorThrower yVar, DefaultAllocator nVar, DefaultCompositeSequenceableLoaderFactory sVar, PlayerEmsgHandler.AbstractC1251b bVar2) {
        List<AdaptationSet> list;
        int i3;
        int i4;
        boolean z;
        Format[] y0VarArr;
        Descriptor a;
        DrmSessionManager xVar2 = xVar;
        this.f6511a = i;
        this.f6530t = bVar;
        this.f6531u = i2;
        this.f6512b = aVar;
        this.f6513c = d0Var;
        this.f6514d = xVar2;
        this.f6525o = aVar2;
        this.f6515e = wVar;
        this.f6524n = aVar3;
        this.f6516f = j;
        this.f6517g = yVar;
        this.f6518h = nVar;
        this.f6521k = sVar;
        this.f6522l = new PlayerEmsgHandler(bVar, bVar2, nVar);
        int i5 = 0;
        ChunkSampleStream<DashChunkSource>[] iVarArr = this.f6527q;
        Objects.requireNonNull(sVar);
        this.f6529s = new CompositeSequenceableLoader(iVarArr);
        Period fVar = bVar.f7332m.get(i2);
        List<EventStream> list2 = fVar.f7355d;
        this.f6532v = list2;
        List<AdaptationSet> list3 = fVar.f7354c;
        int size = list3.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            sparseIntArray.put(list3.get(i6).f7314a, i6);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            AdaptationSet aVar4 = list3.get(i7);
            Descriptor a2 = m9522a(aVar4.f7318e, "http://dashif.org/guidelines/trickmode");
            a2 = a2 == null ? m9522a(aVar4.f7319f, "http://dashif.org/guidelines/trickmode") : a2;
            int i8 = (a2 == null || (i8 = sparseIntArray.get(Integer.parseInt(a2.f7346b), -1)) == -1) ? i7 : i8;
            if (i8 == i7 && (a = m9522a(aVar4.f7319f, "urn:mpeg:dash:adaptation-set-switching:2016")) != null) {
                for (String str : C6958m0.m635R(a.f7346b, ",")) {
                    int i9 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i9 != -1) {
                        i8 = Math.min(i8, i9);
                    }
                }
            }
            if (i8 != i7) {
                List list4 = (List) sparseArray.get(i7);
                List list5 = (List) sparseArray.get(i8);
                list5.addAll(list4);
                sparseArray.put(i7, list5);
                arrayList.remove(list4);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            iArr[i10] = AnimatorSetCompat.m2311v0((Collection) arrayList.get(i10));
            Arrays.sort(iArr[i10]);
        }
        boolean[] zArr = new boolean[size2];
        Format[][] y0VarArr2 = new Format[size2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            int[] iArr2 = iArr[i11];
            int length = iArr2.length;
            int i13 = i5;
            while (true) {
                if (i13 >= length) {
                    z = false;
                    break;
                }
                List<Representation> list6 = list3.get(iArr2[i13]).f7316c;
                while (i5 < list6.size()) {
                    if (!list6.get(i5).f7368d.isEmpty()) {
                        z = true;
                        break;
                    }
                    i5++;
                }
                i13++;
                i5 = 0;
            }
            if (z) {
                zArr[i11] = true;
                i12++;
            }
            int[] iArr3 = iArr[i11];
            int length2 = iArr3.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length2) {
                    y0VarArr = new Format[0];
                    break;
                }
                int i15 = iArr3[i14];
                AdaptationSet aVar5 = list3.get(i15);
                List<Descriptor> list7 = list3.get(i15).f7317d;
                iArr3 = iArr3;
                for (int i16 = 0; i16 < list7.size(); i16++) {
                    Descriptor dVar = list7.get(i16);
                    length2 = length2;
                    list7 = list7;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f7345a)) {
                        Format.C5784b bVar3 = new Format.C5784b();
                        bVar3.f22234k = "application/cea-608";
                        int i17 = aVar5.f7314a;
                        StringBuilder sb = new StringBuilder(18);
                        sb.append(i17);
                        sb.append(":cea608");
                        bVar3.f22224a = sb.toString();
                        y0VarArr = m9520k(dVar, f6509w, bVar3.m2579a());
                        break;
                    } else if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f7345a)) {
                        Format.C5784b bVar4 = new Format.C5784b();
                        bVar4.f22234k = "application/cea-708";
                        int i18 = aVar5.f7314a;
                        StringBuilder sb2 = new StringBuilder(18);
                        sb2.append(i18);
                        sb2.append(":cea708");
                        bVar4.f22224a = sb2.toString();
                        y0VarArr = m9520k(dVar, f6510x, bVar4.m2579a());
                        break;
                    }
                }
                i14++;
            }
            y0VarArr2[i11] = y0VarArr;
            if (y0VarArr2[i11].length != 0) {
                i12++;
            }
            i11++;
            i5 = 0;
        }
        int size3 = list2.size() + i12 + size2;
        TrackGroup[] q0VarArr = new TrackGroup[size3];
        C1246a[] aVarArr = new C1246a[size3];
        int i19 = 0;
        int i20 = 0;
        while (i19 < size2) {
            int[] iArr4 = iArr[i19];
            ArrayList arrayList3 = new ArrayList();
            size2 = size2;
            for (int i21 : iArr4) {
                iArr = iArr;
                arrayList3.addAll(list3.get(i21).f7316c);
            }
            iArr = iArr;
            int size4 = arrayList3.size();
            Format[] y0VarArr3 = new Format[size4];
            for (int i22 = 0; i22 < size4; i22++) {
                size4 = size4;
                Format y0Var = ((Representation) arrayList3.get(i22)).f7365a;
                arrayList3 = arrayList3;
                y0VarArr3[i22] = y0Var.m2583b(xVar2.mo9748c(y0Var));
            }
            AdaptationSet aVar6 = list3.get(iArr4[0]);
            int i23 = i20 + 1;
            if (zArr[i19]) {
                i23++;
                list = list3;
                i3 = i23;
            } else {
                list = list3;
                i3 = -1;
            }
            if (y0VarArr2[i19].length != 0) {
                i4 = i23 + 1;
            } else {
                i4 = i23;
                i23 = -1;
            }
            q0VarArr[i20] = new TrackGroup(y0VarArr3);
            aVarArr[i20] = new C1246a(aVar6.f7315b, 0, iArr4, i20, i3, i23, -1);
            int i24 = -1;
            if (i3 != -1) {
                Format.C5784b bVar5 = new Format.C5784b();
                int i25 = aVar6.f7314a;
                StringBuilder sb3 = new StringBuilder(16);
                sb3.append(i25);
                sb3.append(":emsg");
                bVar5.f22224a = sb3.toString();
                bVar5.f22234k = "application/x-emsg";
                q0VarArr[i3] = new TrackGroup(bVar5.m2579a());
                aVarArr[i3] = new C1246a(5, 1, iArr4, i20, -1, -1, -1);
                i24 = -1;
            }
            if (i23 != i24) {
                q0VarArr[i23] = new TrackGroup(y0VarArr2[i19]);
                aVarArr[i23] = new C1246a(3, 1, iArr4, i20, -1, -1, -1);
            }
            i19++;
            xVar2 = xVar;
            i20 = i4;
            list3 = list;
        }
        for (int i26 = 0; i26 < list2.size(); i26++) {
            Format.C5784b bVar6 = new Format.C5784b();
            bVar6.f22224a = list2.get(i26).m9179a();
            bVar6.f22234k = "application/x-emsg";
            q0VarArr[i20] = new TrackGroup(bVar6.m2579a());
            i20++;
            aVarArr[i20] = new C1246a(5, 2, new int[0], -1, -1, -1, i26);
        }
        Pair create = Pair.create(new TrackGroupArray(q0VarArr), aVarArr);
        this.f6519i = (TrackGroupArray) create.first;
        this.f6520j = (C1246a[]) create.second;
    }

    /* renamed from: a */
    public static Descriptor m9522a(List<Descriptor> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if (str.equals(dVar.f7345a)) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static Format[] m9520k(Descriptor dVar, Pattern pattern, Format y0Var) {
        String str = dVar.f7346b;
        if (str == null) {
            return new Format[]{y0Var};
        }
        int i = C6958m0.f26345a;
        String[] split = str.split(";", -1);
        Format[] y0VarArr = new Format[split.length];
        for (int i2 = 0; i2 < split.length; i2++) {
            Matcher matcher = pattern.matcher(split[i2]);
            if (!matcher.matches()) {
                return new Format[]{y0Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            Format.C5784b a = y0Var.m2584a();
            String str2 = y0Var.f22194a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(parseInt);
            a.f22224a = sb.toString();
            a.f22222C = parseInt;
            a.f22226c = matcher.group(2);
            y0VarArr[i2] = a.m2579a();
        }
        return y0VarArr;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f6529s.mo219b();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        ChunkSampleStream<DashChunkSource>[] iVarArr;
        for (ChunkSampleStream<DashChunkSource> iVar : this.f6527q) {
            if (iVar.f5895a == 2) {
                return iVar.f5899e.mo8144c(j, w1Var);
            }
        }
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        return this.f6529s.mo217d();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        return this.f6529s.mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        return this.f6529s.mo215f(j);
    }

    /* renamed from: g */
    public final int m9521g(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f6520j[i2].f6537e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f6520j[i5].f6535c == 0) {
                return i4;
            }
        }
        return -1;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        this.f6529s.mo214h(j);
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(ChunkSampleStream<DashChunkSource> iVar) {
        this.f6526p.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        return -9223372036854775807L;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f6526p = aVar;
        aVar.mo213i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    public long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        TrackGroup q0Var;
        TrackGroup q0Var2;
        int i4;
        PlayerEmsgHandler.C1252c cVar;
        ExoTrackSelection[] gVarArr2 = gVarArr;
        int[] iArr3 = new int[gVarArr2.length];
        int i5 = 0;
        while (true) {
            i = -1;
            if (i5 >= gVarArr2.length) {
                break;
            }
            if (gVarArr2[i5] != null) {
                iArr3[i5] = this.f6519i.m236a(gVarArr2[i5].mo3084l());
            } else {
                iArr3[i5] = -1;
            }
            i5++;
        }
        for (int i6 = 0; i6 < gVarArr2.length; i6++) {
            if (gVarArr2[i6] == null || !zArr[i6]) {
                if (l0VarArr[i6] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) l0VarArr[i6]).m9728B(this);
                } else if (l0VarArr[i6] instanceof ChunkSampleStream.C1038a) {
                    ((ChunkSampleStream.C1038a) l0VarArr[i6]).m9718c();
                }
                l0VarArr[i6] = null;
            }
        }
        int i7 = 0;
        while (true) {
            z = true;
            boolean z2 = true;
            if (i7 >= gVarArr2.length) {
                break;
            }
            if ((l0VarArr[i7] instanceof EmptySampleStream) || (l0VarArr[i7] instanceof ChunkSampleStream.C1038a)) {
                int g = m9521g(i7, iArr3);
                if (g == -1) {
                    z2 = l0VarArr[i7] instanceof EmptySampleStream;
                } else if (!(l0VarArr[i7] instanceof ChunkSampleStream.C1038a) || ((ChunkSampleStream.C1038a) l0VarArr[i7]).f5918a != l0VarArr[g]) {
                    z2 = false;
                }
                if (!z2) {
                    if (l0VarArr[i7] instanceof ChunkSampleStream.C1038a) {
                        ((ChunkSampleStream.C1038a) l0VarArr[i7]).m9718c();
                    }
                    l0VarArr[i7] = null;
                }
            }
            i7++;
        }
        SampleStream[] l0VarArr2 = l0VarArr;
        int i8 = 0;
        while (i8 < gVarArr2.length) {
            ExoTrackSelection gVar = gVarArr2[i8];
            if (gVar == null) {
                i2 = i8;
                iArr2 = iArr3;
            } else if (l0VarArr2[i8] == null) {
                zArr2[i8] = z;
                C1246a aVar = this.f6520j[iArr3[i8]];
                int i9 = aVar.f6535c;
                if (i9 == 0) {
                    int i10 = aVar.f6538f;
                    boolean z3 = i10 != i ? z : false;
                    if (z3) {
                        q0Var = this.f6519i.f27211b[i10];
                        i3 = z;
                    } else {
                        i3 = 0;
                        q0Var = null;
                    }
                    int i11 = aVar.f6539g;
                    boolean z4 = i11 != i ? z : false;
                    if (z4) {
                        q0Var2 = this.f6519i.f27211b[i11];
                        i3 += q0Var2.f27205a;
                    } else {
                        q0Var2 = null;
                    }
                    Format[] y0VarArr = new Format[i3];
                    int[] iArr4 = new int[i3];
                    if (z3) {
                        y0VarArr[0] = q0Var.f27206b[0];
                        iArr4[0] = 5;
                        int i12 = z ? 1 : 0;
                        Object[] objArr = z ? 1 : 0;
                        Object[] objArr2 = z ? 1 : 0;
                        i4 = i12;
                    } else {
                        i4 = 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (z4) {
                        for (int i13 = 0; i13 < q0Var2.f27205a; i13++) {
                            y0VarArr[i4] = q0Var2.f27206b[i13];
                            iArr4[i4] = 3;
                            arrayList.add(y0VarArr[i4]);
                            int i14 = z ? 1 : 0;
                            int i15 = z ? 1 : 0;
                            int i16 = z ? 1 : 0;
                            i4 += i14;
                        }
                    }
                    if (!this.f6530t.f7323d || !z3) {
                        cVar = null;
                    } else {
                        PlayerEmsgHandler jVar = this.f6522l;
                        cVar = new PlayerEmsgHandler.C1252c(jVar.f6572a);
                    }
                    i2 = i8;
                    iArr2 = iArr3;
                    PlayerEmsgHandler.C1252c cVar2 = cVar;
                    ChunkSampleStream<DashChunkSource> iVar = new ChunkSampleStream<>(aVar.f6534b, iArr4, y0VarArr, this.f6512b.mo9514a(this.f6517g, this.f6530t, this.f6531u, aVar.f6533a, gVar, aVar.f6534b, this.f6516f, z3, arrayList, cVar, this.f6513c), this, this.f6518h, j, this.f6514d, this.f6525o, this.f6515e, this.f6524n);
                    synchronized (this) {
                        this.f6523m.put(iVar, cVar2);
                    }
                    l0VarArr[i2] = iVar;
                    l0VarArr2 = l0VarArr;
                } else {
                    i2 = i8;
                    iArr2 = iArr3;
                    if (i9 == 2) {
                        l0VarArr2[i2] = new EventSampleStream(this.f6532v.get(aVar.f6536d), gVar.mo3084l().f27206b[0], this.f6530t.f7323d);
                    }
                }
            } else {
                i2 = i8;
                iArr2 = iArr3;
                if (l0VarArr2[i2] instanceof ChunkSampleStream) {
                    ((DashChunkSource) ((ChunkSampleStream) l0VarArr2[i2]).f5899e).mo9519b(gVar);
                }
            }
            i8 = i2 + 1;
            gVarArr2 = gVarArr;
            iArr3 = iArr2;
            z = true;
            i = -1;
        }
        int[] iArr5 = iArr3;
        int i17 = 0;
        while (i17 < gVarArr.length) {
            if (l0VarArr2[i17] != null || gVarArr[i17] == null) {
                iArr = iArr5;
            } else {
                C1246a aVar2 = this.f6520j[iArr5[i17]];
                if (aVar2.f6535c == 1) {
                    iArr = iArr5;
                    int g2 = m9521g(i17, iArr);
                    if (g2 == -1) {
                        l0VarArr2[i17] = new EmptySampleStream();
                    } else {
                        ChunkSampleStream iVar2 = (ChunkSampleStream) l0VarArr2[g2];
                        int i18 = aVar2.f6534b;
                        for (int i19 = 0; i19 < iVar2.f5908n.length; i19++) {
                            if (iVar2.f5896b[i19] == i18) {
                                C5817h0.m2426r(!iVar2.f5898d[i19]);
                                iVar2.f5898d[i19] = true;
                                iVar2.f5908n[i19].m302G(j, true);
                                l0VarArr2[i17] = new ChunkSampleStream.C1038a(iVar2, iVar2.f5908n[i19], i19);
                            }
                        }
                        throw new IllegalStateException();
                    }
                    i17++;
                    iArr5 = iArr;
                } else {
                    iArr = iArr5;
                }
            }
            i17++;
            iArr5 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (SampleStream l0Var : l0VarArr2) {
            if (l0Var instanceof ChunkSampleStream) {
                arrayList2.add((ChunkSampleStream) l0Var);
            } else if (l0Var instanceof EventSampleStream) {
                arrayList3.add((EventSampleStream) l0Var);
            }
        }
        ChunkSampleStream<DashChunkSource>[] iVarArr = new ChunkSampleStream[arrayList2.size()];
        this.f6527q = iVarArr;
        arrayList2.toArray(iVarArr);
        EventSampleStream[] iVarArr2 = new EventSampleStream[arrayList3.size()];
        this.f6528r = iVarArr2;
        arrayList3.toArray(iVarArr2);
        DefaultCompositeSequenceableLoaderFactory sVar = this.f6521k;
        ChunkSampleStream<DashChunkSource>[] iVarArr3 = this.f6527q;
        Objects.requireNonNull(sVar);
        this.f6529s = new CompositeSequenceableLoader(iVarArr3);
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        return this.f6519i;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        this.f6517g.mo1843a();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> iVar : this.f6527q) {
            iVar.m9725t(j, z);
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        for (ChunkSampleStream<DashChunkSource> iVar : this.f6527q) {
            iVar.m9726D(j);
        }
        for (EventSampleStream iVar2 : this.f6528r) {
            iVar2.m9506b(j);
        }
        return j;
    }
}
