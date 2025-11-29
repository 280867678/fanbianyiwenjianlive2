package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.r0.k0.j */
/* loaded from: classes.dex */
public final class HlsMediaChunk extends MediaChunk {

    /* renamed from: G */
    public static final AtomicInteger f15307G = new AtomicInteger();

    /* renamed from: A */
    public HlsSampleStreamWrapper f15308A;

    /* renamed from: B */
    public int f15309B;

    /* renamed from: C */
    public int f15310C;

    /* renamed from: D */
    public boolean f15311D;

    /* renamed from: E */
    public volatile boolean f15312E;

    /* renamed from: F */
    public boolean f15313F;

    /* renamed from: j */
    public final int f15314j;

    /* renamed from: k */
    public final int f15315k;

    /* renamed from: l */
    public final HlsMasterPlaylist.C4549a f15316l;

    /* renamed from: m */
    public final AbstractC4625j f15317m;

    /* renamed from: n */
    public final DataSpec f15318n;

    /* renamed from: o */
    public final boolean f15319o;

    /* renamed from: p */
    public final boolean f15320p;

    /* renamed from: q */
    public final boolean f15321q;

    /* renamed from: r */
    public final TimestampAdjuster f15322r;

    /* renamed from: s */
    public final boolean f15323s;

    /* renamed from: t */
    public final HlsExtractorFactory f15324t;

    /* renamed from: u */
    public final List<Format> f15325u;

    /* renamed from: v */
    public final DrmInitData f15326v;

    /* renamed from: w */
    public final Extractor f15327w;

    /* renamed from: x */
    public final Id3Decoder f15328x;

    /* renamed from: y */
    public final ParsableByteArray f15329y;

    /* renamed from: z */
    public Extractor f15330z;

    public HlsMediaChunk(HlsExtractorFactory hVar, AbstractC4625j jVar, DataSpec lVar, DataSpec lVar2, HlsMasterPlaylist.C4549a aVar, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z, boolean z2, TimestampAdjuster f0Var, HlsMediaChunk jVar2, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(m7297a(jVar, bArr, bArr2), lVar, aVar.f15459b, i, obj, j, j2, j3);
        this.f15315k = i2;
        this.f15318n = lVar2;
        this.f15316l = aVar;
        this.f15320p = z2;
        this.f15322r = f0Var;
        boolean z3 = true;
        this.f15319o = bArr != null;
        this.f15321q = z;
        this.f15324t = hVar;
        this.f15325u = list;
        this.f15326v = drmInitData;
        Extractor gVar = null;
        if (jVar2 != null) {
            this.f15328x = jVar2.f15328x;
            this.f15329y = jVar2.f15329y;
            if (jVar2.f15316l == aVar && jVar2.f15313F) {
                z3 = false;
            }
            this.f15323s = z3;
            if (jVar2.f15315k == i2 && !this.f15323s) {
                gVar = jVar2.f15330z;
            }
        } else {
            this.f15328x = new Id3Decoder();
            this.f15329y = new ParsableByteArray(10);
            this.f15323s = false;
        }
        this.f15327w = gVar;
        this.f15317m = jVar;
        this.f15314j = f15307G.getAndIncrement();
    }

    /* renamed from: a */
    public void m7299a(HlsSampleStreamWrapper nVar) {
        this.f15308A = nVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public void mo6410b() {
        this.f15312E = true;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk
    /* renamed from: h */
    public boolean mo7296h() {
        return this.f15313F;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:15:0x0037, B:17:0x003f, B:22:0x0060, B:19:0x0046, B:21:0x004a), top: B:28:0x0037 }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7295i() throws java.io.IOException, java.lang.InterruptedException {
        /*
            r8 = this;
            boolean r0 = r8.f15319o
            r1 = 0
            if (r0 == 0) goto L_0x000d
            e.j.a.a.v0.l r0 = r8.f14980a
            int r2 = r8.f15310C
            if (r2 == 0) goto L_0x0016
            r2 = 1
            goto L_0x0017
        L_0x000d:
            e.j.a.a.v0.l r0 = r8.f14980a
            int r2 = r8.f15310C
            long r2 = (long) r2
            e.j.a.a.v0.l r0 = r0.m6460a(r2)
        L_0x0016:
            r2 = 0
        L_0x0017:
            boolean r3 = r8.f15320p
            if (r3 != 0) goto L_0x0021
            e.j.a.a.w0.f0 r3 = r8.f15322r
            r3.m6317e()
            goto L_0x0037
        L_0x0021:
            e.j.a.a.w0.f0 r3 = r8.f15322r
            long r3 = r3.m6325a()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0037
            e.j.a.a.w0.f0 r3 = r8.f15322r
            long r4 = r8.f14985f
            r3.m6320c(r4)
        L_0x0037:
            e.j.a.a.v0.y r3 = r8.f14987h     // Catch: all -> 0x0072
            e.j.a.a.m0.d r0 = r8.m7298a(r3, r0)     // Catch: all -> 0x0072
            if (r2 == 0) goto L_0x0044
            int r2 = r8.f15310C     // Catch: all -> 0x0072
            r0.mo8289c(r2)     // Catch: all -> 0x0072
        L_0x0044:
            if (r1 != 0) goto L_0x0060
            boolean r1 = r8.f15312E     // Catch: all -> 0x0052
            if (r1 != 0) goto L_0x0060
            e.j.a.a.m0.g r1 = r8.f15330z     // Catch: all -> 0x0052
            r2 = 0
            int r1 = r1.mo7234a(r0, r2)     // Catch: all -> 0x0052
            goto L_0x0044
        L_0x0052:
            r1 = move-exception
            long r2 = r0.getPosition()     // Catch: all -> 0x0072
            e.j.a.a.v0.l r0 = r8.f14980a     // Catch: all -> 0x0072
            long r4 = r0.f16298d     // Catch: all -> 0x0072
            long r2 = r2 - r4
            int r0 = (int) r2     // Catch: all -> 0x0072
            r8.f15310C = r0     // Catch: all -> 0x0072
            throw r1     // Catch: all -> 0x0072
        L_0x0060:
            long r0 = r0.getPosition()     // Catch: all -> 0x0072
            e.j.a.a.v0.l r2 = r8.f14980a     // Catch: all -> 0x0072
            long r2 = r2.f16298d     // Catch: all -> 0x0072
            long r0 = r0 - r2
            int r1 = (int) r0     // Catch: all -> 0x0072
            r8.f15310C = r1     // Catch: all -> 0x0072
            e.j.a.a.v0.y r0 = r8.f14987h
            p067e.p170j.p171a.p172a.p219w0.C4643i0.m6268a(r0)
            return
        L_0x0072:
            r0 = move-exception
            e.j.a.a.v0.y r1 = r8.f14987h
            p067e.p170j.p171a.p172a.p219w0.C4643i0.m6268a(r1)
            goto L_0x007a
        L_0x0079:
            throw r0
        L_0x007a:
            goto L_0x0079
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p196r0.p201k0.HlsMediaChunk.m7295i():void");
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: j */
    public final void m7294j() throws IOException, InterruptedException {
        DataSpec lVar;
        if (!this.f15311D && (lVar = this.f15318n) != null) {
            try {
                DefaultExtractorInput a = m7298a(this.f15317m, lVar.m6460a(this.f15309B));
                int i = 0;
                while (i == 0 && !this.f15312E) {
                    i = this.f15330z.mo7234a(a, (PositionHolder) null);
                }
                this.f15309B = (int) (a.getPosition() - this.f15318n.f16298d);
                C4643i0.m6268a(this.f15317m);
                this.f15311D = true;
            } catch (Throwable th) {
                C4643i0.m6268a(this.f15317m);
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public void mo6411a() throws IOException, InterruptedException {
        m7294j();
        if (!this.f15312E) {
            if (!this.f15321q) {
                m7295i();
            }
            this.f15313F = true;
        }
    }

    /* renamed from: a */
    public final DefaultExtractorInput m7298a(AbstractC4625j jVar, DataSpec lVar) throws IOException, InterruptedException {
        long j;
        DefaultExtractorInput dVar = new DefaultExtractorInput(jVar, lVar.f16298d, jVar.mo6398a(lVar));
        if (this.f15330z != null) {
            return dVar;
        }
        long a = m7300a(dVar);
        dVar.mo8290c();
        Pair<Extractor, Boolean> a2 = this.f15324t.mo7301a(this.f15327w, lVar.f16295a, this.f14982c, this.f15325u, this.f15326v, this.f15322r, jVar.mo6400a(), dVar);
        this.f15330z = (Extractor) a2.first;
        boolean z = true;
        boolean z2 = this.f15330z == this.f15327w;
        if (((Boolean) a2.second).booleanValue()) {
            HlsSampleStreamWrapper nVar = this.f15308A;
            if (a != -9223372036854775807L) {
                j = this.f15322r.m6322b(a);
            } else {
                j = this.f14985f;
            }
            nVar.m7254e(j);
        }
        if (!z2 || this.f15318n == null) {
            z = false;
        }
        this.f15311D = z;
        this.f15308A.m7276a(this.f15314j, this.f15323s, z2);
        if (z2) {
            return dVar;
        }
        this.f15330z.mo7233a(this.f15308A);
        return dVar;
    }

    /* renamed from: a */
    public final long m7300a(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8290c();
        try {
            hVar.mo8295a(this.f15329y.f16474a, 0, 10);
            this.f15329y.m6119c(10);
        } catch (EOFException unused) {
        }
        if (this.f15329y.m6095x() != Id3Decoder.f14834b) {
            return -9223372036854775807L;
        }
        this.f15329y.m6113f(3);
        int t = this.f15329y.m6099t();
        int i = t + 10;
        if (i > this.f15329y.m6122b()) {
            ParsableByteArray vVar = this.f15329y;
            byte[] bArr = vVar.f16474a;
            vVar.m6119c(i);
            System.arraycopy(bArr, 0, this.f15329y.f16474a, 0, 10);
        }
        hVar.mo8295a(this.f15329y.f16474a, 10, t);
        Metadata a = this.f15328x.m7742a(this.f15329y.f16474a, t);
        if (a == null) {
            return -9223372036854775807L;
        }
        int n = a.m19121n();
        for (int i2 = 0; i2 < n; i2++) {
            Metadata.Entry a2 = a.m19122a(i2);
            if (a2 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a2;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f3461c)) {
                    System.arraycopy(privFrame.f3462d, 0, this.f15329y.f16474a, 0, 8);
                    this.f15329y.m6119c(8);
                    return this.f15329y.m6102q() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public static AbstractC4625j m7297a(AbstractC4625j jVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new Aes128DataSource(jVar, bArr, bArr2) : jVar;
    }
}
