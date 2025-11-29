package com.google.android.exoplayer2.source.hls;

import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final String f16316m = "com.apple.streaming.transportStreamTimestamp";

    /* renamed from: n */
    private static final AtomicInteger f16317n = new AtomicInteger();

    /* renamed from: A */
    private HlsSampleStreamWrapper f16318A;

    /* renamed from: B */
    private int f16319B;

    /* renamed from: C */
    private int f16320C;

    /* renamed from: D */
    private boolean f16321D;

    /* renamed from: E */
    private boolean f16322E;

    /* renamed from: F */
    private volatile boolean f16323F;

    /* renamed from: G */
    private volatile boolean f16324G;

    /* renamed from: a */
    public final int f16325a;

    /* renamed from: k */
    public final int f16326k;

    /* renamed from: l */
    public final HlsMasterPlaylist.C2351a f16327l;

    /* renamed from: o */
    private final DataSource f16328o;

    /* renamed from: p */
    private final DataSpec f16329p;

    /* renamed from: q */
    private final boolean f16330q = this.f15774i instanceof Aes128DataSource;

    /* renamed from: r */
    private final boolean f16331r;

    /* renamed from: s */
    private final boolean f16332s;

    /* renamed from: t */
    private final TimestampAdjuster f16333t;

    /* renamed from: u */
    private final boolean f16334u;

    /* renamed from: v */
    private final Extractor f16335v;

    /* renamed from: w */
    private final boolean f16336w;

    /* renamed from: x */
    private final boolean f16337x;

    /* renamed from: y */
    private final Id3Decoder f16338y;

    /* renamed from: z */
    private final ParsableByteArray f16339z;

    public HlsMediaChunk(HlsExtractorFactory gVar, DataSource hVar, DataSpec dataSpec, DataSpec dataSpec2, HlsMasterPlaylist.C2351a aVar, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z, boolean z2, TimestampAdjuster yVar, HlsMediaChunk iVar, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(m21775a(hVar, bArr, bArr2), dataSpec, aVar.f16501b, i, obj, j, j2, j3);
        Extractor eVar;
        DataSpec dataSpec3;
        DataSource hVar2;
        ParsableByteArray qVar;
        this.f16326k = i2;
        this.f16329p = dataSpec2;
        this.f16327l = aVar;
        this.f16331r = z2;
        this.f16333t = yVar;
        this.f16332s = z;
        boolean z3 = true;
        if (iVar != null) {
            this.f16334u = iVar.f16327l != aVar;
            eVar = (iVar.f16326k != i2 || this.f16334u) ? null : iVar.f16335v;
            dataSpec3 = dataSpec;
        } else {
            this.f16334u = false;
            dataSpec3 = dataSpec;
            eVar = null;
        }
        Pair<Extractor, Boolean> a = gVar.mo21778a(eVar, dataSpec3.f18002c, this.f15769d, list, drmInitData, yVar);
        this.f16335v = (Extractor) a.first;
        this.f16336w = ((Boolean) a.second).booleanValue();
        this.f16337x = this.f16335v == eVar;
        this.f16322E = (!this.f16337x || dataSpec2 == null) ? false : z3;
        if (!this.f16336w) {
            this.f16338y = null;
            this.f16339z = null;
            hVar2 = hVar;
        } else if (iVar == null || (qVar = iVar.f16339z) == null) {
            this.f16338y = new Id3Decoder();
            this.f16339z = new ParsableByteArray(10);
            hVar2 = hVar;
        } else {
            this.f16338y = iVar.f16338y;
            this.f16339z = qVar;
            hVar2 = hVar;
        }
        this.f16328o = hVar2;
        this.f16325a = f16317n.getAndIncrement();
    }

    /* renamed from: a */
    public void m21776a(HlsSampleStreamWrapper mVar) {
        this.f16318A = mVar;
        mVar.m21748a(this.f16325a, this.f16334u, this.f16337x);
        if (!this.f16337x) {
            this.f16335v.mo21705a(mVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.MediaChunk
    /* renamed from: g */
    public boolean mo21772g() {
        return this.f16324G;
    }

    @Override // com.google.android.exoplayer2.source.p169a.Chunk
    /* renamed from: e */
    public long mo21773e() {
        return this.f16320C;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public void mo20436a() {
        this.f16323F = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public void mo20434b() throws IOException, InterruptedException {
        m21774c();
        if (!this.f16323F) {
            if (!this.f16332s) {
                m21771h();
            }
            this.f16324G = true;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    private void m21774c() throws IOException, InterruptedException {
        DataSpec dataSpec;
        if (!this.f16322E && (dataSpec = this.f16329p) != null) {
            DataSpec a = dataSpec.m20662a(this.f16319B);
            try {
                DefaultExtractorInput bVar = new DefaultExtractorInput(this.f16328o, a.f18004e, this.f16328o.mo9037a(a));
                int i = 0;
                while (i == 0 && !this.f16323F) {
                    i = this.f16335v.mo21706a(bVar, (PositionHolder) null);
                }
                this.f16319B = (int) (bVar.mo23128c() - this.f16329p.f18004e);
                C2493ab.m20374a(this.f16328o);
                this.f16322E = true;
            } catch (Throwable th) {
                C2493ab.m20374a(this.f16328o);
                throw th;
            }
        }
    }

    /* renamed from: h */
    private void m21771h() throws IOException, InterruptedException {
        boolean z;
        DataSpec dataSpec;
        int i = 0;
        if (this.f16330q) {
            dataSpec = this.f15767b;
            z = this.f16320C != 0;
        } else {
            dataSpec = this.f15767b.m20662a(this.f16320C);
            z = false;
        }
        if (!this.f16331r) {
            this.f16333t.m20114e();
        } else if (this.f16333t.m20122a() == Long.MAX_VALUE) {
            this.f16333t.m20121a(this.f15772g);
        }
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f15774i, dataSpec.f18004e, this.f15774i.mo9037a(dataSpec));
            if (this.f16336w && !this.f16321D) {
                long a = m21777a(bVar);
                this.f16321D = true;
                this.f16318A.m21730b(a != C2061C.f13111b ? this.f16333t.m20119b(a) : this.f15772g);
            }
            if (z) {
                bVar.mo23132b(this.f16320C);
            }
            while (i == 0 && !this.f16323F) {
                i = this.f16335v.mo21706a(bVar, (PositionHolder) null);
            }
            this.f16320C = (int) (bVar.mo23128c() - this.f15767b.f18004e);
        } finally {
            C2493ab.m20374a(this.f15774i);
        }
    }

    /* renamed from: a */
    private long m21777a(ExtractorInput fVar) throws IOException, InterruptedException {
        Metadata a;
        fVar.mo23139a();
        if (!fVar.mo23129b(this.f16339z.f18482a, 0, 10, true)) {
            return C2061C.f13111b;
        }
        this.f16339z.m20199a(10);
        if (this.f16339z.m20177m() != Id3Decoder.f15460b) {
            return C2061C.f13111b;
        }
        this.f16339z.m20188d(3);
        int x = this.f16339z.m20166x();
        int i = x + 10;
        if (i > this.f16339z.m20187e()) {
            byte[] bArr = this.f16339z.f18482a;
            this.f16339z.m20199a(i);
            System.arraycopy(bArr, 0, this.f16339z.f18482a, 0, 10);
        }
        if (!fVar.mo23129b(this.f16339z.f18482a, 10, x, true) || (a = this.f16338y.m22495a(this.f16339z.f18482a, x)) == null) {
            return C2061C.f13111b;
        }
        int a2 = a.m22542a();
        for (int i2 = 0; i2 < a2; i2++) {
            Metadata.Entry a3 = a.m22541a(i2);
            if (a3 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a3;
                if (f16316m.equals(privFrame.f15453b)) {
                    System.arraycopy(privFrame.f15454c, 0, this.f16339z.f18482a, 0, 8);
                    this.f16339z.m20199a(8);
                    return this.f16339z.m20169u() & 8589934591L;
                }
            }
        }
        return C2061C.f13111b;
    }

    /* renamed from: a */
    private static DataSource m21775a(DataSource hVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new Aes128DataSource(hVar, bArr, bArr2) : hVar;
    }
}
