package p067e.p170j.p171a.p172a.p196r0.p203l0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.List;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p179m0.p184v.FragmentedMp4Extractor;
import p067e.p170j.p171a.p172a.p179m0.p184v.Track;
import p067e.p170j.p171a.p172a.p179m0.p184v.TrackEncryptionBox;
import p067e.p170j.p171a.p172a.p196r0.p198i0.BaseMediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p198i0.Chunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkExtractorWrapper;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkHolder;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ContainerMediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p203l0.SsChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.p204f.SsManifest;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.l0.b */
/* loaded from: classes.dex */
public class DefaultSsChunkSource implements SsChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f15524a;

    /* renamed from: b */
    public final int f15525b;

    /* renamed from: c */
    public final AbstractC4604f f15526c;

    /* renamed from: d */
    public final ChunkExtractorWrapper[] f15527d;

    /* renamed from: e */
    public final AbstractC4625j f15528e;

    /* renamed from: f */
    public SsManifest f15529f;

    /* renamed from: g */
    public int f15530g;

    /* renamed from: h */
    public IOException f15531h;

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: e.j.a.a.r0.l0.b$a */
    /* loaded from: classes.dex */
    public static final class C4554a implements SsChunkSource.AbstractC4556a {

        /* renamed from: a */
        public final AbstractC4625j.AbstractC4626a f15532a;

        public C4554a(AbstractC4625j.AbstractC4626a aVar) {
            this.f15532a = aVar;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p203l0.SsChunkSource.AbstractC4556a
        /* renamed from: a */
        public SsChunkSource mo7146a(LoaderErrorThrower wVar, SsManifest aVar, int i, AbstractC4604f fVar, TrackEncryptionBox[] mVarArr, @Nullable AbstractC4617a0 a0Var) {
            AbstractC4625j a = this.f15532a.mo6417a();
            if (a0Var != null) {
                a.mo6399a(a0Var);
            }
            return new DefaultSsChunkSource(wVar, aVar, i, fVar, a, mVarArr);
        }
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: e.j.a.a.r0.l0.b$b */
    /* loaded from: classes.dex */
    public static final class C4555b extends BaseMediaChunkIterator {
        public C4555b(SsManifest.C4560b bVar, int i, int i2) {
            super(i2, bVar.f15592k - 1);
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower wVar, SsManifest aVar, int i, AbstractC4604f fVar, AbstractC4625j jVar, TrackEncryptionBox[] mVarArr) {
        this.f15524a = wVar;
        this.f15529f = aVar;
        this.f15525b = i;
        this.f15526c = fVar;
        this.f15528e = jVar;
        SsManifest.C4560b bVar = aVar.f15577f[i];
        this.f15527d = new ChunkExtractorWrapper[fVar.length()];
        for (int i2 = 0; i2 < this.f15527d.length; i2++) {
            int b = fVar.mo6645b(i2);
            Format format = bVar.f15591j[b];
            this.f15527d[i2] = new ChunkExtractorWrapper(new FragmentedMp4Extractor(3, null, new Track(b, bVar.f15582a, bVar.f15584c, -9223372036854775807L, aVar.f15578g, format, 0, mVarArr, bVar.f15582a == 2 ? 4 : 0, null, null), null), bVar.f15582a, format);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public long mo7152a(long j, SeekParameters e0Var) {
        SsManifest.C4560b bVar = this.f15529f.f15577f[this.f15525b];
        int a = bVar.m7127a(j);
        long b = bVar.m7125b(a);
        return C4643i0.m6279a(j, e0Var, b, (b >= j || a >= bVar.f15592k + (-1)) ? b : bVar.m7125b(a + 1));
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public void mo7149a(Chunk dVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p203l0.SsChunkSource
    /* renamed from: a */
    public void mo7147a(SsManifest aVar) {
        SsManifest.C4560b[] bVarArr = this.f15529f.f15577f;
        int i = this.f15525b;
        SsManifest.C4560b bVar = bVarArr[i];
        int i2 = bVar.f15592k;
        SsManifest.C4560b bVar2 = aVar.f15577f[i];
        if (i2 == 0 || bVar2.f15592k == 0) {
            this.f15530g += i2;
        } else {
            int i3 = i2 - 1;
            long b = bVar.m7125b(i3) + bVar.m7129a(i3);
            long b2 = bVar2.m7125b(0);
            if (b <= b2) {
                this.f15530g += i2;
            } else {
                this.f15530g += bVar.m7127a(b2);
            }
        }
        this.f15529f = aVar;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public void mo7155a() throws IOException {
        IOException iOException = this.f15531h;
        if (iOException == null) {
            this.f15524a.mo6412a();
            return;
        }
        throw iOException;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public int mo7151a(long j, List<? extends MediaChunk> list) {
        if (this.f15531h != null || this.f15526c.length() < 2) {
            return list.size();
        }
        return this.f15526c.mo6648a(j, list);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public final void mo7153a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder fVar) {
        int i;
        long j3 = j2;
        if (this.f15531h == null) {
            SsManifest aVar = this.f15529f;
            SsManifest.C4560b bVar = aVar.f15577f[this.f15525b];
            if (bVar.f15592k == 0) {
                fVar.f15005b = !aVar.f15575d;
                return;
            }
            if (list.isEmpty()) {
                i = bVar.m7127a(j3);
            } else {
                i = (int) (((MediaChunk) list.get(list.size() - 1)).mo7527g() - this.f15530g);
                if (i < 0) {
                    this.f15531h = new BehindLiveWindowException();
                    return;
                }
            }
            if (i >= bVar.f15592k) {
                fVar.f15005b = !this.f15529f.f15575d;
                return;
            }
            long j4 = j3 - j;
            long a = m7154a(j);
            MediaChunkIterator[] mVarArr = new MediaChunkIterator[this.f15526c.length()];
            for (int i2 = 0; i2 < mVarArr.length; i2++) {
                mVarArr[i2] = new C4555b(bVar, this.f15526c.mo6645b(i2), i);
            }
            this.f15526c.mo6649a(j, j4, a, list, mVarArr);
            long b = bVar.m7125b(i);
            long a2 = b + bVar.m7129a(i);
            if (!list.isEmpty()) {
                j3 = -9223372036854775807L;
            }
            int i3 = i + this.f15530g;
            int b2 = this.f15526c.mo6646b();
            ChunkExtractorWrapper eVar = this.f15527d[b2];
            fVar.f15004a = m7150a(this.f15526c.mo6640f(), this.f15528e, bVar.m7128a(this.f15526c.mo6645b(b2), i), null, i3, b, a2, j3, this.f15526c.mo6639g(), this.f15526c.mo6638h(), eVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public boolean mo7148a(Chunk dVar, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            AbstractC4604f fVar = this.f15526c;
            if (fVar.mo6651a(fVar.mo6647a(dVar.f14982c), j)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static MediaChunk m7150a(Format format, AbstractC4625j jVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, ChunkExtractorWrapper eVar) {
        return new ContainerMediaChunk(jVar, new DataSpec(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, eVar);
    }

    /* renamed from: a */
    public final long m7154a(long j) {
        SsManifest aVar = this.f15529f;
        if (!aVar.f15575d) {
            return -9223372036854775807L;
        }
        SsManifest.C4560b bVar = aVar.f15577f[this.f15525b];
        int i = bVar.f15592k - 1;
        return (bVar.m7125b(i) + bVar.m7129a(i)) - j;
    }
}
