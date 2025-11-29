package com.google.android.exoplayer2.source.hls;

import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.i */
/* loaded from: classes.dex */
public final class HlsMediaChunk extends MediaChunk {

    /* renamed from: m */
    private static final String f18342m = "com.apple.streaming.transportStreamTimestamp";

    /* renamed from: n */
    private static final AtomicInteger f18343n = new AtomicInteger();

    /* renamed from: A */
    private HlsSampleStreamWrapper f18344A;

    /* renamed from: B */
    private int f18345B;

    /* renamed from: C */
    private int f18346C;

    /* renamed from: D */
    private boolean f18347D;

    /* renamed from: E */
    private boolean f18348E;

    /* renamed from: F */
    private volatile boolean f18349F;

    /* renamed from: G */
    private volatile boolean f18350G;

    /* renamed from: a */
    public final int f18351a;

    /* renamed from: k */
    public final int f18352k;

    /* renamed from: l */
    public final HlsMasterPlaylist.C2713a f18353l;

    /* renamed from: o */
    private final DataSource f18354o;

    /* renamed from: p */
    private final DataSpec f18355p;

    /* renamed from: q */
    private final boolean f18356q = this.f17800i instanceof Aes128DataSource;

    /* renamed from: r */
    private final boolean f18357r;

    /* renamed from: s */
    private final boolean f18358s;

    /* renamed from: t */
    private final TimestampAdjuster f18359t;

    /* renamed from: u */
    private final boolean f18360u;

    /* renamed from: v */
    private final Extractor f18361v;

    /* renamed from: w */
    private final boolean f18362w;

    /* renamed from: x */
    private final boolean f18363x;

    /* renamed from: y */
    private final Id3Decoder f18364y;

    /* renamed from: z */
    private final ParsableByteArray f18365z;

    public HlsMediaChunk(HlsExtractorFactory gVar, DataSource hVar, DataSpec dataSpec, DataSpec dataSpec2, HlsMasterPlaylist.C2713a aVar, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z, boolean z2, TimestampAdjuster yVar, HlsMediaChunk iVar, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(m24360a(hVar, bArr, bArr2), dataSpec, aVar.f18527b, i, obj, j, j2, j3);
        Extractor eVar;
        DataSpec dataSpec3;
        DataSource hVar2;
        ParsableByteArray qVar;
        this.f18352k = i2;
        this.f18355p = dataSpec2;
        this.f18353l = aVar;
        this.f18357r = z2;
        this.f18359t = yVar;
        this.f18358s = z;
        boolean z3 = true;
        if (iVar != null) {
            this.f18360u = iVar.f18353l != aVar;
            eVar = (iVar.f18352k != i2 || this.f18360u) ? null : iVar.f18361v;
            dataSpec3 = dataSpec;
        } else {
            this.f18360u = false;
            dataSpec3 = dataSpec;
            eVar = null;
        }
        Pair<Extractor, Boolean> a = gVar.mo24363a(eVar, dataSpec3.f20028c, this.f17795d, list, drmInitData, yVar);
        this.f18361v = (Extractor) a.first;
        this.f18362w = ((Boolean) a.second).booleanValue();
        this.f18363x = this.f18361v == eVar;
        this.f18348E = (!this.f18363x || dataSpec2 == null) ? false : z3;
        if (!this.f18362w) {
            this.f18364y = null;
            this.f18365z = null;
            hVar2 = hVar;
        } else if (iVar == null || (qVar = iVar.f18365z) == null) {
            this.f18364y = new Id3Decoder();
            this.f18365z = new ParsableByteArray(10);
            hVar2 = hVar;
        } else {
            this.f18364y = iVar.f18364y;
            this.f18365z = qVar;
            hVar2 = hVar;
        }
        this.f18354o = hVar2;
        this.f18351a = f18343n.getAndIncrement();
    }

    /* renamed from: a */
    public void m24361a(HlsSampleStreamWrapper mVar) {
        this.f18344A = mVar;
        mVar.m24333a(this.f18351a, this.f18360u, this.f18363x);
        if (!this.f18363x) {
            this.f18361v.mo24290a(mVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.MediaChunk
    /* renamed from: g */
    public boolean mo24357g() {
        return this.f18350G;
    }

    @Override // com.google.android.exoplayer2.source.p189a.Chunk
    /* renamed from: e */
    public long mo24358e() {
        return this.f18346C;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public void mo23021a() {
        this.f18349F = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public void mo23019b() throws IOException, InterruptedException {
        m24359c();
        if (!this.f18349F) {
            if (!this.f18358s) {
                m24356h();
            }
            this.f18350G = true;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    private void m24359c() throws IOException, InterruptedException {
        DataSpec dataSpec;
        if (!this.f18348E && (dataSpec = this.f18355p) != null) {
            DataSpec a = dataSpec.m23247a(this.f18345B);
            try {
                DefaultExtractorInput bVar = new DefaultExtractorInput(this.f18354o, a.f20030e, this.f18354o.mo11334a(a));
                int i = 0;
                while (i == 0 && !this.f18349F) {
                    i = this.f18361v.mo24291a(bVar, (PositionHolder) null);
                }
                this.f18345B = (int) (bVar.mo25713c() - this.f18355p.f20030e);
                C2855ab.m22959a(this.f18354o);
                this.f18348E = true;
            } catch (Throwable th) {
                C2855ab.m22959a(this.f18354o);
                throw th;
            }
        }
    }

    /* renamed from: h */
    private void m24356h() throws IOException, InterruptedException {
        boolean z;
        DataSpec dataSpec;
        int i = 0;
        if (this.f18356q) {
            dataSpec = this.f17793b;
            z = this.f18346C != 0;
        } else {
            dataSpec = this.f17793b.m23247a(this.f18346C);
            z = false;
        }
        if (!this.f18357r) {
            this.f18359t.m22699e();
        } else if (this.f18359t.m22707a() == Long.MAX_VALUE) {
            this.f18359t.m22706a(this.f17798g);
        }
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f17800i, dataSpec.f20030e, this.f17800i.mo11334a(dataSpec));
            if (this.f18362w && !this.f18347D) {
                long a = m24362a(bVar);
                this.f18347D = true;
                this.f18344A.m24315b(a != C2423C.f15137b ? this.f18359t.m22704b(a) : this.f17798g);
            }
            if (z) {
                bVar.mo25717b(this.f18346C);
            }
            while (i == 0 && !this.f18349F) {
                i = this.f18361v.mo24291a(bVar, (PositionHolder) null);
            }
            this.f18346C = (int) (bVar.mo25713c() - this.f17793b.f20030e);
        } finally {
            C2855ab.m22959a(this.f17800i);
        }
    }

    /* renamed from: a */
    private long m24362a(ExtractorInput fVar) throws IOException, InterruptedException {
        Metadata a;
        fVar.mo25724a();
        if (!fVar.mo25714b(this.f18365z.f20508a, 0, 10, true)) {
            return C2423C.f15137b;
        }
        this.f18365z.m22784a(10);
        if (this.f18365z.m22762m() != Id3Decoder.f17486b) {
            return C2423C.f15137b;
        }
        this.f18365z.m22773d(3);
        int x = this.f18365z.m22751x();
        int i = x + 10;
        if (i > this.f18365z.m22772e()) {
            byte[] bArr = this.f18365z.f20508a;
            this.f18365z.m22784a(i);
            System.arraycopy(bArr, 0, this.f18365z.f20508a, 0, 10);
        }
        if (!fVar.mo25714b(this.f18365z.f20508a, 10, x, true) || (a = this.f18364y.m25080a(this.f18365z.f20508a, x)) == null) {
            return C2423C.f15137b;
        }
        int a2 = a.m25127a();
        for (int i2 = 0; i2 < a2; i2++) {
            Metadata.Entry a3 = a.m25126a(i2);
            if (a3 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a3;
                if (f18342m.equals(privFrame.f17479b)) {
                    System.arraycopy(privFrame.f17480c, 0, this.f18365z.f20508a, 0, 8);
                    this.f18365z.m22784a(8);
                    return this.f18365z.m22754u() & 8589934591L;
                }
            }
        }
        return C2423C.f15137b;
    }

    /* renamed from: a */
    private static DataSource m24360a(DataSource hVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new Aes128DataSource(hVar, bArr, bArr2) : hVar;
    }
}
