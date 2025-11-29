package tencent.p278i6;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p057b6.BaseMediaChunkIterator;
import tencent.p057b6.BundledChunkExtractor;
import tencent.p057b6.Chunk;
import tencent.p057b6.ChunkExtractor;
import tencent.p057b6.ChunkHolder;
import tencent.p057b6.ContainerMediaChunk;
import tencent.p057b6.MediaChunk;
import tencent.p057b6.MediaChunkIterator;
import tencent.p278i6.SsChunkSource;
import tencent.p309j6.SsManifest;
import tencent.p339k5.FragmentedMp4Extractor;
import tencent.p339k5.Track;
import tencent.p339k5.TrackEncryptionBox;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p679v4.SeekParameters;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.BehindLiveWindowException;

/* renamed from: tencent.i6.b */
/* loaded from: classes.dex */
public class DefaultSsChunkSource implements SsChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f10775a;

    /* renamed from: b */
    public final int f10776b;

    /* renamed from: c */
    public final ChunkExtractor[] f10777c;

    /* renamed from: d */
    public final AbstractC6127k f10778d;

    /* renamed from: e */
    public ExoTrackSelection f10779e;

    /* renamed from: f */
    public SsManifest f10780f;

    /* renamed from: g */
    public int f10781g;

    /* renamed from: h */
    public IOException f10782h;

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: tencent.i6.b$a */
    /* loaded from: classes.dex */
    public static final class C2379a implements SsChunkSource.AbstractC2381a {

        /* renamed from: a */
        public final AbstractC6127k.AbstractC6128a f10783a;

        public C2379a(AbstractC6127k.AbstractC6128a aVar) {
            this.f10783a = aVar;
        }

        @Override // tencent.p278i6.SsChunkSource.AbstractC2381a
        /* renamed from: a */
        public SsChunkSource mo8134a(LoaderErrorThrower yVar, SsManifest aVar, int i, ExoTrackSelection gVar, TransferListener d0Var) {
            AbstractC6127k createDataSource = this.f10783a.createDataSource();
            if (d0Var != null) {
                createDataSource.mo223m(d0Var);
            }
            return new DefaultSsChunkSource(yVar, aVar, i, gVar, createDataSource);
        }
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: tencent.i6.b$b */
    /* loaded from: classes.dex */
    public static final class C2380b extends BaseMediaChunkIterator {

        /* renamed from: e */
        public final SsManifest.C2593b f10784e;

        public C2380b(SsManifest.C2593b bVar, int i, int i2) {
            super(i2, bVar.f11558k - 1);
            this.f10784e = bVar;
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: a */
        public long mo8138a() {
            return this.f10784e.m7820b((int) this.f5864d) + mo8137b();
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: b */
        public long mo8137b() {
            m9735c();
            return this.f10784e.f11562o[(int) this.f5864d];
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower yVar, SsManifest aVar, int i, ExoTrackSelection gVar, AbstractC6127k kVar) {
        this.f10775a = yVar;
        this.f10780f = aVar;
        this.f10776b = i;
        this.f10779e = gVar;
        this.f10778d = kVar;
        SsManifest.C2593b bVar = aVar.f11542f[i];
        this.f10777c = new ChunkExtractor[gVar.length()];
        int i2 = 0;
        while (i2 < this.f10777c.length) {
            int g = gVar.mo3086g(i2);
            Format y0Var = bVar.f11557j[g];
            TrackEncryptionBox[] nVarArr = null;
            if (y0Var.f22208o != null) {
                SsManifest.C2592a aVar2 = aVar.f11541e;
                Objects.requireNonNull(aVar2);
                nVarArr = aVar2.f11547c;
            }
            int i3 = bVar.f11548a;
            int i4 = i2;
            this.f10777c[i4] = new BundledChunkExtractor(new FragmentedMp4Extractor(3, null, new Track(g, i3, bVar.f11550c, -9223372036854775807L, aVar.f11543g, y0Var, 0, nVarArr, i3 == 2 ? 4 : 0, null, null), Collections.emptyList()), bVar.f11548a, y0Var);
            i2 = i4 + 1;
        }
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: a */
    public void mo8145a() {
        IOException iOException = this.f10782h;
        if (iOException == null) {
            this.f10775a.mo1843a();
            return;
        }
        throw iOException;
    }

    @Override // tencent.p278i6.SsChunkSource
    /* renamed from: b */
    public void mo8136b(ExoTrackSelection gVar) {
        this.f10779e = gVar;
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: c */
    public long mo8144c(long j, SeekParameters w1Var) {
        SsManifest.C2593b bVar = this.f10780f.f11542f[this.f10776b];
        int f = C6958m0.m623f(bVar.f11562o, j, true, true);
        long[] jArr = bVar.f11562o;
        long j2 = jArr[f];
        return w1Var.m2646a(j, j2, (j2 >= j || f >= bVar.f11558k - 1) ? j2 : jArr[f + 1]);
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: e */
    public boolean mo8143e(long j, Chunk fVar, List<? extends MediaChunk> list) {
        if (this.f10782h != null) {
            return false;
        }
        return this.f10779e.m3104b(j, fVar, list);
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: f */
    public int mo8142f(long j, List<? extends MediaChunk> list) {
        if (this.f10782h != null || this.f10779e.length() < 2) {
            return list.size();
        }
        return this.f10779e.mo3100h(j, list);
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: g */
    public void mo8141g(Chunk fVar) {
    }

    @Override // tencent.p278i6.SsChunkSource
    /* renamed from: h */
    public void mo8135h(SsManifest aVar) {
        SsManifest.C2593b[] bVarArr = this.f10780f.f11542f;
        int i = this.f10776b;
        SsManifest.C2593b bVar = bVarArr[i];
        int i2 = bVar.f11558k;
        SsManifest.C2593b bVar2 = aVar.f11542f[i];
        if (i2 == 0 || bVar2.f11558k == 0) {
            this.f10781g += i2;
        } else {
            int i3 = i2 - 1;
            long b = bVar.m7820b(i3) + bVar.f11562o[i3];
            long j = bVar2.f11562o[0];
            if (b <= j) {
                this.f10781g += i2;
            } else {
                this.f10781g = bVar.m7819c(j) + this.f10781g;
            }
        }
        this.f10780f = aVar;
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: i */
    public final void mo8140i(long j, long j2, List<? extends MediaChunk> list, ChunkHolder hVar) {
        SsManifest aVar;
        int i;
        long j3;
        if (this.f10782h == null) {
            SsManifest.C2593b bVar = this.f10780f.f11542f[this.f10776b];
            if (bVar.f11558k == 0) {
                hVar.f5894b = !aVar.f11540d;
                return;
            }
            if (list.isEmpty()) {
                i = C6958m0.m623f(bVar.f11562o, j2, true, true);
            } else {
                i = (int) (list.get(list.size() - 1).mo9717c() - this.f10781g);
                if (i < 0) {
                    this.f10782h = new BehindLiveWindowException();
                    return;
                }
            }
            int i2 = i;
            if (i2 >= bVar.f11558k) {
                hVar.f5894b = !this.f10780f.f11540d;
                return;
            }
            long j4 = j2 - j;
            SsManifest aVar2 = this.f10780f;
            if (!aVar2.f11540d) {
                j3 = -9223372036854775807L;
            } else {
                SsManifest.C2593b bVar2 = aVar2.f11542f[this.f10776b];
                int i3 = bVar2.f11558k - 1;
                j3 = (bVar2.m7820b(i3) + bVar2.f11562o[i3]) - j;
            }
            int length = this.f10779e.length();
            MediaChunkIterator[] oVarArr = new MediaChunkIterator[length];
            for (int i4 = 0; i4 < length; i4++) {
                oVarArr[i4] = new C2380b(bVar, this.f10779e.mo3086g(i4), i2);
            }
            this.f10779e.mo3094j(j, j4, j3, list, oVarArr);
            long j5 = bVar.f11562o[i2];
            long b = bVar.m7820b(i2) + j5;
            long j6 = list.isEmpty() ? j2 : -9223372036854775807L;
            int i5 = i2 + this.f10781g;
            int o = this.f10779e.mo3092o();
            ChunkExtractor gVar = this.f10777c[o];
            int g = this.f10779e.mo3086g(o);
            C5817h0.m2426r(bVar.f11557j != null);
            C5817h0.m2426r(bVar.f11561n != null);
            C5817h0.m2426r(i2 < bVar.f11561n.size());
            String num = Integer.toString(bVar.f11557j[g].f22201h);
            String l = bVar.f11561n.get(i2).toString();
            hVar.f5893a = new ContainerMediaChunk(this.f10778d, new DataSpec(C5817h0.m2459f0(bVar.f11559l, bVar.f11560m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l)), 0L, -1L), this.f10779e.mo3098m(), this.f10779e.mo3093n(), this.f10779e.mo3091q(), j5, b, j6, -9223372036854775807L, i5, 1, j5, gVar);
        }
    }

    @Override // tencent.p057b6.ChunkSource
    /* renamed from: j */
    public boolean mo8139j(Chunk fVar, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            ExoTrackSelection gVar = this.f10779e;
            if (gVar.mo3105a(gVar.mo3085i(fVar.f5887d), j)) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p057b6.ChunkSource
    public void release() {
        for (ChunkExtractor gVar : this.f10777c) {
            ((BundledChunkExtractor) gVar).f5868a.release();
        }
    }
}
