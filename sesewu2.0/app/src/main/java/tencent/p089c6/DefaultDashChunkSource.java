package tencent.p089c6;

import com.google.android.exoplayer2.source.dash.DashMediaSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tencent.p057b6.BaseMediaChunkIterator;
import tencent.p057b6.BundledChunkExtractor;
import tencent.p057b6.C1034a;
import tencent.p057b6.Chunk;
import tencent.p057b6.ChunkExtractor;
import tencent.p057b6.ChunkHolder;
import tencent.p057b6.ContainerMediaChunk;
import tencent.p057b6.InitializationChunk;
import tencent.p057b6.MediaChunk;
import tencent.p057b6.MediaChunkIterator;
import tencent.p057b6.SingleSampleMediaChunk;
import tencent.p089c6.DashChunkSource;
import tencent.p089c6.PlayerEmsgHandler;
import tencent.p120d5.ChunkIndex;
import tencent.p120d5.Extractor;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p121d6.AdaptationSet;
import tencent.p121d6.DashManifest;
import tencent.p121d6.RangedUri;
import tencent.p121d6.Representation;
import tencent.p277i5.MatroskaExtractor;
import tencent.p339k5.FragmentedMp4Extractor;
import tencent.p401m5.RawCcExtractor;
import tencent.p650u6.ExoTrackSelection;
import tencent.p676v1.C5708a;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p804z5.BehindLiveWindowException;

/* renamed from: tencent.c6.h */
/* loaded from: classes.dex */
public class DefaultDashChunkSource implements DashChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f6542a;

    /* renamed from: b */
    public final int[] f6543b;

    /* renamed from: c */
    public final int f6544c;

    /* renamed from: d */
    public final AbstractC6127k f6545d;

    /* renamed from: e */
    public final long f6546e;

    /* renamed from: f */
    public final int f6547f;

    /* renamed from: g */
    public final PlayerEmsgHandler.C1252c f6548g;

    /* renamed from: h */
    public final C1248b[] f6549h;

    /* renamed from: i */
    public ExoTrackSelection f6550i;

    /* renamed from: j */
    public DashManifest f6551j;

    /* renamed from: k */
    public int f6552k;

    /* renamed from: l */
    public IOException f6553l;

    /* renamed from: m */
    public boolean f6554m;

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: tencent.c6.h$a */
    /* loaded from: classes.dex */
    public static final class C1247a implements DashChunkSource.AbstractC1245a {

        /* renamed from: a */
        public final AbstractC6127k.AbstractC6128a f6555a;

        /* renamed from: c */
        public final ChunkExtractor.AbstractC1036a f6557c = C1034a.f5857a;

        /* renamed from: b */
        public final int f6556b = 1;

        public C1247a(AbstractC6127k.AbstractC6128a aVar) {
            PositionHolder qVar = BundledChunkExtractor.f5867j;
            this.f6555a = aVar;
        }

        @Override // tencent.p089c6.DashChunkSource.AbstractC1245a
        /* renamed from: a */
        public DashChunkSource mo9514a(LoaderErrorThrower yVar, DashManifest bVar, int i, int[] iArr, ExoTrackSelection gVar, int i2, long j, boolean z, List<Format> list, PlayerEmsgHandler.C1252c cVar, TransferListener d0Var) {
            AbstractC6127k createDataSource = this.f6555a.createDataSource();
            if (d0Var != null) {
                createDataSource.mo223m(d0Var);
            }
            return new DefaultDashChunkSource(yVar, bVar, i, iArr, gVar, i2, createDataSource, j, this.f6556b, z, list, cVar);
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: tencent.c6.h$b */
    /* loaded from: classes.dex */
    public static final class C1248b {

        /* renamed from: a */
        public final ChunkExtractor f6558a;

        /* renamed from: b */
        public final Representation f6559b;

        /* renamed from: c */
        public final DashSegmentIndex f6560c;

        /* renamed from: d */
        public final long f6561d;

        /* renamed from: e */
        public final long f6562e;

        public C1248b(long j, Representation iVar, ChunkExtractor gVar, long j2, DashSegmentIndex fVar) {
            this.f6561d = j;
            this.f6559b = iVar;
            this.f6562e = j2;
            this.f6558a = gVar;
            this.f6560c = fVar;
        }

        /* renamed from: a */
        public C1248b m9513a(long j, Representation iVar) {
            long j2;
            long a;
            DashSegmentIndex l = this.f6559b.mo9176l();
            DashSegmentIndex l2 = iVar.mo9176l();
            if (l == null) {
                return new C1248b(j, iVar, this.f6558a, this.f6562e, l);
            }
            if (!l.mo9159g()) {
                return new C1248b(j, iVar, this.f6558a, this.f6562e, l2);
            }
            long i = l.mo9157i(j);
            if (i == 0) {
                return new C1248b(j, iVar, this.f6558a, this.f6562e, l2);
            }
            long h = l.mo9158h();
            long b = l.mo9164b(h);
            long j3 = (i + h) - 1;
            long c = l.mo9163c(j3, j) + l.mo9164b(j3);
            long h2 = l2.mo9158h();
            long b2 = l2.mo9164b(h2);
            long j4 = this.f6562e;
            int i2 = (c > b2 ? 1 : (c == b2 ? 0 : -1));
            if (i2 == 0) {
                a = j3 + 1;
            } else if (i2 < 0) {
                throw new BehindLiveWindowException();
            } else if (b2 < b) {
                j2 = j4 - (l2.mo9165a(b, j) - h);
                return new C1248b(j, iVar, this.f6558a, j2, l2);
            } else {
                a = l.mo9165a(b2, j);
            }
            j2 = (a - h2) + j4;
            return new C1248b(j, iVar, this.f6558a, j2, l2);
        }

        /* renamed from: b */
        public long m9512b(long j) {
            return this.f6560c.mo9162d(this.f6561d, j) + this.f6562e;
        }

        /* renamed from: c */
        public long m9511c(long j) {
            return (this.f6560c.mo9156j(this.f6561d, j) + (this.f6560c.mo9162d(this.f6561d, j) + this.f6562e)) - 1;
        }

        /* renamed from: d */
        public long m9510d() {
            return this.f6560c.mo9157i(this.f6561d);
        }

        /* renamed from: e */
        public long m9509e(long j) {
            return this.f6560c.mo9163c(j - this.f6562e, this.f6561d) + this.f6560c.mo9164b(j - this.f6562e);
        }

        /* renamed from: f */
        public long m9508f(long j) {
            return this.f6560c.mo9164b(j - this.f6562e);
        }

        /* renamed from: g */
        public boolean m9507g(long j, long j2) {
            return this.f6560c.mo9159g() || j2 == -9223372036854775807L || m9509e(j) <= j2;
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: tencent.c6.h$c */
    /* loaded from: classes.dex */
    public static final class C1249c extends BaseMediaChunkIterator {

        /* renamed from: e */
        public final C1248b f6563e;

        public C1249c(C1248b bVar, long j, long j2, long j3) {
            super(j, j2);
            this.f6563e = bVar;
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: a */
        public long mo8138a() {
            m9735c();
            return this.f6563e.m9509e(this.f5864d);
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: b */
        public long mo8137b() {
            m9735c();
            return this.f6563e.m9508f(this.f5864d);
        }
    }

    public DefaultDashChunkSource(LoaderErrorThrower yVar, DashManifest bVar, int i, int[] iArr, ExoTrackSelection gVar, int i2, AbstractC6127k kVar, long j, int i3, boolean z, List list, PlayerEmsgHandler.C1252c cVar) {
        BundledChunkExtractor eVar;
        Extractor gVar2;
        this.f6542a = yVar;
        this.f6551j = bVar;
        this.f6543b = iArr;
        this.f6550i = gVar;
        this.f6544c = i2;
        this.f6545d = kVar;
        this.f6552k = i;
        this.f6546e = j;
        this.f6547f = i3;
        this.f6548g = cVar;
        long b = C.m2788b(bVar.m9205d(i));
        ArrayList<Representation> l = m9516l();
        this.f6549h = new C1248b[gVar.length()];
        int i4 = 0;
        while (i4 < this.f6549h.length) {
            Representation iVar = l.get(gVar.mo3086g(i4));
            C1248b[] bVarArr = this.f6549h;
            PositionHolder qVar = BundledChunkExtractor.f5867j;
            Format y0Var = iVar.f7365a;
            String str = y0Var.f22204k;
            if (!MimeTypes.m566l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    gVar2 = new MatroskaExtractor(1);
                } else {
                    gVar2 = new FragmentedMp4Extractor(z ? 4 : 0, null, null, list, cVar);
                }
            } else if ("application/x-rawcc".equals(str)) {
                gVar2 = new RawCcExtractor(y0Var);
            } else {
                eVar = null;
                int i5 = i4;
                l = l;
                bVarArr[i5] = new C1248b(b, iVar, eVar, 0L, iVar.mo9176l());
                i4 = i5 + 1;
            }
            eVar = new BundledChunkExtractor(gVar2, i2, y0Var);
            int i52 = i4;
            l = l;
            bVarArr[i52] = new C1248b(b, iVar, eVar, 0L, iVar.mo9176l());
            i4 = i52 + 1;
        }
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: a */
    public void mo8145a() {
        IOException iOException = this.f6553l;
        if (iOException == null) {
            this.f6542a.mo1843a();
            return;
        }
        throw iOException;
    }

    @Override // tencent.p089c6.DashChunkSource
    /* renamed from: b */
    public void mo9519b(ExoTrackSelection gVar) {
        this.f6550i = gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        if (r3 < (r14 - 1)) goto L13;
     */
    @Override // tencent.p057b6.ChunkSource
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo8144c(long r17, tencent.p679v4.SeekParameters r19) {
        /*
            r16 = this;
            r1 = r17
            r7 = r16
            tencent.c6.h$b[] r0 = r7.f6549h
            int r3 = r0.length
            r4 = 0
        L8:
            if (r4 >= r3) goto L54
            r5 = r0[r4]
            tencent.c6.f r6 = r5.f6560c
            if (r6 == 0) goto L51
            long r3 = r5.f6561d
            long r3 = r6.mo9165a(r1, r3)
            long r8 = r5.f6562e
            long r3 = r3 + r8
            long r8 = r5.m9508f(r3)
            long r10 = r5.m9510d()
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 >= 0) goto L46
            r12 = -1
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 == 0) goto L3d
            tencent.c6.f r0 = r5.f6560c
            long r14 = r0.mo9158h()
            long r12 = r5.f6562e
            long r14 = r14 + r12
            long r14 = r14 + r10
            r10 = 1
            long r14 = r14 - r10
            int r0 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r0 >= 0) goto L46
            goto L3f
        L3d:
            r10 = 1
        L3f:
            long r3 = r3 + r10
            long r3 = r5.m9508f(r3)
            r5 = r3
            goto L47
        L46:
            r5 = r8
        L47:
            r0 = r19
            r1 = r17
            r3 = r8
            long r0 = r0.m2646a(r1, r3, r5)
            return r0
        L51:
            int r4 = r4 + 1
            goto L8
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p089c6.DefaultDashChunkSource.mo8144c(long, tencent.v4.w1):long");
    }

    @Override // tencent.p089c6.DashChunkSource
    /* renamed from: d */
    public void mo9518d(DashManifest bVar, int i) {
        try {
            this.f6551j = bVar;
            this.f6552k = i;
            long e = bVar.m9204e(i);
            ArrayList<Representation> l = m9516l();
            for (int i2 = 0; i2 < this.f6549h.length; i2++) {
                C1248b[] bVarArr = this.f6549h;
                bVarArr[i2] = bVarArr[i2].m9513a(e, l.get(this.f6550i.mo3086g(i2)));
            }
        } catch (BehindLiveWindowException e2) {
            this.f6553l = e2;
        }
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: e */
    public boolean mo8143e(long j, Chunk fVar, List<? extends MediaChunk> list) {
        if (this.f6553l != null) {
            return false;
        }
        return this.f6550i.m3104b(j, fVar, list);
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: f */
    public int mo8142f(long j, List<? extends MediaChunk> list) {
        if (this.f6553l != null || this.f6550i.length() < 2) {
            return list.size();
        }
        return this.f6550i.mo3100h(j, list);
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: g */
    public void mo8141g(Chunk fVar) {
        if (fVar instanceof InitializationChunk) {
            int i = this.f6550i.mo3085i(((InitializationChunk) fVar).f5887d);
            C1248b[] bVarArr = this.f6549h;
            C1248b bVar = bVarArr[i];
            if (bVar.f6560c == null) {
                ChunkExtractor gVar = bVar.f6558a;
                SeekMap rVar = ((BundledChunkExtractor) gVar).f5875h;
                ChunkIndex bVar2 = rVar instanceof ChunkIndex ? (ChunkIndex) rVar : null;
                if (bVar2 != null) {
                    Representation iVar = bVar.f6559b;
                    bVarArr[i] = new C1248b(bVar.f6561d, iVar, gVar, bVar.f6562e, new DashWrappingSegmentIndex(bVar2, iVar.f7367c));
                }
            }
        }
        PlayerEmsgHandler.C1252c cVar = this.f6548g;
        if (cVar != null) {
            long j = cVar.f6587d;
            if (j == -9223372036854775807L || fVar.f5891h > j) {
                cVar.f6587d = fVar.f5891h;
            }
            PlayerEmsgHandler.this.f6579h = true;
        }
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: i */
    public void mo8140i(long j, long j2, List<? extends MediaChunk> list, ChunkHolder hVar) {
        Chunk fVar;
        ChunkHolder hVar2;
        long j3;
        long j4;
        int i;
        MediaChunkIterator[] oVarArr;
        int i2;
        boolean z;
        long j5;
        boolean z2;
        if (this.f6553l == null) {
            long j6 = j2 - j;
            long b = C.m2788b(this.f6551j.m9207b(this.f6552k).f7353b) + C.m2788b(this.f6551j.f7320a) + j2;
            PlayerEmsgHandler.C1252c cVar = this.f6548g;
            boolean z3 = true;
            if (cVar != null) {
                PlayerEmsgHandler jVar = PlayerEmsgHandler.this;
                DashManifest bVar = jVar.f6577f;
                if (!bVar.f7323d) {
                    z2 = false;
                } else if (jVar.f6580i) {
                    z2 = true;
                } else {
                    Map.Entry<Long, Long> ceilingEntry = jVar.f6576e.ceilingEntry(Long.valueOf(bVar.f7327h));
                    if (ceilingEntry == null || ceilingEntry.getValue().longValue() >= b) {
                        z2 = false;
                    } else {
                        long longValue = ceilingEntry.getKey().longValue();
                        jVar.f6578g = longValue;
                        DashMediaSource dashMediaSource = DashMediaSource.this;
                        long j7 = dashMediaSource.f1474V;
                        if (j7 == -9223372036854775807L || j7 < longValue) {
                            dashMediaSource.f1474V = longValue;
                        }
                        z2 = true;
                    }
                    if (z2) {
                        jVar.m9504a();
                    }
                }
                if (z2) {
                    return;
                }
            }
            long b2 = C.m2788b(C6958m0.m607v(this.f6546e));
            long k = m9517k(b2);
            RangedUri hVar3 = null;
            MediaChunk nVar = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.f6550i.length();
            MediaChunkIterator[] oVarArr2 = new MediaChunkIterator[length];
            int i3 = 0;
            while (i3 < length) {
                C1248b bVar2 = this.f6549h[i3];
                if (bVar2.f6560c == null) {
                    oVarArr2[i3] = MediaChunkIterator.f5935a;
                    i2 = i3;
                    oVarArr = oVarArr2;
                    i = length;
                    j4 = k;
                    j3 = j6;
                    z = true;
                    j5 = b2;
                } else {
                    long b3 = bVar2.m9512b(b2);
                    long c = bVar2.m9511c(b2);
                    i2 = i3;
                    oVarArr = oVarArr2;
                    i = length;
                    j4 = k;
                    j3 = j6;
                    j5 = b2;
                    z = true;
                    long m = m9515m(bVar2, nVar, j2, b3, c);
                    if (m < b3) {
                        oVarArr[i2] = MediaChunkIterator.f5935a;
                    } else {
                        oVarArr[i2] = new C1249c(bVar2, m, c, j4);
                    }
                }
                i3 = i2 + 1;
                b2 = j5;
                z3 = z;
                oVarArr2 = oVarArr;
                length = i;
                k = j4;
                j6 = j3;
            }
            long j8 = k;
            long j9 = b2;
            boolean z4 = z3;
            this.f6550i.mo3094j(j, j6, !this.f6551j.f7323d ? -9223372036854775807L : Math.max(0L, Math.min(m9517k(j9), this.f6549h[0].m9509e(this.f6549h[0].m9511c(j9))) - j), list, oVarArr2);
            C1248b bVar3 = this.f6549h[this.f6550i.mo3092o()];
            ChunkExtractor gVar = bVar3.f6558a;
            if (gVar != null) {
                Representation iVar = bVar3.f6559b;
                RangedUri hVar4 = ((BundledChunkExtractor) gVar).f5876i == null ? iVar.f7369e : null;
                if (bVar3.f6560c == null) {
                    hVar3 = iVar.mo9175m();
                }
                RangedUri hVar5 = hVar3;
                if (!(hVar4 == null && hVar5 == null)) {
                    AbstractC6127k kVar = this.f6545d;
                    Format m2 = this.f6550i.mo3098m();
                    int n = this.f6550i.mo3093n();
                    Object q = this.f6550i.mo3091q();
                    Representation iVar2 = bVar3.f6559b;
                    if (hVar4 == null || (hVar5 = hVar4.m9178a(hVar5, iVar2.f7366b)) != null) {
                        hVar4 = hVar5;
                    }
                    hVar.f5893a = new InitializationChunk(kVar, C5708a.m2857z(iVar2, hVar4, 0), m2, n, q, bVar3.f6558a);
                    return;
                }
            }
            long j10 = bVar3.f6561d;
            int i4 = (j10 > (-9223372036854775807L) ? 1 : (j10 == (-9223372036854775807L) ? 0 : -1));
            if (i4 == 0) {
                z4 = false;
            }
            if (bVar3.m9510d() == 0) {
                hVar.f5894b = z4;
                return;
            }
            long b4 = bVar3.m9512b(j9);
            long c2 = bVar3.m9511c(j9);
            boolean z5 = z4;
            long m3 = m9515m(bVar3, nVar, j2, b4, c2);
            if (m3 < b4) {
                this.f6553l = new BehindLiveWindowException();
                return;
            }
            int i5 = (m3 > c2 ? 1 : (m3 == c2 ? 0 : -1));
            if (i5 > 0 || (this.f6554m && i5 >= 0)) {
                hVar.f5894b = z5;
            } else if (!z5 || bVar3.m9508f(m3) < j10) {
                int min = (int) Math.min(this.f6547f, (c2 - m3) + 1);
                int i6 = 1;
                if (i4 != 0) {
                    while (min > 1 && bVar3.m9508f((min + m3) - 1) >= j10) {
                        min--;
                    }
                }
                long j11 = list.isEmpty() ? j2 : -9223372036854775807L;
                AbstractC6127k kVar2 = this.f6545d;
                int i7 = this.f6544c;
                Format m4 = this.f6550i.mo3098m();
                int n2 = this.f6550i.mo3093n();
                Object q2 = this.f6550i.mo3091q();
                Representation iVar3 = bVar3.f6559b;
                long b5 = bVar3.f6560c.mo9164b(m3 - bVar3.f6562e);
                RangedUri f = bVar3.f6560c.mo9160f(m3 - bVar3.f6562e);
                String str = iVar3.f7366b;
                if (bVar3.f6558a == null) {
                    fVar = new SingleSampleMediaChunk(kVar2, C5708a.m2857z(iVar3, f, bVar3.m9507g(m3, j8) ? 0 : 8), m4, n2, q2, b5, bVar3.m9509e(m3), m3, i7, m4);
                    hVar2 = hVar;
                } else {
                    int i8 = 1;
                    while (i8 < min) {
                        RangedUri a = f.m9178a(bVar3.f6560c.mo9160f((i8 + m3) - bVar3.f6562e), str);
                        if (a == null) {
                            break;
                        }
                        i6++;
                        i8++;
                        f = a;
                    }
                    long j12 = (i6 + m3) - 1;
                    long e = bVar3.m9509e(j12);
                    long j13 = bVar3.f6561d;
                    fVar = new ContainerMediaChunk(kVar2, C5708a.m2857z(iVar3, f, bVar3.m9507g(j12, j8) ? 0 : 8), m4, n2, q2, b5, e, j11, (j13 == -9223372036854775807L || j13 > e) ? -9223372036854775807L : j13, m3, i6, -iVar3.f7367c, bVar3.f6558a);
                    hVar2 = hVar;
                }
                hVar2.f5893a = fVar;
            } else {
                hVar.f5894b = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035 A[RETURN] */
    @Override // tencent.p057b6.ChunkSource
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo8139j(tencent.p057b6.Chunk r9, boolean r10, java.lang.Exception r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            tencent.c6.j$c r10 = r8.f6548g
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 1
            if (r10 == 0) goto L36
            long r4 = r10.f6587d
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 == 0) goto L1c
            long r6 = r9.f5890g
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L1c
            r4 = r3
            goto L1d
        L1c:
            r4 = r0
        L1d:
            tencent.c6.j r10 = tencent.p089c6.PlayerEmsgHandler.this
            tencent.d6.b r5 = r10.f6577f
            boolean r5 = r5.f7323d
            if (r5 != 0) goto L26
            goto L32
        L26:
            boolean r5 = r10.f6580i
            if (r5 == 0) goto L2b
            goto L30
        L2b:
            if (r4 == 0) goto L32
            r10.m9504a()
        L30:
            r10 = r3
            goto L33
        L32:
            r10 = r0
        L33:
            if (r10 == 0) goto L36
            return r3
        L36:
            tencent.d6.b r10 = r8.f6551j
            boolean r10 = r10.f7323d
            if (r10 != 0) goto L83
            boolean r10 = r9 instanceof tencent.p057b6.MediaChunk
            if (r10 == 0) goto L83
            boolean r10 = r11 instanceof tencent.p712w6.HttpDataSource.C6140f
            if (r10 == 0) goto L83
            tencent.w6.u$f r11 = (tencent.p712w6.HttpDataSource.C6140f) r11
            int r10 = r11.responseCode
            r11 = 404(0x194, float:5.66E-43)
            if (r10 != r11) goto L83
            tencent.c6.h$b[] r10 = r8.f6549h
            tencent.u6.g r11 = r8.f6550i
            tencent.v4.y0 r4 = r9.f5887d
            int r11 = r11.mo3085i(r4)
            r10 = r10[r11]
            long r4 = r10.m9510d()
            r6 = -1
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 == 0) goto L83
            r6 = 0
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 == 0) goto L83
            tencent.c6.f r11 = r10.f6560c
            long r6 = r11.mo9158h()
            long r10 = r10.f6562e
            long r6 = r6 + r10
            long r6 = r6 + r4
            r10 = 1
            long r6 = r6 - r10
            r10 = r9
            tencent.b6.n r10 = (tencent.p057b6.MediaChunk) r10
            long r10 = r10.mo9717c()
            int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r10 <= 0) goto L83
            r8.f6554m = r3
            return r3
        L83:
            int r10 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r10 == 0) goto L96
            tencent.u6.g r10 = r8.f6550i
            tencent.v4.y0 r9 = r9.f5887d
            int r9 = r10.mo3085i(r9)
            boolean r9 = r10.mo3105a(r9, r12)
            if (r9 == 0) goto L96
            r0 = r3
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p089c6.DefaultDashChunkSource.mo8139j(tencent.b6.f, boolean, java.lang.Exception, long):boolean");
    }

    /* renamed from: k */
    public final long m9517k(long j) {
        DashManifest bVar = this.f6551j;
        long j2 = bVar.f7320a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - C.m2788b(j2 + bVar.m9207b(this.f6552k).f7353b);
    }

    /* renamed from: l */
    public final ArrayList<Representation> m9516l() {
        List<AdaptationSet> list = this.f6551j.m9207b(this.f6552k).f7354c;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.f6543b) {
            arrayList.addAll(list.get(i).f7316c);
        }
        return arrayList;
    }

    /* renamed from: m */
    public final long m9515m(C1248b bVar, MediaChunk nVar, long j, long j2, long j3) {
        if (nVar != null) {
            return nVar.mo9717c();
        }
        return C6958m0.m619j(bVar.f6560c.mo9165a(j, bVar.f6561d) + bVar.f6562e, j2, j3);
    }

    @Override // tencent.p057b6.ChunkSource
    public void release() {
        for (C1248b bVar : this.f6549h) {
            ChunkExtractor gVar = bVar.f6558a;
            if (gVar != null) {
                ((BundledChunkExtractor) gVar).f5868a.release();
            }
        }
    }
}
